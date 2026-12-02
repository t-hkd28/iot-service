# SensorResource：入力条件と検索振り分け

**試験方法：** @QuarkusTest＋Mockito。対象Resourceを@Inject、Serviceを@InjectMock。HTTPリクエストは行わずメソッドを直接呼ぶ。

| ID | 観点・操作 | 期待結果 | 対応課題 |
|---|---|---|---|
| SRS-01 | limit=1、他の条件すべてnull | service.findAll(1)を呼び結果返却 | 現行版の回帰 |
| SRS-02 | limit=1000、他の条件null | service.findAll(1000)を呼ぶ | 現行版の回帰 |
| SRS-03 | limit=0／1001、他の条件null（各値） | ClientErrorException、サービス呼び出しなし | 現行版の回帰 |
| SRS-04 | sensorType=TEMPERATURE／HUMIDITY／ILLUMINANCE（各値） | SensorTypeに変換、searchへ渡す | E02 |
| SRS-05 | sensorTypeがnull／空文字／空白のみ | 種別指定なしとしてfindAllへ委譲 | E02 |
| SRS-06 | 未知のsensorType／小文字 | ClientErrorException、サービス呼び出しなし | E02 |
| SRS-07 | fromのみ：正規の秒精度文字列 | filter.fromに日時、to=nullでsearch | E03 |
| SRS-08 | toのみ：正規の秒精度文字列 | filter.toに日時、from=nullでsearch | E03 |
| SRS-09 | from・to指定、開始より終了が後 | filterへ正確な値を渡す | E03 |
| SRS-10 | from＝to／from＞to（各条件） | ClientErrorException、searchなし | E03 |
| SRS-11 | 日時が形式違反／カレンダーに存在しない（各条件） | ClientErrorException、searchなし | E03 |
| SRS-12 | from/toがnull／空文字／空白のみ | 日時条件なしとして判定 | E03 |
| SRS-13 | 種別と日時範囲を同時指定 | 同じFilterに全条件が設定される | E03 |
| SRS-14 | locationIdが正数 | Filterに場所条件を設定しsearch | E13 |
| SRS-15 | locationIdが0／負数 | ClientErrorException、searchなし | E13 |
| SRS-16 | 場所と種別／日時／全条件の組合せ | Filterの各値が欠落せずsearchへ渡る | E13 |
| SRS-17 | サービスから空リスト | 空リストを返す | 回帰 |
| SRS-18 | サービスからRepositoryException | 例外を隠さず伝える | 回帰 |

## 補足

現行のT06はgetSensors(limit)だが、拡張版ではgetSensors(limit, sensorType, from, to, locationId)を呼ぶ。JUnitではHTTPステータスを検証しない（例外の種類・委譲の有無を検証）。

**結果の記録：** 実施日／対象ビルド／環境／テストID／実際の結果／OK・NG・保留。NG修正後は再実施結果を記録する。
