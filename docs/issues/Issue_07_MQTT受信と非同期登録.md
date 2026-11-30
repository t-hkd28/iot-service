# [Task 07] MQTT受信と非同期登録

> **配布用Issue本文**：GitHubのIssues → New issueに貼り付けます。番号01～11は教材内の管理番号で、実際のGitHub Issue番号とは異なります。
> 各Issueは完成版の仕様を実装する課題です。試験方法・実施時期は対応するテスト仕様書に従ってください。

**担当（仮）：** A  
**Labels：** `task`, `area:mqtt`  
**対象：** `src/main/java/jp/ac/funagi/iot/mqtt/MqttReceiver.java`  
**着手条件：** なし（Serviceの型・メソッド宣言を利用）  
**テスト仕様書：** [Test_07](https://github.com/t-hkd28/iot-service/blob/master/docs/tests/Test_07.md)

## 目的

Pahoによる接続・購読と、SingleThreadExecutor経由での登録を実装する。

## 実装タスク

- [ ] MQTT購読したJSONをUTF-8で文字列化する
- [ ] コールバックでは保存せずExecutorに処理を渡す
- [ ] ワーカーからService.registerを呼び、例外は記録して次の処理を続行する
- [ ] 停止時にdisconnect/closeとExecutor.shutdownを行う

## テスト・受入条件

- [ ] 実装時にはソースレビューで受信・非同期・終了処理を確認する（JUnit/Mockitoの単体試験は必須としない）
- [ ] Brokerを使用した試験は統合後に[Test_07](https://github.com/t-hkd28/iot-service/blob/master/docs/tests/Test_07.md)を実施する
- [ ] Brokerとの接続失敗、不正JSON受信、停止操作を記録する

## 提出・報告

- 実装コード（必要なコメントを含む）
- 担当する試験の結果、未実施の項目と理由
- PR本文に関連する実際のIssue番号（`Closes #番号`）を記載
- 外部資源を使う確認は、テスト時に必要な環境・担当者と調整する

## 参照資料

- [担当別の設計書](https://github.com/t-hkd28/iot-service/blob/master/docs/design/README.md)
- [Repository内部設計](https://github.com/t-hkd28/iot-service/blob/master/docs/design/内部設計/Repository.md)（該当時）
- [テスト方針](https://github.com/t-hkd28/iot-service/blob/master/docs/tests/README.md)
- [GitHub運用ガイド](https://github.com/t-hkd28/iot-service/blob/master/docs/GitHubチーム開発_運用ルール・操作手順.md)
