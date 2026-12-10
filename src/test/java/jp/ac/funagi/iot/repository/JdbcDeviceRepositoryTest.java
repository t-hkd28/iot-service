package jp.ac.funagi.iot.repository;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import javax.sql.DataSource;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import jp.ac.funagi.iot.model.DeviceInput;
import jp.ac.funagi.iot.model.SensorLocation;

/** デバイスRepositoryのSQL引数、結果の復元、障害時の扱いを検証する。 */
class JdbcDeviceRepositoryTest {
	DataSource source;
	Connection connection;
	PreparedStatement statement;
	ResultSet rows;
	JdbcDeviceRepository repository;

	private DeviceInput input() {
		return new DeviceInput("D1", "測定器", 1L, "説明");
	}

	@BeforeEach
	void prepare() throws SQLException {
		source = mock(DataSource.class);
		connection = mock(Connection.class);
		statement = mock(PreparedStatement.class);
		rows = mock(ResultSet.class);
		when(source.getConnection()).thenReturn(connection);
		when(connection.prepareStatement(anyString())).thenReturn(statement);
		when(statement.executeQuery()).thenReturn(rows);
		repository = new JdbcDeviceRepository(source);
	}

	private void deviceRow() throws SQLException {
		when(rows.next()).thenReturn(true, false);
		when(rows.getString("DEVICE_ID")).thenReturn("D1");
		when(rows.getString("DEVICE_NAME")).thenReturn("測定器");
		when(rows.getLong("LOCATION_ID")).thenReturn(1L);
		when(rows.getString("LOCATION_NAME")).thenReturn("実習室");
		when(rows.getString("DESCRIPTION")).thenReturn("説明");
	}

	@Tag("extension")
	@Tag("I11")
	@Test
	void JDR_01_設置場所の取得と0件() throws SQLException {
		when(rows.next()).thenReturn(true, false);
		when(rows.getLong("LOCATION_ID")).thenReturn(1L);
		when(rows.getString("LOCATION_NAME")).thenReturn("実習室");
		assertEquals(List.of(new SensorLocation(1L, "実習室")), repository.findLocations());
		reset(rows);
		assertTrue(repository.findLocations().isEmpty());
	}

	@Tag("extension")
	@Tag("I11")
	@Test
	void JDR_02_デバイス一覧と0件() throws SQLException {
		deviceRow();
		assertEquals(1, repository.findAll().size());
		reset(rows);
		assertTrue(repository.findAll().isEmpty());
	}

	@Tag("extension")
	@Tag("I11")
	@Test
	void JDR_03_ID検索と未登録() throws SQLException {
		deviceRow();
		assertEquals("D1", repository.findById("D1").deviceId());
		verify(statement).setString(1, "D1");
		reset(rows);
		assertNull(repository.findById("NONE"));
	}

	@Tag("extension")
	@Tag("I11")
	@Test
	void JDR_04_登録値の設定() throws SQLException {
		repository.insert(input());
		verify(statement).setString(1, "D1");
		verify(statement).setString(2, "測定器");
		verify(statement).setLong(3, 1L);
		verify(statement).setString(4, "説明");
		verify(statement).executeUpdate();
	}

	@Tag("extension")
	@Tag("I11")
	@Test
	void JDR_05_登録時の一意制約と外部キー違反() throws SQLException {
		when(statement.executeUpdate()).thenThrow(new SQLException("重複", "23000", 1));
		assertThrows(IllegalStateException.class, () -> repository.insert(input()));
		when(statement.executeUpdate()).thenThrow(new SQLException("場所なし", "23000", 2291));
		assertThrows(IllegalArgumentException.class, () -> repository.insert(input()));
	}

	@Tag("extension")
	@Tag("I15")
	@Test
	void JDR_06_更新成功と未登録() throws SQLException {
		when(statement.executeUpdate()).thenReturn(1, 0);
		assertTrue(repository.update("D1", input()));
		assertFalse(repository.update("D1", input()));
		verify(statement, times(2)).setString(4, "D1");
	}

	@Tag("extension")
	@Tag("I17")
	@Test
	void JDR_07_削除成功と未登録() throws SQLException {
		when(statement.executeUpdate()).thenReturn(1, 0);
		assertTrue(repository.delete("D1"));
		assertFalse(repository.delete("D1"));
	}

	@Tag("extension")
	@Tag("I17")
	@Test
	void JDR_08_割当があるデバイスの削除は拒否() throws SQLException {
		when(statement.executeUpdate()).thenThrow(new SQLException("割当あり", "23000", 2292));
		var error = assertThrows(IllegalStateException.class, () -> repository.delete("D1"));
		assertTrue(error.getMessage().contains("解除"));
	}

	@Tag("extension")
	@Tag("I20")
	@Test
	void JDR_09_割当済みセンサー一覧() throws SQLException {
		when(rows.next()).thenReturn(true, true, false);
		when(rows.getString("SENSOR_ID")).thenReturn("S1", "S2");
		assertEquals(List.of("S1", "S2"), repository.findSensorIds("D1"));
		reset(rows);
		assertTrue(repository.findSensorIds("D1").isEmpty());
	}

	@Tag("extension")
	@Tag("I20")
	@Test
	void JDR_10_割当時の引数順() throws SQLException {
		repository.assign("D1", "S1");
		verify(statement).setString(1, "S1");
		verify(statement).setString(2, "D1");
	}

	@Tag("extension")
	@Tag("I20")
	@Test
	void JDR_11_割当時の制約エラー() throws SQLException {
		when(statement.executeUpdate()).thenThrow(new SQLException("重複", "23000", 1));
		assertThrows(IllegalStateException.class, () -> repository.assign("D1", "S1"));
		when(statement.executeUpdate()).thenThrow(new SQLException("対象なし", "23000", 2291));
		assertThrows(IllegalArgumentException.class, () -> repository.assign("D1", "S1"));
	}

	@Tag("extension")
	@Tag("I20")
	@Test
	void JDR_12_割当解除の成功と対象なし() throws SQLException {
		when(statement.executeUpdate()).thenReturn(1, 0);
		assertTrue(repository.unassign("D1", "S1"));
		assertFalse(repository.unassign("D1", "S1"));
		verify(statement, times(2)).setString(1, "D1");
		verify(statement, times(2)).setString(2, "S1");
	}

	@Tag("extension")
	@Tag("I11")
	@Test
	void JDR_13_接続障害を共通例外に変換() throws SQLException {
		var failure = new SQLException("DB故障");
		when(source.getConnection()).thenThrow(failure);
		assertSame(failure, assertThrows(RepositoryException.class,
				() -> repository.findLocations()).getCause());
	}

	@Tag("extension")
	@Tag("I11")
	@Test
	void JDR_14_JDBCリソースを解放する() throws SQLException {
		repository.findLocations();
		verify(rows).close();
		verify(statement).close();
		verify(connection).close();
	}
}
