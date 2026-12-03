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
import org.junit.jupiter.api.Disabled;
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

	@Test
//	@Disabled("未実装：対応テストケースを完成後に解除")
	void T02_01_保存用SQLと値() throws SQLException{
		// TODO（対応するテスト仕様書を参照）：
//		1件保存し、テーブル名・項目の順序・値の型・実行回数を確認する。
		/*T02-01	DB接続と登録処理が成功する条件を準備し、
		 * 温度23.5・識別子「TRAIN-01」・単位「C」・2026年11月20日10時の
		 * データを1件保存する。
		 * 	センサーデータ表に5項目を登録するSQLが準備され、
		 * 各項目の値が正しい順序と型で設定され、登録処理が1回実行される。*/
		
		SensorData data
		= new SensorData(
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

	@Test
//	@Disabled("未実装：対応テストケースを完成後に解除")
	void T02_02_保存後に資源解放() throws SQLException {
		// TODO（対応するテスト仕様書を参照）：
//		データ登録後に接続・SQL操作用の資源が解放されることを確認する。
		/*T02-02	正常なデータ1件を登録する。
		 * 	登録処理の終了後、SQL実行に使った資源とDB接続がそれぞれ解放される。*/
	
		SensorData data
		= new SensorData(
				"TRAIN-01", SensorType.TEMPERATURE, 23.5, "C", 
				LocalDateTime.parse("2026-11-20T10:00:00"));
		
		repository.doSave(data);
		
		verify(statement).close();
		verify(connection).close();
	}

	@Test
//	@Disabled("未実装：対応テストケースを完成後に解除")
	void T02_03_接続失敗の例外変換() 
			throws RepositoryException, SQLException 
	{
		// TODO（対応するテスト仕様書を参照）：
//		DB接続失敗を再現し、原因情報を失わずに例外が通知されることを確認する。
		/*T02-03	DB接続を開始できない条件を用意して保存を試みる。
		 * 	データアクセスの失敗を表す例外が発生し、元のDB接続エラーの情報が
		 * 保持される。*/
		
		when(statement.executeUpdate())
		.thenThrow(new SQLException());
		
		SensorData data
		= new SensorData(
				"TRAIN-01", SensorType.TEMPERATURE, 23.5, "C", 
				LocalDateTime.parse("2026-11-20T10:00:00"));
		
		RepositoryException ex =
		assertThrows(RepositoryException.class,
				()->repository.doSave(data));
		
		assertInstanceOf(SQLException.class ,ex.getCause());
	}

	@Test
	@Disabled("未実装：対応テストケースを完成後に解除")
	void T03_01_検索の並びと件数() {
		// TODO（対応するテスト仕様書を参照）：
//		新旧2件の検索結果を再現し、値・並び順と件数指定を確認する。
		/*条件：
		 * 測定日時の異なる2件を、新しいデータから順に返す条件を用意し、
		 * 2件の取得を要求する。
		 * 	期待：
		 * 指定件数以内の2件が正しく変換される。
		 * 検索SQLには新しい日時を優先し、同日時では後から登録されたものを
		 * 優先する並び順と、件数制限がある。*/
		
		when(statement.executeQuery()).thenReturn(rows);
		when(rows.next()).thenReturn(true, true, false);
		when(rows.getString("SENSOR_ID")).thenReturn(null, null);
		when(SensorType.valueOf(rs.getString("SENSOR_TYPE")))
		.thenReturn(null, null);
		when(rs.getDouble("SENSOR_VALUE")).thenReturn(null, null);
		when(rs.getString("UNIT")).thenReturn(null, null);
		when(rs.getTimestamp("MEASURED_AT").toLocalDateTime())).thenReturn(null, null);
		
		int limit = 1000;
		List<SensorData> acutal = repository.doFindAll(limit);
		
	}

	@Test
	@Disabled("未実装：対応テストケースを完成後に解除")
	void T03_02_検索結果ゼロ件() {
		// TODO（対応するテスト仕様書を参照）：
//		検索結果がない場合に空の一覧となることを確認する。
		/*条件：
		 * 検索結果が0件になる条件を用意し、5件の取得を要求する。
		 * 	期待：
		 * 空の一覧が返され、異常終了しない。*/
		
		
	}

	@Test
	@Disabled("未実装：対応テストケースを完成後に解除")
	void T03_03_検索時のDB失敗() {
		// TODO（対応するテスト仕様書を参照）：
//		SQL準備中のDB障害を再現し、適切な例外となることを確認する。
		/*条件：
		 * 検索SQLを準備するときにDBエラーが起きる条件を用意する。
		 * 期待：
		 * 	データアクセスの失敗を表す例外が発生し、元のDBエラー情報が保持される。*/
	}

	@Test
	@Disabled("未実装：対応テストケースを完成後に解除")
	void T03_04_検索後に資源解放() {
		// TODO（対応するテスト仕様書を参照）：
//		検索終了後に結果・SQL・接続の資源が解放されることを確認する。
		/*条件：
		 * 検索でデータを正常に取得する。	
		 * 期待：
		 * 検索結果、SQL実行に使った資源、DB接続がすべて解放される。*/
		
		
		
	}
}
