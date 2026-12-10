package jp.ac.funagi.iot.model;

/**
 * デバイスと設置場所を表す情報。
 *
 * @param deviceId デバイスID
 * @param deviceName デバイス名
 * @param locationId 設置場所ID
 * @param locationName 設置場所名
 * @param description 説明
 */
public record SensorDevice(String deviceId, String deviceName,
		long locationId, String locationName, String description) {
}
