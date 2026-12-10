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
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import jp.ac.funagi.iot.model.SensorData;
import jp.ac.funagi.iot.model.SensorDataFilter;
import jp.ac.funagi.iot.model.SensorType;

/** Test_02 / Test_03：JDBCの呼出しだけを検証。実Oracleには接続しない。 */
class JdbcSensorDataRepositoryTest {
	private DataSource source;
	private Connection connection;
	private PreparedStatement statement;
	private ResultSet rows;
	private JdbcSensorDataRepository repository;
	private final LocalDateTime time = LocalDateTime.parse("2026-11-20T10:00:00");

	@BeforeEach
	void prepare() throws SQLException {
		source = mock(DataSource.class);
		connection = mock(Connection.class);
		statement = mock(PreparedStatement.class);
		rows = mock(ResultSet.class);
		when(source.getConnection()).thenReturn(connection);
		when(connection.prepareStatement(anyString())).thenReturn(statement);
		when(statement.executeQuery()).thenReturn(rows);
		repository = new JdbcSensorDataRepository(source);
	}

	private SensorData sample() {
		return new SensorData("TRAIN-01", SensorType.TEMPERATURE, 23.5, "C", time);
	}

	private void prepareTwoRows() throws SQLException {
		when(statement.executeQuery()).thenReturn(rows);
		when(rows.next()).thenReturn(true, true, false);
		when(rows.getString("SENSOR_ID")).thenReturn("NEW", "OLD");
		when(rows.getString("SENSOR_TYPE")).thenReturn("TEMPERATURE", "HUMIDITY");
		when(rows.getDouble("SENSOR_VALUE")).thenReturn(23.5, 60.0);
		when(rows.getString("UNIT")).thenReturn("C", "%");
		when(rows.getTimestamp("MEASURED_AT")).thenReturn(Timestamp.valueOf(time),
				Timestamp.valueOf(time.minusMinutes(1)));
	}

	@Tag("baseline")
	@Tag("regression")
	@Test
	void T02_01_保存用SQLと値() throws SQLException {
		repository.save(sample());
		ArgumentCaptor<String> sql = ArgumentCaptor.forClass(String.class);
		verify(connection).prepareStatement(sql.capture());
		String text = sql.getValue().replaceAll("\\s+", " ").toUpperCase();
		assertTrue(text.contains("INSERT INTO SENSOR_DATA"));
		assertTrue(text.contains("SENSOR_ID, SENSOR_TYPE, SENSOR_VALUE, UNIT, MEASURED_AT"));
		verify(statement).setString(1, "TRAIN-01");
		verify(statement).setString(2, "TEMPERATURE");
		verify(statement).setDouble(3, 23.5);
		verify(statement).setString(4, "C");
		verify(statement).setTimestamp(5, Timestamp.valueOf(time));
		verify(statement).executeUpdate();
	}

	@Tag("baseline")
	@Tag("regression")
	@Test
	void T02_02_保存後に資源解放() throws SQLException {
		repository.save(sample());
		verify(statement).close();
		verify(connection).close();
	}

	@Tag("baseline")
	@Tag("regression")
	@Test
	void T02_03_接続失敗の例外変換() throws SQLException {
		SQLException cause = new SQLException("接続失敗");
		when(source.getConnection()).thenThrow(cause);
		RepositoryException ex = assertThrows(RepositoryException.class, () -> repository.save(sample()));
		assertSame(cause, ex.getCause());
	}

	@Tag("baseline")
	@Tag("regression")
	@Test
	void T03_01_検索の並びと件数() throws SQLException {
		prepareTwoRows();
		List<SensorData> result = repository.findAll(2);
		assertEquals(List.of(new SensorData("NEW", SensorType.TEMPERATURE, 23.5, "C", time),
				new SensorData("OLD", SensorType.HUMIDITY, 60.0, "%", time.minusMinutes(1))), result);
		ArgumentCaptor<String> sql = ArgumentCaptor.forClass(String.class);
		verify(connection).prepareStatement(sql.capture());
		String text = sql.getValue().replaceAll("\\s+", " ").toUpperCase();
		assertTrue(text.contains("ORDER BY MEASURED_AT DESC, ID DESC"));
		assertTrue(text.contains("ROWNUM <= ?"));
		verify(statement).setInt(1, 2);
	}

	@Tag("baseline")
	@Tag("regression")
	@Test
	void T03_02_検索結果ゼロ件() throws SQLException {
		when(statement.executeQuery()).thenReturn(rows);
		when(rows.next()).thenReturn(false);
		assertTrue(repository.findAll(5).isEmpty());
	}

	@Tag("baseline")
	@Tag("regression")
	@Test
	void T03_03_検索時のDB失敗() throws SQLException {
		SQLException cause = new SQLException("検索SQL準備失敗");
		when(connection.prepareStatement(anyString())).thenThrow(cause);
		RepositoryException ex = assertThrows(RepositoryException.class, () -> repository.findAll(5));
		assertSame(cause, ex.getCause());
	}

	@Tag("baseline")
	@Tag("regression")
	@Test
	void T03_04_検索後に資源解放() throws SQLException {
		when(statement.executeQuery()).thenReturn(rows);
		when(rows.next()).thenReturn(false);
		repository.findAll(5);
		verify(rows).close();
		verify(statement).close();
		verify(connection).close();
	}

	/** 追加検索テストで用いるSQL確認用ヘルパー。 */
	private String preparedSql() throws SQLException {
		ArgumentCaptor<String> captor = ArgumentCaptor.forClass(String.class);
		verify(connection).prepareStatement(captor.capture());
		return captor.getValue();
	}

	/** 追加検索テストで用いる1件の検索結果。 */
	private void oneRow() throws SQLException {
		when(rows.next()).thenReturn(true, false);
		when(rows.getString("SENSOR_ID")).thenReturn("TRAIN-01");
		when(rows.getString("SENSOR_TYPE")).thenReturn("TEMPERATURE");
		when(rows.getDouble("SENSOR_VALUE")).thenReturn(23.5);
		when(rows.getString("UNIT")).thenReturn("C");
		when(rows.getTimestamp("MEASURED_AT")).thenReturn(Timestamp.valueOf(time));
	}

	@Tag("extension")
	@Tag("I01")
	@Test
	void JSR_07_種別検索のバインド() throws SQLException {
		repository.search(10, new SensorDataFilter(SensorType.TEMPERATURE, null, null, null));
		verify(statement).setInt(1, 0);
		verify(statement).setString(2, "TEMPERATURE");
		verify(statement).setInt(3, 1);
		verify(statement).setInt(5, 1);
		verify(statement).setInt(7, 1);
		verify(statement).setInt(9, 10);
	}

	@Tag("extension")
	@Tag("I03")
	@Test
	void JSR_08_開始終了日時の境界条件() throws SQLException {
		repository.search(10, new SensorDataFilter(null, time, time.plusHours(1), null));
		verify(statement).setInt(3, 0);
		verify(statement).setTimestamp(4, Timestamp.valueOf(time));
		verify(statement).setInt(5, 0);
		verify(statement).setTimestamp(6, Timestamp.valueOf(time.plusHours(1)));
		assertTrue(preparedSql().contains("s.MEASURED_AT >= ?"));
		assertTrue(preparedSql().contains("s.MEASURED_AT < ?"));
	}

	@Tag("extension")
	@Tag("I22")
	@Test
	void JSR_09_場所だけの検索() throws SQLException {
		repository.search(10, new SensorDataFilter(null, null, null, 2L));
		verify(statement).setInt(7, 0);
		verify(statement).setLong(8, 2L);
		assertTrue(preparedSql().contains("SENSOR_ASSIGNMENT"));
	}

	@Tag("extension")
	@Tag("I22")
	@Test
	void JSR_10_複合条件は全項目を設定() throws SQLException {
		repository.search(10, new SensorDataFilter(SensorType.HUMIDITY, time, time.plusHours(1), 2L));
		verify(statement).setString(2, "HUMIDITY");
		verify(statement).setTimestamp(4, Timestamp.valueOf(time));
		verify(statement).setTimestamp(6, Timestamp.valueOf(time.plusHours(1)));
		verify(statement).setLong(8, 2L);
		verify(statement).setInt(9, 10);
	}

	@Tag("extension")
	@Tag("I01")
	@Test
	void JSR_11_未指定条件のフラグとSQLの保持() throws SQLException {
		repository.search(10, new SensorDataFilter(SensorType.HUMIDITY, null, null, null));
		verify(statement).setInt(3, 1);
		verify(statement).setInt(5, 1);
		verify(statement).setInt(7, 1);
		verify(statement).setNull(eq(8), eq(java.sql.Types.NUMERIC));
		assertTrue(preparedSql().contains("EXISTS"));
	}

	@Tag("extension")
	@Tag("I01")
	@Test
	void JSR_12_検索結果の復元と0件() throws SQLException {
		oneRow();
		assertEquals(List.of(sample()), repository.search(10,
				new SensorDataFilter(SensorType.TEMPERATURE, null, null, null)));
		reset(rows);
		assertTrue(repository.search(10,
				new SensorDataFilter(SensorType.TEMPERATURE, null, null, null)).isEmpty());
	}

	@Tag("extension")
	@Tag("I01")
	@Test
	void JSR_13_検索時のDB例外() throws SQLException {
		var error = new SQLException("検索エラー");
		when(statement.executeQuery()).thenThrow(error);
		assertSame(error, assertThrows(RepositoryException.class, () -> repository.search(10,
				new SensorDataFilter(SensorType.TEMPERATURE, null, null, null))).getCause());
	}

	@Tag("extension")
	@Tag("I22")
	@Test
	void JSR_14_SQLの順序制御と場所未指定() throws SQLException {
		repository.search(10, new SensorDataFilter(SensorType.TEMPERATURE, null, null, null));
		String sql = preparedSql();
		assertTrue(sql.contains("ORDER BY s.MEASURED_AT DESC, s.ID DESC"));
		assertTrue(sql.contains("ROWNUM <= ?"));
		assertTrue(sql.contains("? = 1 OR EXISTS"));
	}
}
