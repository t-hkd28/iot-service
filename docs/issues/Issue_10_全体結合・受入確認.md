# [Task 10] 全体結合・受入確認

> **配布用Issue本文**：GitHubのIssues → New issueに貼り付けます。番号01～11は教材内の管理番号で、実際のGitHub Issue番号とは異なります。
> 各Issueは完成版の仕様を実装する課題です。試験方法・実施時期は対応するテスト仕様書に従ってください。

**担当（仮）：** 全員  
**Labels：** `task`, `area:integration`  
**対象：** `docs/tests/Test_10.md／動作確認記録`  
**着手条件：** Task 01～09およびTask 11の実装・必要環境  
**テスト仕様書：** [Test_10](https://github.com/t-hkd28/iot-service/blob/master/docs/tests/Test_10.md)

## 目的

完成したシステムのMQTT→保存→REST→Web画面をCSVとOracleで通して確認する。

## 実装タスク

- [ ] CSVとOracleそれぞれで正常なメッセージを受信・保存・取得・表示できる
- [ ] limit異常・0件・同日時の並び順を確認する
- [ ] NGをIssue化し、修正・再テストを完了する

## テスト・受入条件

- [ ] 実際のBroker、Oracle DB、Quarkus、ブラウザを使用する
- [ ] 結果・実施者・環境・失敗ログをIssue/PRに記録する

**結合試験で確認すること：** 成果物の最終受入。単体テストだけで代替しない。

## 提出・報告

- 実装コード（必要なコメントを含む）
- 結合試験の結果、未実施の項目と理由
- PR本文に関連する実際のIssue番号（`Closes #番号`）を記載
- 外部資源を使う確認は、テスト時に必要な環境・担当者と調整する

## 参照資料

- [担当別の設計書](https://github.com/t-hkd28/iot-service/blob/master/docs/design/README.md)
- [Repository内部設計](https://github.com/t-hkd28/iot-service/blob/master/docs/design/内部設計/Repository.md)（該当時）
- [テスト方針](https://github.com/t-hkd28/iot-service/blob/master/docs/tests/README.md)
- [GitHub運用ガイド](https://github.com/t-hkd28/iot-service/blob/master/docs/GitHubチーム開発_運用ルール・操作手順.md)
