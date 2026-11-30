# [Task 01] Repository共通入力検証

> **配布用Issue本文**：GitHubのIssues → New issueに貼り付けます。番号01～11は教材内の管理番号で、実際のGitHub Issue番号とは異なります。
> 各Issueは完成版の仕様を実装する課題です。試験方法・実施時期は対応するテスト仕様書に従ってください。

**担当（仮）：** B  
**Labels：** `task`, `area:repository`  
**対象：** `src/main/java/jp/ac/funagi/iot/repository/AbstractSensorDataRepository.java`  
**着手条件：** なし  
**テスト仕様書：** [Test_01](https://github.com/t-hkd28/iot-service/blob/master/docs/tests/Test_01.md)

## 目的

データの必須項目、limitの範囲検証、取得リストの不変性を実装する。

## 実装タスク

- [ ] save(data)でnullと必須フィールドを検証し、正常時にdoSaveへ委譲する
- [ ] findAll(limit)で1～1000を許可し、それ以外を拒否する
- [ ] doFindAllが返す一覧をList.copyOfで変更不可にする

## テスト・受入条件

- [ ] 偽の具象Repositoryを使いdoSave/doFindAllの呼出しを検証する
- [ ] 正常系・null・空白・境界値・変更不可リストを確認する

**結合試験で確認すること：** CSV/JDBCの実保存確認は結合段階。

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
