# GitHub Issue配布用本文（指導員・チーム共有）

このフォルダのファイルは**Issueの本文案**です。GitHubのIssuesへ登録して使います。`Task 01`などの管理番号は実際のGitHub Issue番号とは異なります。

## 推奨順（着手・統合は分ける）

| 段階 | Issue | 備考 |
|---|---|---|
| 開始直後・並行可 | 01（Repository共通）、04（Service）、05（Producer）、06（REST）、08/09（Web） | JUnitのモックまたはブラウザ試験で独立作業を進める |
| 開始直後・並行可 | 11（Oracle DDL）、02/03（JDBC）、07（MQTT） | JDBC単体はOracle不要。MQTT結合はBroker利用時 |
| 担当機能の実装後 | 各担当のJUnit・レビュー・PR | MQTTはコードレビュー、Webはブラウザ手動確認 |
| 統合後 | 07（Broker結合）、11（DDL）、02/03（Oracle結合）、10（全体結合） | 実機確認をPR前の単体試験に混ぜない |

各ファイルのテスト詳細は[テスト仕様書](../tests/README.md)を参照してください。
