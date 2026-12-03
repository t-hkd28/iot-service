package jp.ac.funagi.iot.repository;

import java.util.List;

import jp.ac.funagi.iot.model.SensorData;

/**
 * 【訓練生実装】JDBC版・CSV版で共通する入力検証をまとめる抽象クラス。
 * 継承とTemplate Methodパターンを使い、保存先固有の処理はサブクラスに任せる。
 */
public abstract class AbstractSensorDataRepository implements SensorDataRepository {

    @Override
    public final void save(SensorData data) {
        // TODO 1: sensorId、sensorType、unit、measuredAtが空でないか検証する。
    	if(data == null) {
    		throw new IllegalArgumentException("dataが空です。");
    	}
    	if(data.sensorId() == null || data.sensorId().isBlank()) {
    		throw new IllegalArgumentException("sensorIdが空、または空白です。");
    	}
    	if(data.sensorType() == null) {
    		throw new IllegalArgumentException("sensorTypeが空です。");
    	}
    	if(data.unit() == null || data.unit().isBlank()) {
    		throw new IllegalArgumentException("unitが空、または空白です。");
    	}
    	if(data.measuredAt() == null) {
    		throw new IllegalArgumentException("measuredAtが空です。");
    	}
        doSave(data);
    }

    @Override
    public final List<SensorData> findAll(int limit) {
        // TODO 2: limitが1～1000の範囲か検証する。
    	if(limit < 1 && limit > 1000) {
    		throw new IllegalArgumentException("limitが1～1000の範囲ではありません。");
    	}
        return List.copyOf(doFindAll(limit));
    }

    protected abstract void doSave(SensorData data);

    protected abstract List<SensorData> doFindAll(int limit);
}
