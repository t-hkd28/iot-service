# [Task 04] ServiceのJSON登録と取得

> **配布用Issue本文**：GitHubのIssues → New issueに貼り付けます。番号01～11は教材内の管理番号で、実際のGitHub Issue番号とは異なります。
> 各Issueは完成版の仕様を実装する課題です。試験方法・実施時期は対応するテスト仕様書に従ってください。

**担当（仮）：** C  
**Labels：** `task`, `area:service`  
**対象：** `src/main/java/jp/ac/funagi/iot/service/SensorDataService.java`  
**着手条件：** なし  
**テスト仕様書：** [Test_04](https://github.com/t-hkd28/iot-service/blob/master/docs/tests/Test_04.md)

## 目的

JSONをSensorDataへ変換して保存し、findAllはRepositoryへ委譲する。

## 実装タスク

- [ ] 正常JSONをSensorDataへ変換しRepository.saveを1回呼ぶ
- [ ] 不正JSONのIOExceptionを適切に伝える
- [ ] findAll(limit)の引数と戻り値を委譲する

## テスト・受入条件

- [ ] MockitoのSensorDataRepositoryと実ObjectMapperで検証する
- [ ] 実CSV・実DBを使わない

**結合試験で確認すること：** MQTT・RESTとの接続確認は結合段階。

## 提出・報告

- 実装コード（必要なコメントを含む）
- 実行した単体テストの結果、未実施の項目と理由
- PR本文に関連する実際のIssue番号（`Closes #番号`）を記載
- 外部資源を使う確認は、テスト時に必要な環境・担当者と調整する

## 参照資料

- [担当別の設計書](https://github.com/t-hkd28/iot-service/blob/master/docs/design/README.md)
- [Repository内部設計](https://github.com/t-hkd28/iot-service/blob/master/docs/design/内部設計/Repository.md)（該当時）
- [テスト方針](https://github.com/t-hkd28/iot-service/blob/master/docs/tests/README.md)
- [GitHub運用ガイド](https://github.com/t-hkd28/iot-service/blob/master/docs/GitHubチーム開発_運用ルール・操作手順.md)
