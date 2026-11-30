# [Task 02] JDBCへの1件登録

> **配布用Issue本文**：GitHubのIssues → New issueに貼り付けます。番号01～11は教材内の管理番号で、実際のGitHub Issue番号とは異なります。
> 各Issueは完成版の仕様を実装する課題です。試験方法・実施時期は対応するテスト仕様書に従ってください。

**担当（仮）：** B  
**Labels：** `task`, `area:jdbc`  
**対象：** `src/main/java/jp/ac/funagi/iot/repository/JdbcSensorDataRepository.java`  
**着手条件：** なし（共通Repositoryは既存のクラス・メソッド宣言を利用）  
**テスト仕様書：** [Test_02](https://github.com/t-hkd28/iot-service/blob/master/docs/tests/Test_02.md)

## 目的

DataSourceとPreparedStatementを使用してSENSOR_DATAへ1件INSERTする。

## 実装タスク

- [ ] 対象の5項目をPreparedStatementで設定しINSERTする
- [ ] Connection/PreparedStatementをtry-with-resourcesで閉じる
- [ ] SQLExceptionをRepositoryExceptionに包む

## テスト・受入条件

- [ ] MockitoでDataSource、Connection、PreparedStatementを代替する
- [ ] SQL/パラメータ設定/executeUpdate呼出し/close/SQLExceptionを検証する

**結合試験で確認すること：** 実DBでのINSERTはSQL作成Issueの完了後に検証。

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
