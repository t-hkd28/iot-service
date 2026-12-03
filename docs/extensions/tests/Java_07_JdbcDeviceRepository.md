# JdbcDeviceRepository：SQL処理

**試験方法：** JUnit＋MockitoでJDBC操作を模擬。SQLException/Oracle制約番号の確認はモック、SQLそのものは実DB結合試験で確認。

## 追加開発で確認する試験

| テストID | 操作・条件 | 期待結果 | 対応課題 |
|---|---|---|---|
| JDR-01 | 設置場所一覧取得：2件／0件 | ID・名称を正しく変換、空リスト | E08 |
| JDR-02 | 一覧取得：2件／0件 | 場所名・説明を含めて変換、ID順SQLを使用 | E08 |
| JDR-03 | ID指定による取得：存在する／存在しない | デバイス情報／nullを返す | E09 |
| JDR-04 | insert正常 | 4項目を設定、executeUpdate1回 | E08 |
| JDR-05 | insertでORA-00001／ORA-02291 | 状態に関するエラー／IllegalArgumentExceptionに変換 | E08 |
| JDR-06 | update正常：対象あり／対象なし | executeUpdate件数が1ならtrue、0ならfalse | E10 |
| JDR-07 | delete正常：対象あり／対象なし | executeUpdate件数が1ならtrue、0ならfalse | E11 |
| JDR-08 | deleteでORA-02292 | 状態に関するエラー（割当解除を促す） | E11 |
| JDR-09 | 割当済みセンサー一覧取得：2件／0件 | IDリスト／空リスト | E12 |
| JDR-10 | assign正常 | センサー識別子、deviceIdの順に設定してINSERT | E12 |
| JDR-11 | assignでORA-00001／ORA-02291 | 状態に関するエラー／入力値のエラー | E12 |
| JDR-12 | 割当解除：対象あり／対象なし | 削除件数1ならtrue、0ならfalse | E12 |
| JDR-13 | 各操作のSQLException（接続／SQL実行／読取） | 適切なRepositoryException、原因を保持 | E08～E12 |
| JDR-14 | 各操作のJDBC資源解放 | DB接続・SQL実行処理・ResultSetを閉じる | E08～E12 |

## 補足

重複や参照違反が起きた場合の例外変換は模擬DBで確認する。制約を本当に発生させた場合の動作はOracle結合試験で再確認する。

**結果の記録：** 実施日／対象ビルド／環境／テストID／実際の結果／OK・NG・保留。NG修正後は再実施結果を記録する。
