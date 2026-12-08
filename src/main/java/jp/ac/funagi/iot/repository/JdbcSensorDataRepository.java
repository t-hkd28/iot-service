package jp.ac.funagi.iot.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;

import javax.sql.DataSource;

import jp.ac.funagi.iot.model.SensorData;

/** 【訓練生実装】JDBCを使ってOracle Databaseとやり取りする。 */
public class JdbcSensorDataRepository extends AbstractSensorDataRepository {

	private final DataSource dataSource;

	public JdbcSensorDataRepository(DataSource dataSource) {
		this.dataSource = dataSource;
	}

	@Override
	protected void doSave(SensorData data) {

		String sql = "INSERT INTO sensor_data("
				+ "sensor_id, sensor_type, sensor_value, unit, measured_at"
				+ ") VALUES(?, ?, ?, ?, ?)";

		try (Connection con = dataSource.getConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {
			
			ps.setString(1, data.sensorId());
			ps.setString(2, data.sensorType().name());
			ps.setDouble(3, data.value());
			ps.setString(4, data.unit());
			ps.setTimestamp(5, Timestamp.valueOf(data.measuredAt()));

			ps.executeUpdate();

		} catch (SQLException e) {
			// SQLException をプロジェクト共通の非検査例外でラップして再スロー
			// 呼び出し元（SensorDataService）をDB固有の例外に依存させないため、汎用的な例外に変換する。
			// 各層での例外処理を省き、GlobalExceptionMappersで一括対応できるよう非検査例外でラップする。
			throw new RepositoryException(
					"センサーデータの登録に失敗しました。", e);
		}
	}

	@Override
	protected List<SensorData> doFindAll(int limit) {
		// TODO: 測定日時の降順で最大limit件をSELECTする。
		// TODO: ResultSetの各行をSensorDataに変換してListで返す。
		throw new UnsupportedOperationException("TODO: JDBCによるSELECTを実装してください");
	}
}
