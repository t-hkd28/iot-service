# [Task 03] JDBCから最新データ取得

> **配布用Issue本文**：GitHubのIssues → New issueに貼り付けます。番号01～11は教材内の管理番号で、実際のGitHub Issue番号とは異なります。
> 各Issueは完成版の仕様を実装する課題です。試験方法・実施時期は対応するテスト仕様書に従ってください。

**担当（仮）：** B  
**Labels：** `task`, `area:jdbc`  
**対象：** `src/main/java/jp/ac/funagi/iot/repository/JdbcSensorDataRepository.java`  
**着手条件：** なし（Task 02と同一ファイルのためブランチ調整が必要）  
**テスト仕様書：** [Test_03](https://github.com/t-hkd28/iot-service/blob/master/docs/tests/Test_03.md)

## 目的

測定日時降順、同日時はID降順で上位limit件を取得する。

## 実装タスク

- [ ] SQLの並び順とROWNUM上限を仕様どおりにする
- [ ] ResultSetからSensorDataの一覧へ変換する
- [ ] Connection/PreparedStatement/ResultSetを閉じる
- [ ] SQLExceptionをRepositoryExceptionに包む

## テスト・受入条件

- [ ] MockitoでResultSet等を代替して複数行/0行/同日時/例外を確認する
- [ ] limitをSQLパラメータとして渡すことを検証する

**結合試験で確認すること：** 実DBでのソート・ROWNUM動作はSQL作成Issueの完了後に検証。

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
