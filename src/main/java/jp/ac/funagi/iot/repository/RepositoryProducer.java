package jp.ac.funagi.iot.repository;

import javax.sql.DataSource;

import org.eclipse.microprofile.config.inject.ConfigProperty;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Instance;
import jakarta.enterprise.inject.Produces;
import jakarta.inject.Inject;
import jp.ac.funagi.iot.config.StorageType;

/**
 * 設定値に応じてJDBCなどの保存方式のRepositoryを生成し、CDI Beanとして提供する。
 */
@ApplicationScoped
public class RepositoryProducer {

	/** 設定ファイルで選択した保存方式。 */
	@ConfigProperty(name = "app.storage.type")
	StorageType storageType;

	/** データベースへの接続を取得するDataSource。 */
	@Inject
	Instance<DataSource> dataSource;

	/**
	 * app.storage.typeの値に応じたRepository実装を生成する。
	 *
	 * @return アプリケーションで使用するRepository
	 */
	@Produces
	@ApplicationScoped
	public SensorDataRepository createRepository() {
		// 呼び出し側にはインターフェースを公開し、保存方式の違いを隠蔽する。
		return switch (storageType) {
		case JDBC -> new JdbcSensorDataRepository(dataSource.get());
		case CSV -> throw new IllegalArgumentException("CSV保存方式は利用できません");
		};
	}

	/**
	 * 設定された保存方式に応じてデバイスRepositoryを生成する。
	 *
	 * @return デバイス管理用Repository
	 */
	@Produces
	@ApplicationScoped
	public DeviceRepository createDeviceRepository() {
		return switch (storageType) {
		case JDBC -> new JdbcDeviceRepository(dataSource.get());
		case CSV -> throw new IllegalArgumentException("CSV保存方式は利用できません");
		};
	}
}
