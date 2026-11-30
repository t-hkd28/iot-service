# [Task 06] GET api/sensors実装

> **配布用Issue本文**：GitHubのIssues → New issueに貼り付けます。番号01～11は教材内の管理番号で、実際のGitHub Issue番号とは異なります。
> 各Issueは完成版の仕様を実装する課題です。試験方法・実施時期は対応するテスト仕様書に従ってください。

**担当（仮）：** D  
**Labels：** `task`, `area:rest`  
**対象：** `src/main/java/jp/ac/funagi/iot/resource/SensorResource.java`  
**着手条件：** なし（Serviceの型・メソッド宣言を利用）  
**テスト仕様書：** [Test_06](https://github.com/t-hkd28/iot-service/blob/master/docs/tests/Test_06.md)

## 目的

GET /api/sensors のパラメータ検証と一覧取得を実装する。

## 実装タスク

- [ ] limit省略時100、指定時1～1000を受け入れる
- [ ] 0/1001などの範囲外はHTTP 400にする
- [ ] 正常時はService.findAllを呼びJSON配列を返す
- [ ] RepositoryExceptionは既存ExceptionMapperによってHTTP 500に変換される

## テスト・受入条件

- [ ] Serviceをモック化して引数と結果、HTTPステータスを検証する
- [ ] Quarkus起動型テストはRepository設定で失敗する場合があるため、まずResource単位を優先する

**結合試験で確認すること：** HTTPの実ルーティング・シリアライズはREST結合試験で確認。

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
