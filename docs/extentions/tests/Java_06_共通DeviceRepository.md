# AbstractDeviceRepository：入力検証と委譲

**試験方法：** JUnit。検証用の最小限の具象クラスを使う。

| ID | 観点・操作 | 期待結果 | 対応課題 |
|---|---|---|---|
| ADR-01 | findLocations／findAllが可変リストを返す | 戻り値は変更不可、元リストの変更に影響されない | E08 |
| ADR-02 | findById：正常ID／null／空／空白（各条件） | 正常IDは委譲。不正IDはIllegalArgumentException、委譲なし | E09 |
| ADR-03 | insert：正常input／null | 正常時に委譲、nullはIllegalArgumentException | E08 |
| ADR-04 | update：正常ID＋input／不正ID／null input | 正常時委譲、不正時例外・委譲なし | E10 |
| ADR-05 | delete：正常ID／不正ID | 正常時委譲、不正時例外 | E11 |
| ADR-06 | findSensorIdsの正常ID | 戻り値は変更不可のコピー | E12 |
| ADR-07 | findSensorIdsの不正ID | IllegalArgumentException、委譲なし | E12 |
| ADR-08 | assign：正常なdeviceId/sensorId | 正しい値で委譲 | E12 |
| ADR-09 | assign：片方のIDがnull／空／空白（各条件） | IllegalArgumentException、委譲なし | E12 |
| ADR-10 | unassign：正常ID／不正ID（各条件） | true・falseを返す／不正は例外 | E12 |
| ADR-11 | 具象クラスの処理が例外を送出 | 抽象クラスは握りつぶさない | E08～E12 |

**結果の記録：** 実施日／対象ビルド／環境／テストID／実際の結果／OK・NG・保留。NG修正後は再実施結果を記録する。
