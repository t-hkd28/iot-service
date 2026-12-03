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
//	@Disabled("未実装：対応テストケースを完成後に解除")
	void T05_02_JDBC方式を注入() {
		// TODO（対応するテスト仕様書を参照）：CDIから注入したRepositoryの実体がJDBC用であることを確認する。注入時にはプロキシが渡される場合がある点に注意する。
		assertInstanceOf(JdbcSensorDataRepository.class, ClientProxy.unwrap(repository));
	}
}
