# RepositoryProducer・例外処理

**試験方法：** RepositoryProducerは@QuarkusTest。設定ごとにQuarkusTestProfileを使い、JDBCではSQLを実行しない。ExceptionMapperは必要に応じJUnitの直接呼出し。

| ID | 観点・操作 | 期待結果 | 対応課題 |
|---|---|---|---|
| PRD-01 | JDBC選択：SensorDataRepository注入 | CDIプロキシの委譲先がJdbcSensorDataRepository | E01 現行版の回帰 |
| PRD-02 | JDBC選択：DeviceRepository注入 | CDIプロキシの委譲先がJdbcDeviceRepository | E08 |
| PRD-03 | CSV選択：SensorDataRepositoryを実体解決 | CSV非対応の例外が発生し、JDBCへ暗黙切替しない | E01 |
| PRD-04 | CSV選択：DeviceRepositoryを実体解決 | CSV非対応の例外が発生する | E01 E08 |
| PRD-05 | DataSourceインスタンスが取得できない条件 | 取得失敗が見える（JDBCへ暗黙的にフォールバックしない） | E01 |
| ERR-01 | RepositoryExceptionMapperにRepositoryException | 500とエラー用JSONデータ | 回帰 |
| ERR-02 | FallbackExceptionMapperにWebApplicationException | 元のResponseを維持 | 回帰 |
| ERR-03 | FallbackExceptionMapperに予期しない例外 | 500と共通メッセージ | 回帰 |

## 補足

Producerはクライアントプロキシ自体をJdbcクラスとしてassertInstanceOfしないこと。注入後の実体を確認する。CSV設定での例外発生タイミングはCDIの遅延生成に依存するため、Bean解決時の例外連鎖を確認する。なお例外MapperはGlobalExceptionMappers内の静的ネストクラスであり、1テストクラス内で2Mapperをまとめて扱ってもよい。

**結果の記録：** 実施日／対象ビルド／環境／テストID／実際の結果／OK・NG・保留。NG修正後は再実施結果を記録する。
