package jp.ac.funagi.iot.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import jp.ac.funagi.iot.model.SensorData;
import jp.ac.funagi.iot.model.SensorDataFilter;
import jp.ac.funagi.iot.model.SensorType;

/**
 * JDBCとDataSourceを使用して、センサーデータをリレーショナルデータベースに保存する。
 * <p>SQLの実行と結果セットの変換を担当し、入力検証は基底クラスに任せる。</p>
 */
public class JdbcSensorDataRepository extends AbstractSensorDataRepository {

	/** センサーデータを1件登録するSQL。 */
	private static final String INSERT_SQL = """
			INSERT INTO SENSOR_DATA (SENSOR_ID, SENSOR_TYPE, SENSOR_VALUE, UNIT, MEASURED_AT)
			VALUES (?, ?, ?, ?, ?)
			""";
	/** 新しい順に指定件数を取得するSQL。 */
	private static final String SELECT_SQL = """
			SELECT * FROM (
			    SELECT SENSOR_ID, SENSOR_TYPE, SENSOR_VALUE, UNIT, MEASURED_AT FROM SENSOR_DATA
			    ORDER BY MEASURED_AT DESC, ID DESC
			) WHERE ROWNUM <= ?
			""";

	/** データベースへの接続を取得するDataSource。 */
	private final DataSource dataSource;

	/**
	 * DB接続を取得するDataSourceを設定する。
	 *
	 * @param dataSource 接続プールを管理するDataSource
	 */
	public JdbcSensorDataRepository(DataSource dataSource) {
		this.dataSource = dataSource;
	}

	/**
	 * PreparedStatementを使ってセンサーデータを1件登録する。
	 *
	 * @param data 保存するセンサーデータ
	 * @throws RepositoryException SQL実行に失敗した場合
	 */
	@Override
	public void doSave(SensorData data) {
		try (Connection con = dataSource.getConnection();
				PreparedStatement ps = con.prepareStatement(INSERT_SQL)) {
			// SQLのプレースホルダーに値を設定し、SQL文字列への値の連結を避ける。
			ps.setString(1, data.sensorId());
			ps.setString(2, data.sensorType().name());
			ps.setDouble(3, data.value());
			ps.setString(4, data.unit());
			ps.setTimestamp(5, Timestamp.valueOf(data.measuredAt()));

			ps.executeUpdate();
		} catch (SQLException e) {
			throw new RepositoryException("DBへのセンサーデータ登録に失敗しました。", e);
		}
	}

	/**
	 * 測定日時の新しい順に最大limit件を取得する。
	 *
	 * @param limit 取得する最大件数
	 * @return DBから復元したセンサーデータの一覧
	 * @throws RepositoryException SQL実行または結果の変換に失敗した場合
	 */
	@Override
	public List<SensorData> doFindAll(int limit) {
		List<SensorData> result = new ArrayList<>();

		try (Connection con = dataSource.getConnection();
				PreparedStatement ps = con.prepareStatement(SELECT_SQL)) {

			ps.setInt(1, limit);
			// ResultSetを順に読み取り、DBの各行をSensorDataへ変換する。
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					result.add(readSensorData(rs));
				}
			}
		} catch (SQLException e) {
			throw new RepositoryException("DBからのセンサーデータ取得に失敗しました。", e);
		}

		return result;
	}

	/** 条件を固定SQLのパラメータで指定し、測定日時の新しい順で取得する。 */
	@Override
	protected List<SensorData> doSearch(int limit, SensorDataFilter filter) {
		throw new UnsupportedOperationException("追加課題：未実装");
	}

	/** 検索と一覧取得に共通のResultSet変換。 */
	private SensorData readSensorData(ResultSet rs) throws SQLException {
		return new SensorData(
				rs.getString("SENSOR_ID"),
				SensorType.valueOf(rs.getString("SENSOR_TYPE")),
				rs.getDouble("SENSOR_VALUE"),
				rs.getString("UNIT"),
				rs.getTimestamp("MEASURED_AT").toLocalDateTime());
	}

}
