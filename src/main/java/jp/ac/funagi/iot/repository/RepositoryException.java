package jp.ac.funagi.iot.repository;

/** Repositoryで発生した入出力やデータ変換の失敗を表す例外。 */
public class RepositoryException extends RuntimeException {

	/**
	 * Repositoryの例外を生成する。
	 *
	 * @param message エラーの概要
	 * @param cause 原因となった例外
	 */
	public RepositoryException(String message, Throwable cause) {
		super(message, cause);
	}
}
