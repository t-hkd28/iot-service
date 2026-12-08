package jp.ac.funagi.iot.repository;

import static org.junit.jupiter.api.Assertions.*;

import jakarta.inject.Inject;

import org.junit.jupiter.api.Test;

import io.quarkus.arc.ClientProxy;
import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.junit.TestProfile;
import jp.ac.funagi.iot.support.JdbcStorageProfile;

/** JDBC設定でQuarkusを起動し、実際のDB接続はせずにBeanの選択を確認する。 */
@QuarkusTest
@TestProfile(JdbcStorageProfile.class)
class RepositoryProducerJdbcTest {
	@Inject
	SensorDataRepository repository;

	@Test
	void T05_02_JDBC方式を注入() {
		assertInstanceOf(JdbcSensorDataRepository.class, ClientProxy.unwrap(repository));
	}
}
