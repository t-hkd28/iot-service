package jp.ac.funagi.iot.service;

import java.io.IOException;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jp.ac.funagi.iot.model.SensorData;
import jp.ac.funagi.iot.model.SensorDataFilter;
import jp.ac.funagi.iot.repository.SensorDataRepository;

/**
 * MQTTメッセージのJSON解析とRepositoryへの保存、および保存済みデータの取得を行うサービス。
 * <p>REST APIとMQTT受信処理の双方から利用され、保存方式の詳細はRepositoryに委譲する。</p>
 */
@ApplicationScoped
public class SensorDataService {

	/** 保存方式に依存しないRepository。 */
	private final SensorDataRepository repository;
	/** JSONの変換に使用するObjectMapper。 */
	private final ObjectMapper objectMapper;

	/**
	 * RepositoryとJSON変換用ObjectMapperを注入する。
	 *
	 * @param repository データ保存・取得を担当するRepository
	 * @param objectMapper JSONとJavaオブジェクトを変換するMapper
	 */
	@Inject
	public SensorDataService(SensorDataRepository repository, ObjectMapper objectMapper) {
		this.repository = repository;
		this.objectMapper = objectMapper;
	}

	/**
	 * JSONをSensorDataに変換し、Repositoryへ保存する。
	 *
	 * @param json センサーデータを表すJSON文字列
	 * @throws IOException JSONの解析に失敗した場合
	 */
	public void register(String json) throws IOException {
		// JSONをアプリケーション内で扱う型付きデータに変換する。
		SensorData data = objectMapper.readValue(json, SensorData.class);
		// 保存先の種類（JDBCなど）を意識せず、Repositoryの共通操作で保存する。
		repository.save(data);
	}

	/**
	 * 保存済みデータを指定件数以内で取得する。
	 *
	 * @param limit 取得する最大件数
	 * @return センサーデータの一覧
	 */
	public List<SensorData> findAll(int limit) {
		return repository.findAll(limit);
	}

	/** 指定された条件で測定データを検索する。 */
	public List<SensorData> search(int limit, SensorDataFilter filter) {
		throw new UnsupportedOperationException("追加課題：未実装");
	}

}
