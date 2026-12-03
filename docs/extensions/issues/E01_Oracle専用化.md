# Oracle専用化（E01）

**前提：** 現行版完成  
**参照資料：** 設計書「Oracle専用化」／テスト仕様書の「対応課題」欄で本Issueの作業記号を確認

## 目的

Oracle DBを利用する構成に統一する。保存方式の切替機構は残し、CSV用ソースは削除する。

## 作業

`CsvSensorDataRepository.java`を削除し、CSV専用の設定とテストを整理する。`RepositoryProducer`・`StorageType`・`app.storage.type`は維持し、`JDBC`選択時はOracle用Repositoryを提供、`CSV`選択時は非対応のエラーを通知する。CDIテストと注入処理を確認する。

## 完成条件

`JDBC`設定でMQTT→Oracle保存、REST→Web表示が動作すること、`CSV`指定は非対応としてエラーになること、保存方式の切替機構が残っていることを確認する。

対応するテストを実施し、結果をPRに記録してレビューを受けること。
