# DeviceService：業務処理と入力検証

**試験方法：** @QuarkusTest＋Mockito。対象Serviceを@Inject、DeviceRepositoryを@InjectMock。

| ID | 観点・操作 | 期待結果 | 対応課題 |
|---|---|---|---|
| DSV-01 | findLocations／findAll | Repositoryへ委譲し結果を返す | E08 |
| DSV-02 | register：ID・名称・場所・説明が正しい | insertを1回呼ぶ | E08 |
| DSV-03 | register：input=null | IllegalArgumentException、insertなし | E08 |
| DSV-04 | register：IDがnull／空／空白／51文字 | 各値を拒否、insertなし | E08 |
| DSV-05 | register：名称がnull／空／空白／101文字 | 各値を拒否、insertなし | E08 |
| DSV-06 | register：場所がnull／0／負数 | 各値を拒否、insertなし | E08 |
| DSV-07 | register：説明がnull／300文字／301文字 | null・300は許可、301は拒否 | E08 |
| DSV-08 | findById：既存／未登録 | Repositoryの結果／nullを返す | E09 |
| DSV-09 | findById：IDが不正 | IllegalArgumentException、Repository呼び出しなし | E09 |
| DSV-10 | update：正常／対象なし | true／false、パスのIDを渡して更新 | E10 |
| DSV-11 | update：本文のdeviceIdが別値 | IllegalArgumentException、updateなし | E10 |
| DSV-12 | update：本文IDがnull／パスIDと同じ | 更新を許可する | E10 |
| DSV-13 | update：名称・場所・説明が不正 | 登録時と同じ検証で拒否 | E10 |
| DSV-14 | delete：正常／対象なし／不正ID | true／false／IllegalArgumentException | E11 |
| DSV-15 | findSensorIds：既存／未登録 | 一覧を返す／NoSuchElementException | E12 |
| DSV-16 | assign：正常 | デバイスの存在確認後にRepositoryへ割当を渡す | E12 |
| DSV-17 | assign：未登録デバイス | NoSuchElementException、割当なし | E12 |
| DSV-18 | assign：input=null／sensorIdがnull・空・空白・51文字 | IllegalArgumentException、割当なし | E12 |
| DSV-19 | assign：sensorIdが1文字／50文字 | 割当可能 | E12 |
| DSV-20 | unassign：成功／割当なし | true／false | E12 |
| DSV-21 | unassign：未登録デバイス／sensorId不正 | NoSuchElementException／IllegalArgumentException | E12 |
| DSV-22 | Repositoryから重複・DB例外を受ける | 握りつぶさず呼び出し元へ伝える | E08～E12 |

**結果の記録：** 実施日／対象ビルド／環境／テストID／実際の結果／OK・NG・保留。NG修正後は再実施結果を記録する。
