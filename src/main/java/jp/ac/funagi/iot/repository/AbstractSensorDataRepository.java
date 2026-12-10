package jp.ac.funagi.iot.repository;

import java.util.List;

import jp.ac.funagi.iot.model.SensorData;
import jp.ac.funagi.iot.model.SensorDataFilter;

/**
 * Repository実装に共通する入力検証と取得結果の保護を提供する抽象クラス。
 * <p>
 * 公開メソッドで共通チェックを行い、実際の入出力はサブクラスのフックメソッドに委譲する。
 * </p>
 */
public abstract class AbstractSensorDataRepository implements SensorDataRepository {

	/**
	 * データの必須項目を検証してから、具象クラスの保存処理を呼び出す。
	 *
	 * @param data 保存するセンサーデータ
	 * @throws IllegalArgumentException データまたは必須項目が不正な場合
	 * @throws RepositoryException 保存先への書き込みに失敗した場合
	 */
	@Override
	public final void save(SensorData data) {
		if (data == null) {
			throw new IllegalArgumentException("センサーデータがnullです");
		}
		if (data.sensorId() == null || data.sensorId().isBlank()) {
			throw new IllegalArgumentException("sensorIdは必須です");
		}
		if (data.sensorType() == null) {
			throw new IllegalArgumentException("sensorTypeは必須です");
		}
		if (data.unit() == null || data.unit().isBlank()) {
			throw new IllegalArgumentException("unitは必須です");
		}
		if (data.measuredAt() == null) {
			throw new IllegalArgumentException("measuredAtは必須です");
		}
		// 入力検証を通過したデータだけを、保存先固有の処理へ渡す。
		doSave(data);
	}

	/**
	 * 件数上限を検証し、取得結果を変更できないリストとして返す。
	 *
	 * @param limit 取得する最大件数（1～1000）
	 * @return センサーデータの一覧
	 * @throws IllegalArgumentException 件数上限が範囲外の場合
	 * @throws RepositoryException 保存先からの読み込みに失敗した場合
	 */
	@Override
	public final List<SensorData> findAll(int limit) {
		if (limit < 1 || limit > 1000) {
			throw new IllegalArgumentException("limitは1から1000の範囲で指定してください");
		}
		// 呼び出し側からRepository内部の取得結果を変更されないようコピーする。
		return List.copyOf(doFindAll(limit));
	}

	/** 検索条件を確認し、取得結果を変更不可リストにする。 */
	@Override
	public final List<SensorData> search(int limit, SensorDataFilter filter) {
		throw new UnsupportedOperationException("追加課題：未実装");
	}

	/**
	 * 保存先固有の方法でデータを1件保存する。
	 *
	 * @param data 検証済みのセンサーデータ
	 * @throws RepositoryException 保存に失敗した場合
	 */
	protected abstract void doSave(SensorData data);

	/**
	 * 保存先固有の方法でデータを最大limit件取得する。
	 *
	 * @param limit 取得する最大件数
	 * @return 取得したデータ
	 * @throws RepositoryException 取得に失敗した場合
	 */
	protected abstract List<SensorData> doFindAll(int limit);

	/** 保存先固有の条件付き検索処理。 */
	protected abstract List<SensorData> doSearch(int limit, SensorDataFilter filter);

}
