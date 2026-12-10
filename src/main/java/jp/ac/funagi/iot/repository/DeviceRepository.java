package jp.ac.funagi.iot.repository;

import java.util.List;

import jp.ac.funagi.iot.model.DeviceInput;
import jp.ac.funagi.iot.model.SensorDevice;
import jp.ac.funagi.iot.model.SensorLocation;

/** デバイス情報とセンサー割当を保存方式に依存せず操作する。 */
public interface DeviceRepository {

	/** @return 登録されている設置場所 */
	List<SensorLocation> findLocations();

	/** @return 登録されているデバイス */
	List<SensorDevice> findAll();

	/**
	 * @param deviceId デバイスID
	 * @return 該当するデバイス。存在しない場合はnull
	 */
	SensorDevice findById(String deviceId);

	/** @param input 登録するデバイス情報 */
	void insert(DeviceInput input);

	/**
	 * @param deviceId 更新するデバイスID
	 * @param input 新しいデバイス情報
	 * @return 更新できた場合はtrue
	 */
	boolean update(String deviceId, DeviceInput input);

	/**
	 * @param deviceId 削除するデバイスID
	 * @return 削除できた場合はtrue
	 */
	boolean delete(String deviceId);

	/**
	 * @param deviceId デバイスID
	 * @return 割当済みのセンサーID一覧
	 */
	List<String> findSensorIds(String deviceId);

	/**
	 * @param deviceId デバイスID
	 * @param sensorId 割り当てるセンサーID
	 */
	void assign(String deviceId, String sensorId);

	/**
	 * @param deviceId デバイスID
	 * @param sensorId 解除するセンサーID
	 * @return 解除できた場合はtrue
	 */
	boolean unassign(String deviceId, String sensorId);
}
