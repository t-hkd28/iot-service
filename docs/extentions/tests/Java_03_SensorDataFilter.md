# SensorDataFilter：検索条件モデル

**試験方法：** JUnit（通常）。日時・場所の入力値をコンストラクタへ渡す。

| ID | 観点・操作 | 期待結果 | 対応課題 |
|---|---|---|---|
| FIL-01 | すべてnull | 生成でき、isEmpty=true | E02 |
| FIL-02 | 種別だけ／fromだけ／toだけ／場所だけ設定（各条件） | isEmpty=false | E02～E13 |
| FIL-03 | fromがtoより前 | 生成成功 | E03 |
| FIL-04 | fromとtoが同じ／fromがtoより後（各条件） | IllegalArgumentException | E03 |
| FIL-05 | fromだけ／toだけ指定 | 生成成功 | E03 |
| FIL-06 | locationIdが0／負数 | IllegalArgumentException | E13 |
| FIL-07 | locationIdが1／正の値 | 生成成功 | E13 |

**結果の記録：** 実施日／対象ビルド／環境／テストID／実際の結果／OK・NG・保留。NG修正後は再実施結果を記録する。
