**概要**
- Java 17 / Spring Boot 3.3 / Gradle を使った最小サンプルです。
- 依存: `web`, `validation`, `test`, `devtools`, `configuration-processor`（Actuator は未導入）。
- エンドポイント: `GET /api/hello` → `{ "message": "Hello from Spring Boot!" }`

**前提条件**
- JDK 17 がインストールされていること（`java -version` で確認）。
- Gradle をローカルにインストール済み、もしくは一度インストールしてから `gradle wrapper` でラッパーを作成してください（本リポジトリにはまだ同梱していません）。

**クイックスタート（Gradle ローカル実行）**
- 依存取得とビルド: `gradle clean build`
- アプリ起動: `gradle bootRun`
- テスト実行: `gradle test`

**Windows の例（PowerShell）**
- ビルド: `` gradle clean build ``
- 起動: `` gradle bootRun ``
- テスト: `` gradle test ``

**Gradle Wrapper の作成（任意）**
- 一度だけローカル Gradle でラッパーを作成: `gradle wrapper`
- 以降はラッパーで実行（OS共通）:
  - ビルド: `./gradlew clean build`（Windows: `gradlew.bat clean build`）
  - 起動: `./gradlew bootRun`（Windows: `gradlew.bat bootRun`）
  - テスト: `./gradlew test`（Windows: `gradlew.bat test`）

**動作確認**
- 起動後にブラウザまたは curl で確認:
  - `http://localhost:8080/api/hello`
  - 応答例: `{ "message": "Hello from Spring Boot!" }`

**設定**
- アプリ名: `src/main/resources/application.yml` の `spring.application.name`。
- ポート: 既定は `8080`。変更する場合は `application.yml` に `server.port` を追記。

**トラブルシュート**
- JAVA_HOME 未設定/バージョン違い: `java -version` を確認し、JDK 17 を使用してください。
- ポート競合（8080使用中）: `application.yml` に `server.port: 8081` などを設定。
- 依存解決に時間がかかる: 初回のみ時間がかかります。2回目以降はキャッシュで短縮されます。

**ディレクトリ構成（抜粋）**
- `src/main/java/com/example/app/Application.java` … 起動クラス
- `src/main/java/com/example/app/web/HelloController.java` … 挨拶API
- `src/main/java/com/example/app/web/HelloResponse.java` … レスポンスDTO
- `src/test/java/com/example/app/web/HelloControllerTest.java` … コントローラテスト

**今後の予定（任意）**
- フォーマッタ/Lint: Spotless + Google Java Format
- 運用可視化が必要になったら Actuator を追加
