package jp.ac.funagi.iot.repository;

import java.util.List;

import jp.ac.funagi.iot.model.DeviceInput;
import jp.ac.funagi.iot.model.SensorDevice;
import jp.ac.funagi.iot.model.SensorLocation;

/** 保存先に共通する取得結果の保護とIDの確認を行う抽象クラス。 */
public abstract class AbstractDeviceRepository implements DeviceRepository {

	/** {@inheritDoc} */
	@Override
	public final List<SensorLocation> findLocations() {
		throw new UnsupportedOperationException("追加課題：未実装");
	}

	/** {@inheritDoc} */
	@Override
	public final List<SensorDevice> findAll() {
		throw new UnsupportedOperationException("追加課題：未実装");
	}

	/** {@inheritDoc} */
	@Override
	public final SensorDevice findById(String deviceId) {
		throw new UnsupportedOperationException("追加課題：未実装");
	}

	/** {@inheritDoc} */
	@Override
	public final void insert(DeviceInput input) {
		throw new UnsupportedOperationException("追加課題：未実装");
	}

	/** {@inheritDoc} */
	@Override
	public final boolean update(String deviceId, DeviceInput input) {
		throw new UnsupportedOperationException("追加課題：未実装");
	}

	/** {@inheritDoc} */
	@Override
	public final boolean delete(String deviceId) {
		throw new UnsupportedOperationException("追加課題：未実装");
	}

	/** {@inheritDoc} */
	@Override
	public final List<String> findSensorIds(String deviceId) {
		throw new UnsupportedOperationException("追加課題：未実装");
	}

	/** {@inheritDoc} */
	@Override
	public final void assign(String deviceId, String sensorId) {
		throw new UnsupportedOperationException("追加課題：未実装");
	}

	/** {@inheritDoc} */
	@Override
	public final boolean unassign(String deviceId, String sensorId) {
		throw new UnsupportedOperationException("追加課題：未実装");
	}

	/** IDの必須値を確認する。 */
	private void checkId(String id) {
		if (id == null || id.isBlank()) {
			throw new IllegalArgumentException("IDが不正です");
		}
	}

	/** 設置場所一覧の取得処理。 */
	protected abstract List<SensorLocation> doFindLocations();

	/** デバイス一覧の取得処理。 */
	protected abstract List<SensorDevice> doFindAll();

	/** デバイス1件の取得処理。 */
	protected abstract SensorDevice doFindById(String deviceId);

	/** デバイス登録処理。 */
	protected abstract void doInsert(DeviceInput input);

	/** デバイス更新処理。 */
	protected abstract boolean doUpdate(String deviceId, DeviceInput input);

	/** デバイス削除処理。 */
	protected abstract boolean doDelete(String deviceId);

	/** センサーID一覧の取得処理。 */
	protected abstract List<String> doFindSensorIds(String deviceId);

	/** センサー割当処理。 */
	protected abstract void doAssign(String deviceId, String sensorId);

	/** センサー割当解除処理。 */
	protected abstract boolean doUnassign(String deviceId, String sensorId);
}
