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
import jp.ac.funagi.iot.model.SensorType;

/** 【訓練生実装】JDBCを使ってOracle Databaseとやり取りする。 */
public class JdbcSensorDataRepository
		extends AbstractSensorDataRepository {

	private final DataSource dataSource;

	public JdbcSensorDataRepository(DataSource dataSource) {
		this.dataSource = dataSource;
	}

	@Override
	protected void doSave(SensorData data) {
		// TODO: PreparedStatementでSENSOR_DATAへINSERTする。
		// TODO: Connection / PreparedStatementは
		//    	try-with-resourcesで確実に閉じる。

		String sql = "INSERT INTO sensor_data("
				+ "sensor_id, sensor_type, sensor_value, unit, measured_at"
				+ ") VALUES(?, ?, ?, ?, ?)";
		
		try (Connection con 
				= dataSource.getConnection();
				PreparedStatement ps = con.prepareStatement(sql))
		{
			//		◆↓SQLに投げる文なのに、javaのenum等を使って、結局javaの
			//		Stringに変換してPreparedStatementにsetするのが混乱してくる。
			//		ps.setString(2, data.sensorType().toString());これがNGで、
			//		ps.setString(2, data.sensorType().name());がOKなのはなぜだろうか？
			//		→name
			//		public final String name()
			//		enum宣言で宣言されているとおりのenum定数の名前を返します。
			//		ほとんどのプログラマは、このメソッドよりもtoString()メソッドを使用するよう
			//		にしてください。
			//		これは、toStringメソッドの方がユーザーフレンドリな名前を返すことが
			//		できるからです。 このメソッドは、リリース間で変わることがないname値自体の
			//		取得に依存するような特殊な状況で主に使用するために設計されています。
			//		戻り値:
			//		このenum定数の名前
			//		→name()：Javaの言語仕様上、final メソッドになっており、
			//		誰にも上書き（オーバーライド）できない。常に宣言通りの定数名
			//		（"TEMPERATURE" など）が返りる。為今回はこちらが適している。
			//		◆日時文字列の変換について：
			//		Java 8以降の標準日時APIである java.time.LocalDateTime と、
			//		JDBCが要求する java.sql.Timestamp の型ギャップを埋める必要。
			//		JDBCの古典的かつ確実な相互運用性を保証するためには→なぜ古典的？、
			//		java.sql.Timestamp.valueOf(data.measuredAt()) を用いて明示的に
			//		Timestamp オブジェクトへ変換した上で 
			//		setTimestamp(index, timestamp) を呼び出す手法が最も堅牢である。
			//		→なぜ堅牢？
			//		→予測変換候補でsetTimeもあったが、setTimeStampとの違いは？
					ps.setString(1, data.sensorId());
					ps.setString(2, data.sensorType().name());
					ps.setDouble(3, data.value());
					ps.setString(4, data.unit());
					ps.setTimestamp(5, Timestamp.valueOf(data.measuredAt())); 
			//		ps.setObject(5, data.measuredAt());
			//		→PreparedStatementを使っている場合setObjectで渡せる事も多い
			//		というのはなぜ？
			//		◆ 一般的なnull対策の書き方三項演算子（nullならnull、あればTimestampに変換）
			//		ps.setTimestamp(5, data.measuredAt() != null
			//		? Timestamp.valueOf(data.measuredAt()) : null);
					
					ps.executeUpdate();
//					データを変更する命令全般（INSERT / UPDATE / DELETE）を実行
//					するときに使うメソッド。
//					表データは返ってこず、影響を受けた行数＝数字が1つ返ってくるだけ
//					で、同じ処理なので一つにまとめられた。
					
		}
		catch (SQLException e)
		{
			throw new RepositoryException(
					"センサーデータの登録に失敗しました。", e);
			// SQLException をプロジェクト共通の非検査例外でラップして再スロー
//			◆なぜラップする必要があるのか？
//			→１．呼び出し元のSensorDataRepositoryインスタンスを内部に持つ、
//			SensorDataServiceはCSVかDBにしまうか何て知ったことではないので、
//			SQLExceptionは投げず、より包括的なエラーにする。
//			2.検査例外では、呼び出し元各層がいちいちエラー処理書く必要があり、
//			コードが煩雑になる。→最後のGlobalExceptionMappersだけキャッチする
//			仕様になっているので、キャッチさせずに素通りさせるために非検査例外にする。
		}

	}

	@Override
	protected List<SensorData> doFindAll(int limit)
	{
		// TODO: 測定日時の降順で最大limit件をSELECTする。
		// TODO: ResultSetの各行をSensorDataに変換してListで返す。
		
		List<SensorData> dataList = new ArrayList<>();
		String sql = 
				"SELECT * FROM "
				+ "("
				+ "SELECT * "
				+ "FROM sensor_data "
				+ "ORDER BY measured_at DESC, id DESC"
				+ ") "
				+ "WHERE ROWNUM <= ?";
		
		try (Connection con = dataSource.getConnection();
				PreparedStatement ps = con.prepareStatement(sql))
		{
			ps.setInt(1, limit);
			try (ResultSet rs = ps.executeQuery()) 
			{
				while(rs.next())
				{
					dataList.add(
							new SensorData(
									rs.getString("SENSOR_ID"),
									SensorType.valueOf(rs.getString("SENSOR_TYPE")), 
									rs.getDouble("SENSOR_VALUE"),
									rs.getString("UNIT"),
									rs.getTimestamp("MEASURED_AT").toLocalDateTime())
							);
				}
			}
		} 
		catch (SQLException e) 
		{
			throw new RepositoryException(
					"センサーデータの取得に失敗しました。", e);
		}
		
		return dataList;
	}
}





















