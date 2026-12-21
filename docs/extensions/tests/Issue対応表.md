# 作業Issueとテスト資料の対応

[テスト仕様書一覧](README.md) ／ [作業Issue一覧](../issues/README.md)

テストケースIDと試験内容は、各テスト仕様書に記載しています。担当Issueの範囲に該当するケースを実施してください。共通の回帰試験は関連する変更を行ったときに実施します。

| 作業Issue | 対象機能 | 主な参照テスト仕様書 |
|---|---|---|
| I01 | F01 | Java_01_共通SensorRepository.md、Java_02_JdbcSensorDataRepository.md、Java_03_SensorDataFilter.md、Java_04_SensorDataService.md、Java_05_SensorResource.md |
| I02 | F01 | Web_01_画面とAPI.md |
| I03 | F02 | Java_02_JdbcSensorDataRepository.md、Java_03_SensorDataFilter.md、Java_04_SensorDataService.md、Java_05_SensorResource.md |
| I04 | F02 | Web_01_画面とAPI.md |
| I05 | F03 | Web_01_画面とAPI.md |
| I06 | F04 | Web_01_画面とAPI.md |
| I07 | F05 | Web_01_画面とAPI.md |
| I08 | F06 | Web_01_画面とAPI.md |
| I09 | F07 | 結合試験_Oracle_HTTP_MQTT.md |
| I10 | F07 | Java_06_共通DeviceRepository.md、Java_07_JdbcDeviceRepository.md、Java_08_DeviceService.md、Java_09_DeviceResource.md、Java_10_RepositoryProducer_例外.md |
| I11 | F07 | Web_01_画面とAPI.md |
| I12 | F08 | Java_07_JdbcDeviceRepository.md、Java_08_DeviceService.md、Java_09_DeviceResource.md |
| I13 | F08 | Web_01_画面とAPI.md |
| I14 | F09 | Java_07_JdbcDeviceRepository.md、Java_08_DeviceService.md、Java_09_DeviceResource.md |
| I15 | F09 | Web_01_画面とAPI.md |
| I16 | F10 | Java_07_JdbcDeviceRepository.md、Java_08_DeviceService.md、Java_09_DeviceResource.md |
| I17 | F10 | Web_01_画面とAPI.md |
| I18 | F11 | 結合試験_Oracle_HTTP_MQTT.md |
| I19 | F11 | Java_07_JdbcDeviceRepository.md、Java_08_DeviceService.md、Java_09_DeviceResource.md |
| I20 | F11 | Web_01_画面とAPI.md |
| I21 | F12 | Java_02_JdbcSensorDataRepository.md、Java_03_SensorDataFilter.md、Java_04_SensorDataService.md、Java_05_SensorResource.md |
| I22 | F12 | Web_01_画面とAPI.md |

**注：** APIとWebの連携・Oracleの実動作は、作業Issueの単体確認だけでなく[結合試験](結合試験_Oracle_HTTP_MQTT.md)でも確認します。
