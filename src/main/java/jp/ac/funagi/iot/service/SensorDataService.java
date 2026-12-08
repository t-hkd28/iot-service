package jp.ac.funagi.iot.service;

import java.io.IOException;
import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import com.fasterxml.jackson.databind.ObjectMapper;

import jp.ac.funagi.iot.model.SensorData;
import jp.ac.funagi.iot.repository.SensorDataRepository;

/** 【訓練生実装】MQTT JSONの変換とRepository呼び出しを担当する。 */
@ApplicationScoped
public class SensorDataService {

    private final SensorDataRepository repository;
    private final ObjectMapper objectMapper;

    @Inject
    public SensorDataService(SensorDataRepository repository, ObjectMapper objectMapper) {
        this.repository = repository;
        this.objectMapper = objectMapper;
    }

    /**
     * JSONをSensorDataに変換し、Repositoryへ保存する
     * @param json
     * @throws IOException
     */
    public void register(String json) throws IOException {
    	/*JSONの解析と保存*/
    	repository.save(objectMapper.readValue(json, SensorData.class));
    }

    /**
     * Repositoryからデータを取得して呼び出し元へ返す
     * @param limit
     * @return センサーデータの一覧
     */
    public List<SensorData> findAll(int limit) {
    	/*センサーデータ一覧の取得*/
    	// 委譲メソッドとして、他のメソッドにある処理を使う
    	return repository.findAll(limit);
    }
}
