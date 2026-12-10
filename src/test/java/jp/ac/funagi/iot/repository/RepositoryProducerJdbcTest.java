package jp.ac.funagi.iot.repository;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import javax.sql.DataSource;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import io.quarkus.arc.ClientProxy;
import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.junit.TestProfile;
import jakarta.enterprise.inject.Instance;
import jakarta.inject.Inject;
import jp.ac.funagi.iot.config.StorageType;
import jp.ac.funagi.iot.support.JdbcStorageProfile;

/** Test_05：JDBC選択をCDIで検証。実DBには接続しない。 */
@QuarkusTest
@TestProfile(JdbcStorageProfile.class)
class RepositoryProducerJdbcTest {
	@Inject
	SensorDataRepository repository;
	@Inject
	DeviceRepository deviceRepository;

	@Tag("baseline")
	@Tag("regression")
	@Test
	void T05_02_JDBC方式を注入() {
		// @ApplicationScopedの注入結果はプロキシなので、委譲先の実体を確認する。
		ClientProxy proxy = assertInstanceOf(ClientProxy.class, repository);
		assertInstanceOf(JdbcSensorDataRepository.class, proxy.arc_contextualInstance());
	}

	/** 非対応方式の確認に用いるProducer。 */
	private RepositoryProducer unsupportedProducer() {
		RepositoryProducer producer = new RepositoryProducer();
		producer.storageType = StorageType.CSV;
		return producer;
	}

	@Tag("extension")
	@Tag("I11")
	@Test
	void PRD_02_デバイスもJDBCを選択() {
		ClientProxy proxy = assertInstanceOf(ClientProxy.class, deviceRepository);
		assertInstanceOf(JdbcDeviceRepository.class, proxy.arc_contextualInstance());
	}

	@Tag("extension")
	@Tag("preparation")
	@Test
	void PRD_03_CSVのセンサーデータ保存は不可() {
		assertThrows(IllegalArgumentException.class, unsupportedProducer()::createRepository);
	}

	@Tag("extension")
	@Tag("preparation")
	@Test
	void PRD_04_CSVのデバイス保存は不可() {
		assertThrows(IllegalArgumentException.class, unsupportedProducer()::createDeviceRepository);
	}

	@Tag("extension")
	@Tag("preparation")
	@Test
	void PRD_05_JDBC取得に失敗しても他方式に切り替えない() {
		RepositoryProducer producer = new RepositoryProducer();
		producer.storageType = StorageType.JDBC;
		@SuppressWarnings("unchecked")
		Instance<DataSource> unavailable = mock(Instance.class);
		var failure = new IllegalStateException("DB設定なし");
		when(unavailable.get()).thenThrow(failure);
		producer.dataSource = unavailable;
		assertSame(failure, assertThrows(IllegalStateException.class, producer::createRepository));
	}
}
