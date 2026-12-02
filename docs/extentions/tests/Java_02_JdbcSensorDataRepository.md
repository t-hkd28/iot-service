# JdbcSensorDataRepository：JDBCと検索

**試験方法：** JUnit＋MockitoでDataSource／Connection／PreparedStatement／ResultSetを模擬。SQLの実DBでの意味検証は「結合試験」に分離。

| ID | 観点・操作 | 期待結果 | 対応課題 |
|---|---|---|---|
| JSR-01 | 正常データ1件を保存 | INSERT文、5個のパラメータ値・型・順序、executeUpdate1回 | 現行版の回帰 |
| JSR-02 | 正常保存／取得／検索が終わる | Connection・Statement・ResultSetを適切にclose | 現行版の回帰 |
| JSR-03 | save時の接続取得失敗／prepareStatement失敗／executeUpdate失敗（各条件） | 元原因を保持したRepositoryException | 現行版の回帰 |
| JSR-04 | findAllで2行の結果を返す | 値・SensorType・日時を正しく変換、指定limitを設定 | 現行版の回帰 |
| JSR-05 | findAllで0行 | 空リスト | 現行版の回帰 |
| JSR-06 | findAllの接続／SQL準備／実行／読み取りエラー（各条件） | RepositoryException、元のSQLException保持 | 現行版の回帰 |
| JSR-07 | 検索：sensorTypeだけ指定 | 該当比較パラメータと省略フラグを設定 | E02 |
| JSR-08 | 検索：fromのみ／toのみ／両方（各条件） | 開始以上・終了未満の比較値と省略フラグを指定 | E03 |
| JSR-09 | 検索：locationIdのみ | EXISTSを使う場所条件にIDを設定 | E13 |
| JSR-10 | 検索：種別・日時・場所を同時指定 | 9個のパラメータを順序どおり設定 | E13 |
| JSR-11 | 検索：未指定の日時・場所を含む | 型に対応するnullと省略フラグを設定 | E02～E13 |
| JSR-12 | 検索結果が2行／0行 | SensorDataへ変換／空リスト | E02～E13 |
| JSR-13 | 検索接続／SQL準備／SQL実行／結果変換のSQLException | RepositoryException、元原因を保持 | E02～E13 |
| JSR-14 | 検索SQLの目視確認 | 測定日時DESC・ID DESCで並べてからROWNUM適用、場所省略時の未割当を除外しない構造 | E02～E13 |

## 補足

JSR-14はSQL構造のレビューであり、実際の並び順・境界・結合動作はOracle結合試験で判定する。

**結果の記録：** 実施日／対象ビルド／環境／テストID／実際の結果／OK・NG・保留。NG修正後は再実施結果を記録する。
