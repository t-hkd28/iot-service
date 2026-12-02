# AbstractSensorDataRepository：共通検証

**試験方法：** JUnit。検証用の最小限の具象クラスを使い、外部DBは起動しない。

| ID | 観点・操作 | 期待結果 | 対応課題 |
|---|---|---|---|
| SR-01 | 正常なSensorDataをsave | doSaveを1回呼び、同じデータを渡す | 現行版の回帰 |
| SR-02 | save(null) | IllegalArgumentException、doSaveなし | 現行版の回帰 |
| SR-03 | sensorIdがnull／空／空白（各値を独立して実施） | 各条件でIllegalArgumentException、doSaveなし | 現行版の回帰 |
| SR-04 | sensorTypeがnull | IllegalArgumentException、doSaveなし | 現行版の回帰 |
| SR-05 | unitがnull／空／空白 | 各条件でIllegalArgumentException、doSaveなし | 現行版の回帰 |
| SR-06 | measuredAtがnull | IllegalArgumentException、doSaveなし | 現行版の回帰 |
| SR-07 | findAllのlimitが1／1000 | doFindAllに値を渡す | 現行版の回帰 |
| SR-08 | findAllのlimitが0／1001 | IllegalArgumentException、doFindAllなし | 現行版の回帰 |
| SR-09 | findAllの可変リストが返る | 戻り値は変更不可、元のリスト変更の影響も受けない | 現行版の回帰 |
| SR-10 | searchのlimitが1／1000、filterあり | doSearchに正しく引き渡す | E02～E13 |
| SR-11 | searchのlimitが0／1001 | IllegalArgumentException、doSearchなし | E02～E13 |
| SR-12 | searchのfilterがnull | IllegalArgumentException、doSearchなし | E02～E13 |
| SR-13 | searchのfilterが空（全条件null） | findAll側に委譲、doSearchなし | E02～E13 |
| SR-14 | searchのfilterが有効で、可変リストを返す | 戻り値が変更不可のコピーになる | E02～E13 |
| SR-15 | doSave／doFindAll／doSearchがRepositoryExceptionを送出 | 例外が握りつぶされず呼び出し元へ伝わる | E01 E02～E13 |

**結果の記録：** 実施日／対象ビルド／環境／テストID／実際の結果／OK・NG・保留。NG修正後は再実施結果を記録する。
