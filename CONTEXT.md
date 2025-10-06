 # CONTEXT
 
 このファイルは、継続作業の文脈（目的・決定・残タスク・想定コマンド・影響）を1ページに集約するためのメモです。セッション開始時に確認し、終了時に更新してください。
 
## 今日の状態 / 決定
- 技術方針: Java 17、Spring Boot 3.x（想定→使用）
- ビルド: Gradle（決定）
- Actuator: 学習用途のため当面入れない（後から追加可）
- 作成済み: `AGENTS.md`（ガイドライン）、以後の会話は日本語・初心者向け説明を徹底
 
## 次回やること（To‑Do）
- [x] Gradle/Maven を選定（意図: チーム/CI適合、影響: スクリプト/CI設定）
- [x] Spring Boot 雛形生成（Gradle, Actuatorなし）（意図: 最小構成の確立、影響: 新規ファイル多数追加）
- [x] 起動確認（意図: 開発環境の健全性、影響: 8080ポート使用）
- [ ] Gradle Wrapper を生成しコミット（意図: 再現性と環境差吸収、影響: `gradlew*`/`gradle/wrapper/*` 追加）
- [ ] Lint/Format 導入（Spotless/Checkstyle）（意図: 品質基盤、影響: CIにジョブ追加）
- [ ] 入力バリデーション付き POST エンドポイント + テスト（意図: validation 学習、影響: コード/テスト追加）
- [ ] Actuator の追加と最小公開設定（任意）（意図: 運用可視化の学習、影響: 監視用エンドポイント追加）
- [ ] README 追補（API使い方/設計方針）（意図: オンボーディング強化、影響: ドキュメント更新）
- [x] README 更新（意図: 開発者オンボーディング、影響: 手順が最新化）

## 本日作業（行動内容・意図・影響）
- 行動内容: Gradle + Spring Boot 最小雛形（web/validation/test/devtools/configuration-processor）を追加し、`HelloController` を作成
- 意図: 学習に集中できる最小構成で早期に起動確認
- 影響: 依存・ディレクトリが追加され、ビルド時間と成果物サイズが増加（軽微）
 
 ## コマンドメモ（候補）
 - Gradle: `./gradlew bootRun`、`./gradlew test`、`./gradlew clean build`
 - Maven: `./mvnw spring-boot:run`、`./mvnw test`、`./mvnw -DskipTests package`
 - Windows は `gradlew.bat` / `mvnw.cmd` を使用
 
 ## リスク / 影響
 - JDK 17 必須（JAVA_HOME設定が必要）
 - ポート競合（デフォルト 8080）。既存サービスと重なる場合は `server.port` を変更
 - 依存の大量追加に伴うCI時間増加（キャッシュ活用を検討）
 
## ログ（進捗の記録）
- 2025-09-07: `AGENTS.md` 追加。以後は日本語・初心者向けに行動内容/意図/影響を説明する方針を確立。
- 2025-09-21: Gradle/Spring Boot 最小雛形（web/validation/test/devtools）追加。Actuatorは当面なし。
- 2025-09-21: README に起動/テスト手順を追加。
- 2025-09-22: 起動確認 OK（/api/hello が 200 & 期待レスポンス）。
