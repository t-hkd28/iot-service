package jp.ac.funagi.iot.service;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jp.ac.funagi.iot.model.DeviceInput;
import jp.ac.funagi.iot.model.SensorAssignmentInput;
import jp.ac.funagi.iot.model.SensorDevice;
import jp.ac.funagi.iot.model.SensorLocation;
import jp.ac.funagi.iot.repository.DeviceRepository;

/** デバイス操作の入力値を確認し、Repositoryに処理を依頼する。 */
@ApplicationScoped
public class DeviceService {

	/** 保存方式に依存しないRepository。 */
	private final DeviceRepository repository;

	/** デバイスRepositoryを注入する。 */
	@Inject
	public DeviceService(DeviceRepository repository) {
		this.repository = repository;
	}

	/** 保存されている設置場所を取得する。 */
	public List<SensorLocation> findLocations() {
		throw new UnsupportedOperationException("追加課題：未実装");
	}

	/** 保存されている情報を一覧取得する。 */
	public List<SensorDevice> findAll() {
		throw new UnsupportedOperationException("追加課題：未実装");
	}

	/** IDで登録済みのデバイスを取得する。 */
	public SensorDevice findById(String deviceId) {
		throw new UnsupportedOperationException("追加課題：未実装");
	}

	/** デバイスの入力値を確認して登録する。 */
	public void register(DeviceInput input) {
		throw new UnsupportedOperationException("追加課題：未実装");
	}

	/** デバイス情報を確認して更新する。 */
	public boolean update(String deviceId, DeviceInput input) {
		throw new UnsupportedOperationException("追加課題：未実装");
	}

	/** 指定されたデバイスを削除する。 */
	public boolean delete(String deviceId) {
		throw new UnsupportedOperationException("追加課題：未実装");
	}

	/** デバイスに割り当てたセンサーIDを取得する。 */
	public List<String> findSensorIds(String deviceId) {
		throw new UnsupportedOperationException("追加課題：未実装");
	}

	/** センサーをデバイスに割り当てる。 */
	public void assign(String deviceId, SensorAssignmentInput input) {
		throw new UnsupportedOperationException("追加課題：未実装");
	}

	/** センサーの割当を解除する。 */
	public boolean unassign(String deviceId, String sensorId) {
		throw new UnsupportedOperationException("追加課題：未実装");
	}

	/** 指定デバイスの存在を確認する。 */
	private void requireDevice(String deviceId) {
		if (findById(deviceId) == null) {
			throw new java.util.NoSuchElementException("デバイスが見つかりません");
		}
	}

	/** デバイスIDの形式を検証する。 */
	private void checkDeviceId(String deviceId) {
		if (deviceId == null || deviceId.isBlank() || deviceId.length() > 50) {
			throw new IllegalArgumentException("デバイスIDは1～50文字で指定してください");
		}
	}

	/** デバイスの入力内容を検証する。 */
	private void validateInput(DeviceInput input, boolean registration) {
		if (input == null) {
			throw new IllegalArgumentException("デバイス情報がありません");
		}
		if (registration) {
			checkDeviceId(input.deviceId());
		}
		if (input.deviceName() == null || input.deviceName().isBlank()
				|| input.deviceName().length() > 100) {
			throw new IllegalArgumentException("デバイス名は1～100文字で指定してください");
		}
		if (input.locationId() == null || input.locationId() <= 0) {
			throw new IllegalArgumentException("設置場所を指定してください");
		}
		if (input.description() != null && input.description().length() > 300) {
			throw new IllegalArgumentException("説明は300文字以内で指定してください");
		}
	}
}
