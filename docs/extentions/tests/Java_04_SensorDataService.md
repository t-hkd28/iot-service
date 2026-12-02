# SensorDataService：JSON登録と検索委譲

**試験方法：** @QuarkusTest＋Mockito。対象Serviceを@Injectし、Repositoryを@InjectMock。HTTPとDBは使わない。

| ID | 観点・操作 | 期待結果 | 対応課題 |
|---|---|---|---|
| SDS-01 | 正常JSONのregister | SensorDataが正しく復元され、repository.saveを1回呼ぶ | 現行版の回帰 |
| SDS-02 | 不正なJSON | IOException系の解析例外、saveなし | 現行版の回帰 |
| SDS-03 | registerでrepository.saveが例外 | 例外を伝える | 回帰 |
| SDS-04 | findAll(7) | repository.findAll(7)を呼び戻り値を返す | 現行版の回帰 |
| SDS-05 | search(limit, filter) | repository.searchに同じlimit/filterを渡し戻り値を返す | E02～E13 |
| SDS-06 | repositoryの検索・取得で例外 | 例外を伝える | E02～E13 |

**結果の記録：** 実施日／対象ビルド／環境／テストID／実際の結果／OK・NG・保留。NG修正後は再実施結果を記録する。
