# 追加課題・テスト仕様書（工程④ 改訂案）

[追加課題一覧](../README.md) ／ [設計：Oracle専用化](../design/01_Oracle専用化.md)・[検索](../design/02_センサーデータ検索.md)・[グラフ](../design/03_グラフ表示.md)・[デバイス](../design/04_デバイス管理.md)

## 試験方針

- **実装確定を前提にしたテスト設計案**です。工程⑤のJUnit実装はまだ行いません。
- Javaの単体試験は**テスト対象クラスにつき原則1テストクラス**とし、同じ対象の既存・追加ケースをまとめます。
- CDI管理のService・Resource・Producerは`@QuarkusTest`、RepositoryとModelは通常のJUnit。依存先をMockitoで代替します。
- Resourceの単体試験はCDI上で**メソッドを直接呼ぶ**方式とし、実HTTP応答は結合試験で確認します。
- MQTT受信、Oracle SQL/DDL、ブラウザのJavaScriptは従来の方針どおり**結合・手動試験**を中心にします。
- 1テストケース＝1テストメソッドを原則とします。ただし同じ意味の境界値違いはJUnitパラメータ化も可とします（訓練生の理解を優先）。
- **「行を通る」だけでは不十分**です。正常値、境界値、条件の真偽、例外経路、リソース解放、旧機能の回帰を確認します。
- SQLのWHERE/ORDER BY/ROWNUM、Oracle制約、HTTP経路は**モックでは完全に検証できない**ため、結合試験を必須とします。

## 対象クラスと仕様書

| 対象・分類 | 仕様書 | 主な対応課題 |
|---|---|---|
| AbstractSensorDataRepository | [共通SensorRepository](Java_01_共通SensorRepository.md) | 現行版、E02・E03・E13 |
| JdbcSensorDataRepository | [JDBC SensorRepository](Java_02_JdbcSensorDataRepository.md) | 現行版、E02・E03・E13 |
| SensorDataFilter | [検索条件Model](Java_03_SensorDataFilter.md) | E02・E03・E13 |
| SensorDataService | [センサーデータService](Java_04_SensorDataService.md) | 現行版、E02・E03・E13 |
| SensorResource | [センサーデータResource](Java_05_SensorResource.md) | 現行版、E02・E03・E13 |
| AbstractDeviceRepository | [デバイスRepository共通](Java_06_共通DeviceRepository.md) | E08～E12 |
| JdbcDeviceRepository | [JDBC DeviceRepository](Java_07_JdbcDeviceRepository.md) | E08～E12 |
| DeviceService | [デバイスService](Java_08_DeviceService.md) | E08～E12 |
| DeviceResource | [デバイスResource](Java_09_DeviceResource.md) | E08～E12 |
| RepositoryProducer・例外Mapper | [保存方式・例外](Java_10_RepositoryProducer_例外.md) | E01、E08、回帰 |
| Web画面・API通信・グラフ | [ブラウザ試験](Web_01_画面とAPI.md) | E02～E13 |
| Oracle・HTTP・MQTT・DDL | [結合試験](結合試験_Oracle_HTTP_MQTT.md) | E01～E13、回帰 |

`DeviceRepository`と`SensorDataRepository`は契約を定義するインターフェースのため、実体のテストは抽象クラス／JDBC実装へまとめます。`SensorDevice`等の単純なrecordは原則として専用テストを設けず、使用側で値の引継ぎを確認します。`SensorDataFilter`は検証処理があるため専用テストを設けます。

## 既存テストの引継ぎ

- 現行版の [テスト仕様書一覧](../../docs/tests/README.md) を回帰試験の基準とします。削除対象を除き、必要な既存ケースを回帰試験として引き継ぎます。
- 現行版の保存・取得テストは旧来の「保存」と「取得」の文書を**1つの`JdbcSensorDataRepositoryTest`**に集約します。
- CSVによる保存・取得・実行を確認するケースは、**E01のCSV削除により適用しません**。JDBC運用に置き換えられるケースは結合試験IT-02等に継承します。
- 現行版の`getSensors()`は現在5引数ですが、同一メソッドを直接検証します。既存の境界値チェックはSRS-01～03に引き継ぎます。
- 「デバイス別測定データ取得」は、工程③で画面/API/Service/Repositoryから削除したため廃止し、**IT-20で旧APIが存在しないこと**を確認します。
- 各仕様書の「対応課題」欄には E01～E13 のうち該当する課題を記載します。テストIDは対象クラスごとに連番とし、テストメソッド名の識別にも利用できます。

## 実施と判定

1. Javaの各単体試験を実行し、全ケースの成否と未実施理由を記録します。
2. JUnitの実行結果とJaCoCo等の**行・分岐カバレッジ**を確認し、未通過部分は「意図的な除外」「ケース不足」「実行困難」に分類します。
3. 実Oracle／Broker／HTTP／ブラウザによる結合試験を実施します。カバレッジの数値だけを合格条件にはしません。
4. NG発生時は原因を修正し、該当ケースと影響する回帰ケースを再実施します。

**備考：** 仕様書は試験の期待値です。現在のコードに欠陥が見つかった場合は「テストを実装に合わせて緩める」のではなく、実装レビュー工程に戻して相談します。未検証機能をOKと記録しないでください。
