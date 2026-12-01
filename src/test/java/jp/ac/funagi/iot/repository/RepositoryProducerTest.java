package jp.ac.funagi.iot.repository;

import static org.junit.jupiter.api.Assertions.*;

import java.nio.file.Files;
import java.nio.file.Path;

import javax.sql.DataSource;

import jakarta.enterprise.inject.Instance;
import jakarta.inject.Inject;

import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.junit.TestProfile;
import jp.ac.funagi.iot.config.StorageType;
import jp.ac.funagi.iot.support.CsvStorageProfile;

/** CSV設定でQuarkusを起動し、CDIから実際のRepositoryを受け取る。 */
@QuarkusTest
@TestProfile(CsvStorageProfile.class)
class RepositoryProducerTest {
	@Inject
	SensorDataRepository repository;
	@Inject
	RepositoryProducer producer;

	@ConfigProperty(name = "app.storage.type")
    StorageType storageType;

    @ConfigProperty(name = "app.csv.path")
    String csvPath;

    @Inject
    Instance<DataSource> dataSource;
	
	@Test
	@Disabled("未実装：対応テストケースを完成後に解除")
	void T05_01_CSV方式を注入() {
		// TODO（対応するテスト仕様書を参照）：CDIから注入したRepositoryの実体がCSV用であり、保存先ファイルが用意されることを確認する。注入時のプロキシに注意する。
		assertTrue(Files.exists((Path)csvPath));
	}

	@Test
	@Disabled("未実装：対応テストケースを完成後に解除")
	void T05_03_DB接続なしでCSVを利用() {
		// TODO（対応するテスト仕様書を参照）：Oracleへの接続なしでCSV用の部品を使用できることを確認する。実体の種類を確認する場合はCDIプロキシを考慮する。
		
	}
}
