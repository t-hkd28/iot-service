package jp.ac.funagi.iot.model;

/**
 * 設置場所マスタの1件分の情報。
 *
 * @param locationId 設置場所ID
 * @param locationName 設置場所名
 */
public record SensorLocation(long locationId, String locationName) {
}
