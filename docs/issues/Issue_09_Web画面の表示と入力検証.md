# [Task 09] Web画面の表示と入力検証

> **配布用Issue本文**：GitHubのIssues → New issueに貼り付けます。番号01～11は教材内の管理番号で、実際のGitHub Issue番号とは異なります。
> 各Issueは完成版の仕様を実装する課題です。試験方法・実施時期は対応するテスト仕様書に従ってください。

**担当（仮）：** E  
**Labels：** `task`, `area:web`  
**対象：** `src/main/resources/META-INF/resources/js/script.js`  
**着手条件：** Task 08との実ファイル連携は後で確認  
**テスト仕様書：** [Test_09](https://github.com/t-hkd28/iot-service/blob/master/docs/tests/Test_09.md)

## 目的

入力検証、表示切替、初期取得、エラーメッセージ、通信中制御を実装する。

## 実装タスク

- [ ] limit不正なら通信しない
- [ ] 初回にlimit=100で取得する
- [ ] 成功・0件・失敗を区別して表示する
- [ ] 通信中はボタンを無効にする
- [ ] 値をtextContentで表示する

## テスト・受入条件

- [ ] JavaScriptはJUnit・自動テストを要求しない。ブラウザと開発者ツールで[Test_09](https://github.com/t-hkd28/iot-service/blob/master/docs/tests/Test_09.md)を手動実施する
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
