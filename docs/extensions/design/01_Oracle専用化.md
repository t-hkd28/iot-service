# Oracle専用化：設計

[追加開発の全体像・課題一覧](../README.md) ／ [テスト仕様書](../tests/README.md)

この作業は追加開発の開始前に指導員が完了させます。訓練生はOracle専用化済みのプロジェクトから追加開発を始めます。

## 完成後の動作

MQTTで受信したセンサーデータをOracle DBに保存し、REST APIとWeb画面から取得できます。保存方式の選択機構は維持しますが、この追加開発で利用できる保存先はOracle DB（JDBC）のみです。

## 対象

- `CsvSensorDataRepository.java`を削除する。CSV専用の設定・テストも不要なものを整理する。
- `RepositoryProducer`と`StorageType`は残し、`app.storage.type`で保存方式を選択する仕組みを維持する。
- `JDBC`指定時には、`RepositoryProducer`が`JdbcSensorDataRepository`を提供する。
- `CSV`指定時には、未対応の保存方式として明確にエラーにする。JDBCへの暗黙的な切替は行わない。
- 初期設定は`JDBC`とし、CSVファイルのパス設定を不要とする。
- 保存方式の変更に伴うCDIテスト、テスト用設定、起動確認の内容を見直す。
- `SensorDataRepository`は追加機能に必要な変更を行ってよい。保存・取得の呼出しは、引き続きインターフェースを介して行う。

## 動作条件

`JDBC`設定でOracle接続、MQTT受信→保存、`GET /api/sensors`、Web一覧表示が動作すること。`CSV`を指定した場合は非対応であることが分かるエラーになること。
