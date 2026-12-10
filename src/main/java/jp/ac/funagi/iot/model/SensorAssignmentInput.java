package jp.ac.funagi.iot.model;

/**
 * デバイスへ割り当てるセンサーの入力情報。
 *
 * @param sensorId センサーID
 */
public record SensorAssignmentInput(String sensorId) {
}
