# 追加課題のテスト仕様書

[追加課題一覧](../README.md) ／ [Oracle専用化](../design/01_Oracle専用化.md)・[センサーデータ検索](../design/02_センサーデータ検索.md)・[グラフ表示](../design/03_グラフ表示.md)・[デバイス管理](../design/04_デバイス管理.md)

## テストの進め方

1. 担当Issueの機能記号（指導員準備～F12）を確認し、下表から該当するテスト仕様書を開く。
2. 担当する機能のテストケースと、影響する現行版の回帰テストを実施する。
3. テストID・実際の結果・判定（OK／NG／保留）をIssueまたはPRに記録する。NGの場合は修正後に再実施する。

**現行版の回帰試験**は、各仕様書に記載したテストIDの対応表から、[現行版のテスト仕様書](../../tests/README.md)を参照してください。追加課題側には同じ操作・期待結果を重複して記載していません。CSV保存に関するケースは、Oracle専用化後には適用しません。

JavaはJUnit 5とMockitoで確認します。CDI管理対象は`@QuarkusTest`を使用し、RESTリソースはメソッドを直接呼び出して確認します。実際のHTTP応答・OracleのSQL・MQTT受信は結合試験で確認します。Web画面はブラウザで確認します。

作業Issueとテスト資料の対応は[作業Issue・テスト資料対応表](Issue対応表.md)で確認できます。Javaテストを実行する際は[JUnit実行対象一覧](JUnit実行対象一覧.md)も確認してください。テストの不具合が疑われる場合は[テスト修正PRの運用](テスト修正PRの運用.md)に従ってください。

## テスト仕様書一覧

| 対象 | テスト仕様書 | 対応課題 |
|---|---|---|
| センサーデータ保存・取得の共通処理 | [共通Repository](Java_01_共通SensorRepository.md) | F01・F02・F12、回帰 |
| Oracleでのセンサーデータ保存・検索 | [JDBC Repository](Java_02_JdbcSensorDataRepository.md) | F01・F02・F12、回帰 |
| センサーデータ検索条件 | [検索条件](Java_03_SensorDataFilter.md) | F01・F02・F12 |
| センサーデータの登録・取得 | [センサーデータService](Java_04_SensorDataService.md) | F01・F02・F12、回帰 |
| センサーデータの取得API | [センサーデータResource](Java_05_SensorResource.md) | F01・F02・F12、回帰 |
| デバイス保存・取得の共通処理 | [共通Device Repository](Java_06_共通DeviceRepository.md) | F07～F11 |
| Oracleでのデバイス管理 | [JDBC Device Repository](Java_07_JdbcDeviceRepository.md) | F07～F11 |
| デバイス管理の処理 | [デバイスService](Java_08_DeviceService.md) | F07～F11 |
| デバイス管理API | [デバイスResource](Java_09_DeviceResource.md) | F07～F11 |
| 保存方式の選択・共通エラー処理 | [保存方式・エラー処理](Java_10_RepositoryProducer_例外.md) | 指導員準備・F07、回帰 |
| 一覧・グラフ・デバイス管理画面 | [Web画面](Web_01_画面とAPI.md) | F01～F12、回帰 |
| Oracle・HTTP・MQTTの実動作 | [結合試験](結合試験_Oracle_HTTP_MQTT.md) | 指導員準備～F12、回帰 |

## テスト結果の記録

実施日、対象の版、テストID、実際の結果、判定（OK／NG／保留）を記録してください。実施できない場合は理由を記録し、未実施をOKとしないでください。
