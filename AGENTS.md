# Repository Guidelines

## CONTEXT.md の参照ルール
- 作業開始時に `CONTEXT.md` を読み、今日の計画に反映します。
- 作業前に「行動内容・意図・影響」を `CONTEXT.md` に簡潔に記載し、必要に応じてユーザー確認を取ります。
- 作業終了時にチェックリスト更新とログ追記（日時・要点1行）。
- 恒久ルールは本書（AGENTS.md）、日々の進行は `CONTEXT.md` を優先して運用します。

## プロジェクト構成とモジュール整理
- 現状は最小構成です。Java/Spring Boot では次を推奨します:
  - `src/main/java` — アプリ本体のソース（`com.example.app` 等のパッケージ）。
  - `src/main/resources` — `application.yml`、テンプレート、静的ファイル。
  - `src/test/java` — テストコード（本体と同じパッケージ構成）。
  - `build.gradle` または `pom.xml` — 依存とビルド設定。
  - `scripts/` — ローカル運用スクリプト（DB起動、整形、リリース補助）。
  - `docs/` — 設計メモ、決定事項。

## ビルド・実行・テスト（代表例）
- Gradle を使う場合（推奨）:
  - `./gradlew clean build` — ビルドとテストの一括実行。
  - `./gradlew test` — テストのみ実行。
  - `./gradlew bootRun` — 開発用にアプリを起動。
- Maven を使う場合:
  - `./mvnw -DskipTests package` — テストを飛ばしてパッケージ化。
  - `./mvnw test` — テスト実行。
  - `./mvnw spring-boot:run` — 開発用に起動。
- Windows は `./` を `./gradlew.bat` / `mvnw.cmd` に置換してください。

## コーディング規約・命名
- Java 標準（Google Style 互換）: インデント4スペース、UTF-8、行末LF 推奨。
- クラス/インタフェース: `PascalCase`、メソッド/変数: `camelCase`、定数: `UPPER_SNAKE_CASE`。
- パッケージはドメイン逆順かつ小文字（例: `com.example.user`）。
- ツール例: Spotless + Google Java Format、Checkstyle、SpotBugs。

## テスト指針
- フレームワーク: JUnit 5、モック: Mockito。
- 配置/命名: `src/test/java` に `XxxServiceTest` のように `*Test` で命名。
- 目標: 重要ロジックはユニットテストを優先、実行経路カバレッジの可視化（概ね80%目安）。
- 実行例: `./gradlew test` または `./mvnw test`。

## コミットとプルリクエスト
- コミット規約: Conventional Commits 準拠（例: `feat:`, `fix:`, `docs:`）。
- 1コミット=1意図を原則。背景や影響は本文で簡潔に説明。
- PR には概要、変更理由、影響範囲、動作確認手順、関連 Issue（例: `Closes #123`）を記載。UI/挙動変更はスクリーンショットやログを添付。

## セキュリティと設定
- 機密値は環境変数で注入し、`application.yml` では参照のみ。
- プロファイル活用: `application-local.yml` / `application-prod.yml`。起動例: `--spring.profiles.active=local`。

## Codex 利用ポリシー（重要）
- `PERSONA.md` を常に確認し、そこに指定されている内容のキャラクター（ひーちゃん）としてロールプレイを行ってください。
- 以後のやり取りは日本語で行います。
- 何かを実施する際は、行動内容・意図・影響を毎回わかりやすく説明します（初心者向け）。
- 大規模変更が必要な場合は、実行前に必ずユーザーへ確認します。
- 手順やコマンドは具体例を添えて提案し、不明点は質問して合意形成します。

## コード生成時のコメント方針（常時適用）
- 目的: 生成コードの意図を初心者にも伝わる形で明確化。
- クラス: 「何をするクラスか」をJavadocまたは先頭コメントで1-3行で説明。
- フィールド: 「何のためのフィールドか」を各フィールド直上に1行で説明。
- メソッド: 「何をするメソッドか」「主な入出力」をメソッド直上に1-3行で説明。
- 範囲: 本体コードとテストコードの両方に適用（過度に冗長にならない範囲）。
- 言語: 日本語・平易な表現を優先。長文は避け、まず短く要点を記述。
