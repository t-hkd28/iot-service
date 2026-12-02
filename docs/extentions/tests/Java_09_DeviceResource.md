# DeviceResource：REST処理の直接呼び出し

**試験方法：** @QuarkusTest＋Mockito。対象Resourceを@Inject、Serviceを@InjectMock。HTTP経由ではなくメソッドを直接呼ぶ。

| ID | 観点・操作 | 期待結果 | 対応課題 |
|---|---|---|---|
| DRS-01 | getLocations／getDevices | Serviceの結果と同じリストを返す | E08 |
| DRS-02 | registerDevice正常 | 201のResponse | E08 |
| DRS-03 | registerDeviceでIllegalArgumentException／IllegalStateException | WebApplicationException、Responseは400／409 | E08 |
| DRS-04 | getDevice：存在／未登録 | SensorDevice／404例外 | E09 |
| DRS-05 | getDevice：不正ID | 400相当の例外 | E09 |
| DRS-06 | updateDevice：成功／対象なし | 204／404 | E10 |
| DRS-07 | updateDevice：不正入力 | 400のResponseを持つ例外 | E10 |
| DRS-08 | deleteDevice：成功／対象なし／割当あり | 204／404／409 | E11 |
| DRS-09 | getSensorIds：既存／未登録 | 一覧／404例外 | E12 |
| DRS-10 | assignSensor：正常／不正入力／重複 | 201／400／409 | E12 |
| DRS-11 | unassignSensor：成功／対象なし | 204／404 | E12 |
| DRS-12 | どの操作でも予期しないRepositoryException | 例外は共通Mapper用に再送出（Resourceで500へ変えない） | E08～E12 |

## 補足

Responseのステータスの直接確認は、ここではResourceが生成したResponseに限る。実際のHTTPヘッダー・JSON・ルーティングは「結合試験」で確認する。

**結果の記録：** 実施日／対象ビルド／環境／テストID／実際の結果／OK・NG・保留。NG修正後は再実施結果を記録する。
