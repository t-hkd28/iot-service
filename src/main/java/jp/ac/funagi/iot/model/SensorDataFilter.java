package jp.ac.funagi.iot.model;

import java.time.LocalDateTime;

/**
 * センサーデータ検索条件。nullは条件未指定を表す。
 *
 * @param sensorType センサー種別
 * @param from 測定日時の開始（含む）
 * @param to 測定日時の終了（含まない）
 * @param locationId 設置場所ID
 */
public record SensorDataFilter(SensorType sensorType, LocalDateTime from,
		LocalDateTime to, Long locationId) {

	/** 日時範囲・設置場所の入力検証（追加課題で実装）。 */
	public SensorDataFilter {
		// TODO: 日時の前後関係・場所IDを検証する。
	}

	/** 検索条件がすべて未指定かどうかを調べる。 */
	public boolean isEmpty() {
		return true; // TODO: 検索条件がすべて省略されているか判定する。
	}
}
