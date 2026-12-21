package jp.ac.funagi.iot.repository;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import io.quarkus.arc.ClientProxy;
import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.junit.TestProfile;
import jakarta.inject.Inject;
import jp.ac.funagi.iot.support.JdbcStorageProfile;

/** JDBC設定でQuarkusを起動し、実際のDB接続はせずにBeanの選択を確認する。 */
@QuarkusTest
//@TestProfile(CsvStorageProfile.class)
@TestProfile(JdbcStorageProfile.class)
class RepositoryProducerTest {
	@Inject
	SensorDataRepository repository;
//	@Inject
//	RepositoryProducer producer;


//    @ConfigProperty(name = "app.csv.path")
//    String csvPath;

//	@Test
//	void T05_01_CSV方式を注入() {
//		assertInstanceOf(CsvSensorDataRepository.class, ClientProxy.unwrap(repository));
//		assertTrue(Files.exists(Path.of(csvPath)) && !Files.isDirectory(Path.of(csvPath)));
//	}

	@Test
	void T05_02_JDBC方式を注入() {
		assertInstanceOf(JdbcSensorDataRepository.class, ClientProxy.unwrap(repository));
	}
	
//	@Test
//	void T05_03_DB接続なしでCSVを利用() {
//		SensorType testSensor = SensorType.TEMPERATURE;
//		SensorData testData = new SensorData("TRAIN-01",testSensor, 23.5, "C", LocalDateTime.now()); 
//		assertDoesNotThrow(() -> repository.save(testData));
//	}
}
