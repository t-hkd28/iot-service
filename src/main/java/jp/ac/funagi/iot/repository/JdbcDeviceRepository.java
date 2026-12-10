package jp.ac.funagi.iot.repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import javax.sql.DataSource;

import jp.ac.funagi.iot.model.DeviceInput;
import jp.ac.funagi.iot.model.SensorDevice;
import jp.ac.funagi.iot.model.SensorLocation;

/** Oracle DBから設置場所・デバイス・センサー割当を読み書きする。 */
public class JdbcDeviceRepository extends AbstractDeviceRepository {

	/** データベースへの接続を取得するDataSource。 */
	/** 接続プールからDB接続を取得するためのDataSource。 */
	private final DataSource dataSource;

	/** @param dataSource DB接続用のDataSource */
	public JdbcDeviceRepository(DataSource dataSource) {
		this.dataSource = dataSource;
	}

	/** {@inheritDoc} */
	@Override
	protected List<SensorLocation> doFindLocations() {
		throw new UnsupportedOperationException("追加課題：未実装");
	}

	/** {@inheritDoc} */
	@Override
	protected List<SensorDevice> doFindAll() {
		throw new UnsupportedOperationException("追加課題：未実装");
	}

	/** {@inheritDoc} */
	@Override
	protected SensorDevice doFindById(String deviceId) {
		throw new UnsupportedOperationException("追加課題：未実装");
	}

	/** DBの1行からデバイス情報を復元する。 */
	private SensorDevice readDevice(ResultSet rs) throws SQLException {
		throw new UnsupportedOperationException("追加課題：未実装");
	}

	/** {@inheritDoc} */
	@Override
	protected void doInsert(DeviceInput input) {
		throw new UnsupportedOperationException("追加課題：未実装");
	}

	/** {@inheritDoc} */
	@Override
	protected boolean doUpdate(String deviceId, DeviceInput input) {
		throw new UnsupportedOperationException("追加課題：未実装");
	}

	/** {@inheritDoc} */
	@Override
	protected boolean doDelete(String deviceId) {
		throw new UnsupportedOperationException("追加課題：未実装");
	}

	/** {@inheritDoc} */
	@Override
	protected List<String> doFindSensorIds(String deviceId) {
		throw new UnsupportedOperationException("追加課題：未実装");
	}

	/** {@inheritDoc} */
	@Override
	protected void doAssign(String deviceId, String sensorId) {
		throw new UnsupportedOperationException("追加課題：未実装");
	}

	/** {@inheritDoc} */
	@Override
	protected boolean doUnassign(String deviceId, String sensorId) {
		throw new UnsupportedOperationException("追加課題：未実装");
	}

	/** SQL例外を共通のRepository例外に変換する。 */
	private RepositoryException repositoryError(SQLException e) {
		return new RepositoryException("デバイス情報のDB操作に失敗しました。", e);
	}
}
