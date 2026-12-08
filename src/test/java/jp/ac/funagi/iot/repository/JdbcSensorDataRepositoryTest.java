package jp.ac.funagi.iot.repository;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;

import javax.sql.DataSource;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import jp.ac.funagi.iot.model.SensorData;
import jp.ac.funagi.iot.model.SensorType;
import jp.ac.funagi.iot.repository.SensorDataRepository.RepositoryException;

/** Test_02/03：DB接続の振る舞いをMockitoで代替する。 */
class JdbcSensorDataRepositoryTest {
	private DataSource source;
	private Connection connection;
	private PreparedStatement statement;
	private ResultSet rows;
	private JdbcSensorDataRepository repository;

	@BeforeEach
	void prepare() throws SQLException {
		source = mock(DataSource.class);
		connection = mock(Connection.class);
		statement = mock(PreparedStatement.class);
		rows = mock(ResultSet.class);
		when(source.getConnection()).thenReturn(connection);
		when(connection.prepareStatement(anyString())).thenReturn(statement);
		repository = new JdbcSensorDataRepository(source);
	}

	/**
	 * T02-01	DB接続と登録処理が成功する条件を準備し、
	 * 温度23.5・識別子「TRAIN-01」・単位「C」・2026年11月20日10時のデータを1件保存する。
	 * センサーデータ表に5項目を登録するSQLが準備され、各項目の値が正しい順序と型で設定され、登録処理が1回実行される。
	 * @throws SQLException
	 */
	@Test
	void T02_01_保存用SQLと値() throws SQLException {

		SensorData data = new SensorData(
				"TRAIN-01", SensorType.TEMPERATURE, 23.5, "C",
				LocalDateTime.parse("2026-11-20T10:00:00"));

		repository.doSave(data);

		verify(connection).prepareStatement(
				"INSERT INTO sensor_data("
						+ "sensor_id, sensor_type, sensor_value, unit, measured_at"
						+ ") VALUES(?, ?, ?, ?, ?)");
		verify(statement).setString(1, data.sensorId());
		verify(statement).setString(2, data.sensorType().name());
		verify(statement).setDouble(3, data.value());
		verify(statement).setString(4, data.unit());
		verify(statement).setTimestamp(5, Timestamp.valueOf(data.measuredAt()));
		verify(statement).executeUpdate();

	}

	/**
	 * T02-02	正常なデータ1件を登録する。
	 * 登録処理の終了後、SQL実行に使った資源とDB接続がそれぞれ解放される。
	 * @throws SQLException
	 */
	@Test
	void T02_02_保存後に資源解放() throws SQLException {

		SensorData data = new SensorData(
				"TRAIN-01", SensorType.TEMPERATURE, 23.5, "C",
				LocalDateTime.parse("2026-11-20T10:00:00"));

		repository.doSave(data);

		verify(statement).close();
		verify(connection).close();
	}

	/**
	 * T02-03	DB接続を開始できない条件を用意して保存を試みる。
	 * 	データアクセスの失敗を表す例外が発生し、元のDB接続エラーの情報が保持される。
	 * @throws SQLException
	 */
	@Test
	void T02_03_接続失敗の例外変換() throws SQLException {

		SQLException expected = new SQLException();
		when(source.getConnection()).thenThrow(expected);

		SensorData data = new SensorData(
				"TRAIN-01", SensorType.TEMPERATURE, 23.5, "C",
				LocalDateTime.parse("2026-11-20T10:00:00"));

		RepositoryException actual = assertThrows(RepositoryException.class,
				() -> repository.doSave(data));

		assertSame(expected, actual.getCause());
	}

	/**
	 * 条件：測定日時の異なる2件を、新しいデータから順に返す条件を用意し、2件の取得を要求する。
	 * 期待：指定件数以内の2件が正しく変換される。
	 * 検索SQLには新しい日時を優先し、同日時では後から登録されたものを優先する並び順と、件数制限がある。
	 * @throws SQLException
	 */
	@Test
	void T03_01_検索の並びと件数() throws SQLException {

		String sql = "SELECT * FROM "
				+ "("
				+ "SELECT * "
				+ "FROM sensor_data "
				+ "ORDER BY measured_at DESC, id DESC"
				+ ") "
				+ "WHERE ROWNUM <= ?";

		List<SensorData> expected = List.of(
				new SensorData("TMP01", SensorType.TEMPERATURE, 23.5, "C", LocalDateTime.parse("2026-11-19T11:00:00")),
				new SensorData("TMP02", SensorType.TEMPERATURE, 23.0, "C", LocalDateTime.parse("2026-11-19T10:30:00")));

		when(statement.executeQuery()).thenReturn(rows);
		when(rows.next()).thenReturn(true, true, false);

		when(rows.getString("SENSOR_ID")).thenReturn(expected.get(0).sensorId(), expected.get(1).sensorId());
		when(rows.getString("SENSOR_TYPE"))
				.thenReturn(expected.get(0).sensorType().name(), expected.get(1).sensorType().name());
		when(rows.getDouble("SENSOR_VALUE")).thenReturn(expected.get(0).value(), expected.get(1).value());
		when(rows.getString("UNIT")).thenReturn(expected.get(0).unit(), expected.get(1).unit());
		when(rows.getTimestamp("MEASURED_AT")).thenReturn(Timestamp.valueOf(expected.get(0).measuredAt()),
				Timestamp.valueOf(expected.get(1).measuredAt()));

		int limit = 2;
		List<SensorData> actual = repository.doFindAll(limit);

		assertEquals(List.of(
				new SensorData("TMP01", SensorType.TEMPERATURE, 23.5, "C", LocalDateTime.parse("2026-11-19T11:00:00")),
				new SensorData("TMP02", SensorType.TEMPERATURE, 23.0, "C", LocalDateTime.parse("2026-11-19T10:30:00"))),
				actual);

		verify(connection).prepareStatement(sql);
		verify(statement).setInt(1, limit);
	}

	/**
	 * 	条件：検索結果が0件になる条件を用意し、5件の取得を要求する。
	 * 期待：空の一覧が返され、異常終了しない。
	 * @throws SQLException
	 */
	@Test
	void T03_02_検索結果ゼロ件() throws SQLException {

		String sql = "SELECT * FROM "
				+ "("
				+ "SELECT * "
				+ "FROM sensor_data "
				+ "ORDER BY measured_at DESC, id DESC"
				+ ") "
				+ "WHERE ROWNUM <= ?";

		when(statement.executeQuery()).thenReturn(rows);
		when(rows.next()).thenReturn(false);

		int limit = 5;
		List<SensorData> actual = repository.doFindAll(limit);

		assertNotNull(actual);
		assertTrue(actual.isEmpty());
		verify(connection).prepareStatement(sql);
		verify(statement).setInt(1, limit);
	}

	/**
	 * 	条件：検索SQLを準備するときにDBエラーが起きる条件を用意する。
	 * 期待：データアクセスの失敗を表す例外が発生し、元のDBエラー情報が保持される。
	 * @throws SQLException
	 */
	@Test
	void T03_03_検索時のDB失敗() throws SQLException {

		SQLException expected = new SQLException("SQL準備エラー");
		when(connection.prepareStatement(anyString())).thenThrow(expected);

		int limit = 1000;
		RepositoryException actual = assertThrows(RepositoryException.class, () -> repository.doFindAll(limit));

		assertSame(expected, actual.getCause());
	}
	
	/**
	 * 	条件：検索でデータを正常に取得する。	
	 * 期待：検索結果、SQL実行に使った資源、DB接続がすべて解放される。
	 * @throws SQLException
	 */
	@Test
	void T03_04_検索後に資源解放() throws SQLException {

		when(statement.executeQuery()).thenReturn(rows);
		when(rows.next()).thenReturn(false);

		repository.doFindAll(1000);

		verify(rows).close();
		verify(statement).close();
		verify(connection).close();
	}
}
