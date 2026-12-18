package jp.ac.funagi.iot.repository;

import javax.sql.DataSource;

import org.eclipse.microprofile.config.inject.ConfigProperty;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Instance;
import jakarta.enterprise.inject.Produces;
import jakarta.inject.Inject;
import jp.ac.funagi.iot.config.StorageType;

/** 【訓練生実装】設定値に応じてRepository実装を1つ生成する。 */
@ApplicationScoped
public class RepositoryProducer {

    @ConfigProperty(name = "app.storage.type")
    StorageType storageType;

//    @ConfigProperty(name = "app.csv.path")
//    String csvPath;

    @Inject
    Instance<DataSource> dataSource;


    @Produces
    @ApplicationScoped
    public SensorDataRepository createRepository() {
        return switch (storageType) {
			case JDBC -> new JdbcSensorDataRepository(dataSource.get());
//			case CSV -> new CsvSensorDataRepository(Path.of(csvPath));
			case CSV -> throw new IllegalArgumentException("CSV保存方式は利用できません");
		};
    }
}
