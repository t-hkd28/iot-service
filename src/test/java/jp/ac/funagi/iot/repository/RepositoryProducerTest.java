package jp.ac.funagi.iot.repository;

import static org.junit.jupiter.api.Assertions.*;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;

import jakarta.inject.Inject;

import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.junit.jupiter.api.Test;

import io.quarkus.arc.ClientProxy;
import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.junit.TestProfile;
import jp.ac.funagi.iot.model.SensorData;
import jp.ac.funagi.iot.model.SensorType;
import jp.ac.funagi.iot.support.CsvStorageProfile;

/** CSV設定でQuarkusを起動し、CDIから実際のRepositoryを受け取る。 */
@QuarkusTest
@TestProfile(CsvStorageProfile.class)
class RepositoryProducerTest {
	@Inject
	SensorDataRepository repository;
	@Inject
	RepositoryProducer producer;


    @ConfigProperty(name = "app.csv.path")
    String csvPath;
	
	@Test
	void T05_01_CSV方式を注入() {
		assertInstanceOf(CsvSensorDataRepository.class, ClientProxy.unwrap(repository));
		assertTrue(Files.exists(Path.of(csvPath)) && !Files.isDirectory(Path.of(csvPath)));
	}

	@Test
	void T05_03_DB接続なしでCSVを利用() {
		SensorType testSensor = SensorType.TEMPERATURE;
		SensorData testData = new SensorData("TRAIN-01",testSensor, 23.5, "C", LocalDateTime.now()); 
		assertDoesNotThrow(() -> repository.save(testData));
	}
}
