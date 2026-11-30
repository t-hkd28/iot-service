# [Task 05] 設定に応じたRepository選択

> **配布用Issue本文**：GitHubのIssues → New issueに貼り付けます。番号01～11は教材内の管理番号で、実際のGitHub Issue番号とは異なります。
> 各Issueは完成版の仕様を実装する課題です。試験方法・実施時期は対応するテスト仕様書に従ってください。

**担当（仮）：** C  
**Labels：** `task`, `area:repository`  
**対象：** `src/main/java/jp/ac/funagi/iot/repository/RepositoryProducer.java`  
**着手条件：** なし（JdbcSensorDataRepositoryの型は既に存在）  
**テスト仕様書：** [Test_05](https://github.com/t-hkd28/iot-service/blob/master/docs/tests/Test_05.md)

## 目的

StorageTypeに応じてCSVかJDBCのRepositoryを提供する。

## 実装タスク

- [ ] CSVではCsvSensorDataRepositoryを生成する
- [ ] JDBCではdataSource.get()で取得してJdbcSensorDataRepositoryを生成する
- [ ] CSVではdataSource.get()を呼ばない
- [ ] Instance<DataSource>のまま扱い直接注入へ戻さない

## テスト・受入条件

- [ ] storageTypeを切り替えて生成型を検証する
- [ ] Instance<DataSource>のgetがCSVで呼ばれないことを確認する

**結合試験で確認すること：** 実Oracle接続と設定注入の確認は結合段階。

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
