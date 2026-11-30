# [Task 08] WebのAPI通信モジュール

> **配布用Issue本文**：GitHubのIssues → New issueに貼り付けます。番号01～11は教材内の管理番号で、実際のGitHub Issue番号とは異なります。
> 各Issueは完成版の仕様を実装する課題です。試験方法・実施時期は対応するテスト仕様書に従ってください。

**担当（仮）：** E  
**Labels：** `task`, `area:web`  
**対象：** `src/main/resources/META-INF/resources/js/sensor-api.js`  
**着手条件：** なし  
**テスト仕様書：** [Test_08](https://github.com/t-hkd28/iot-service/blob/master/docs/tests/Test_08.md)

## 目的

fetchでセンサーデータ一覧を取得しエラーを呼出元へ伝える。

## 実装タスク

- [ ] limitをクエリに設定してGETする
- [ ] 正常時のJSON配列を返す
- [ ] 非200系応答や非配列はErrorとして扱う
- [ ] 通信拒否の例外を呼出元に伝える

## テスト・受入条件

- [ ] JavaScriptはJUnit・自動テストを要求しない。ブラウザと開発者ツールで[Test_08](https://github.com/t-hkd28/iot-service/blob/master/docs/tests/Test_08.md)を手動実施する
- [ ] 実行できない条件は未実施・保留と理由をIssueへ記録する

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
