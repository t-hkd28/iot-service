package jp.ac.funagi.iot.model;

/**
 * 登録・更新に使用するデバイスの入力情報。
 *
 * @param deviceId デバイスID
 * @param deviceName デバイス名
 * @param locationId 設置場所ID
 * @param description 説明
 */
public record DeviceInput(String deviceId, String deviceName,
		Long locationId, String description) {
}
