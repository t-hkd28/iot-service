# [Task 11] Oracle用SENSOR_DATAテーブル作成SQL

> **配布用Issue本文**：GitHubのIssues → New issueに貼り付けます。番号01～11は教材内の管理番号で、実際のGitHub Issue番号とは異なります。
> 各Issueは完成版の仕様を実装する課題です。試験方法・実施時期は対応するテスト仕様書に従ってください。

**担当（仮）：** B  
**Labels：** `task`, `area:database`  
**対象：** `src/main/resources/db/schema-oracle.sql`  
**着手条件：** なし（Task 02/03の実DB結合試験より先に完了）  
**テスト仕様書：** [Test_11](https://github.com/t-hkd28/iot-service/blob/master/docs/tests/Test_11.md)

## 目的

Oracle Databaseで使用するSENSOR_DATAテーブルを定義するSQLを実装する。

## 実装タスク

- [ ] IDは自動採番の主キーとする
- [ ] SENSOR_ID VARCHAR2(50) NOT NULL
- [ ] SENSOR_TYPE VARCHAR2(30) NOT NULL
- [ ] SENSOR_VALUE NUMBER(14,4) NOT NULL
- [ ] UNIT VARCHAR2(20) NOT NULL
- [ ] MEASURED_AT TIMESTAMP NOT NULL
- [ ] 同一ユーザーで手動実行でき、テーブル構造を確認できる
- [ ] DDL実行をアプリ起動時に自動化しない

## テスト・受入条件

- [ ] Oracle接続環境でSQLを手動実行して成功することを確認する
- [ ] USER_TAB_COLUMNSやDESCで列名・型・NULL制約を確認する
- [ ] テスト用INSERT/SELECTを行い、必要なら自分のデータを削除する
- [ ] DDLは単体モックだけでは検証できない

**結合試験で確認すること：** DB外部設計とJdbcSensorDataRepositoryの項目定義に一致させる。

## 提出・報告

- 実装コード（必要なコメントを含む）
- DDL実行結果・列と制約の照合結果・未実施の項目と理由
- PR本文に関連する実際のIssue番号（`Closes #番号`）を記載
- 外部資源を使う確認は、テスト時に必要な環境・担当者と調整する

## 参照資料

- [担当別の設計書](https://github.com/t-hkd28/iot-service/blob/master/docs/design/README.md)
- [Repository内部設計](https://github.com/t-hkd28/iot-service/blob/master/docs/design/内部設計/Repository.md)（該当時）
- [テスト方針](https://github.com/t-hkd28/iot-service/blob/master/docs/tests/README.md)
- [GitHub運用ガイド](https://github.com/t-hkd28/iot-service/blob/master/docs/GitHubチーム開発_運用ルール・操作手順.md)

### DDLの確認SQL例（作成するSQLの答えではありません）

```sql
SELECT column_name, data_type, data_length, data_precision, data_scale, nullable
FROM user_tab_columns
WHERE table_name = 'SENSOR_DATA'
ORDER BY column_id;
```

`ID`のIDENTITY設定、主キー制約も確認すること。
