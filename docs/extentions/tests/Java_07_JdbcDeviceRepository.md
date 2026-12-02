# JdbcDeviceRepository：SQL処理

**試験方法：** JUnit＋MockitoでJDBC操作を模擬。SQLException/Oracle制約番号の確認はモック、SQLそのものは実DB結合試験で確認。

| ID | 観点・操作 | 期待結果 | 対応課題 |
|---|---|---|---|
| JDR-01 | findLocations：2件／0件 | ID・名称を正しく変換、空リスト | E08 |
| JDR-02 | findAll：2件／0件 | 場所名・説明を含めて変換、ID順SQLを使用 | E08 |
| JDR-03 | findById：存在する／存在しない | SensorDevice／nullを返す | E09 |
| JDR-04 | insert正常 | 4パラメータを設定、executeUpdate1回 | E08 |
| JDR-05 | insertでORA-00001／ORA-02291 | IllegalStateException／IllegalArgumentExceptionに変換 | E08 |
| JDR-06 | update正常：対象あり／対象なし | executeUpdate件数が1ならtrue、0ならfalse | E10 |
| JDR-07 | delete正常：対象あり／対象なし | executeUpdate件数が1ならtrue、0ならfalse | E11 |
| JDR-08 | deleteでORA-02292 | IllegalStateException（割当解除を促す） | E11 |
| JDR-09 | findSensorIds：2件／0件 | IDリスト／空リスト | E12 |
| JDR-10 | assign正常 | sensorId、deviceIdの順に設定してINSERT | E12 |
| JDR-11 | assignでORA-00001／ORA-02291 | IllegalStateException／IllegalArgumentException | E12 |
| JDR-12 | unassign：対象あり／対象なし | 削除件数1ならtrue、0ならfalse | E12 |
| JDR-13 | 各操作のSQLException（接続／SQL実行／読取） | 適切なRepositoryException、原因を保持 | E08～E12 |
| JDR-14 | 各操作のJDBC資源解放 | Connection・Statement・ResultSetを閉じる | E08～E12 |

## 補足

ORA-00001等の例外マッピングはJDBCモックで判定。制約を本当に発生させた場合の動作はOracle結合試験で再確認する。

**結果の記録：** 実施日／対象ビルド／環境／テストID／実際の結果／OK・NG・保留。NG修正後は再実施結果を記録する。
