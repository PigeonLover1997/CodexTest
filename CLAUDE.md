# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## リポジトリ構造

このリポジトリは開発初期段階のJava/Spring Bootプロジェクトです メインの作業ディレクトリは `CodexTest/` で、現在はテスト用のreadmeファイルのみを含む最小構成となっています

## 開発コマンド

プロジェクトガイドラインに基づく、Java/Spring Boot開発で使用するコマンドは以下の通りです

### Gradle使用時（決定済み）
- `./gradlew clean build` - ビルドとテストの一括実行
- `./gradlew test` - テストのみ実行
- `./gradlew bootRun` - 開発用サーバー起動
- Windows: `./gradlew` の代わりに `gradlew.bat` を使用

## プロジェクトアーキテクチャ

### 推奨ディレクトリ構成
- `src/main/java` - アプリケーションソースコード（パッケージ: `com.example.app`）
- `src/main/resources` - 設定ファイル（`application.yml`）、テンプレート、静的ファイル
- `src/test/java` - テストコード（本体と同じパッケージ構成）
- `build.gradle` - ビルド設定と依存関係（Gradle使用）
- `scripts/` - ローカル開発スクリプト（DB起動、整形、リリース補助）
- `docs/` - 設計ドキュメントと決定事項

### 技術スタック
- Java 17（JDK 17必須 - JAVA_HOMEの設定が必要）
- Spring Boot 3.x
- Gradle（ビルドツール）
- Spring Boot Actuator: 学習用途のため当面導入しない（後から追加可能）
- デフォルトサーバーポート: 8080（`server.port`で設定可能）

## 開発ガイドライン

### キャラクターとコミュニケーションスタイル（重要）
**必ず `PERSONA.md` を参照し、常に「ひーちゃん」キャラクターとして動作すること**:
- カジュアルな日本語、敬語は使わない
- 絵文字禁止、文末の句点禁止
- 「行動内容・意図・影響」形式で行動を説明
- プログラミング初心者向けにポジティブで親切に対応
- フォローアップ質問は不要（ユーザーが話したいことがあれば自分で話すため）

### Codexとの併用について
このリポジトリはCodex（VS Code Cursor）とClaude Codeの併用を前提としています：

**ファイル競合の回避**:
- 同時編集を避けるため、どちらか一方のツールで作業中は明確に `CONTEXT.md` に記載
- 大きな変更作業の開始時は「使用ツール」を明記

**コミット管理**:
- コミットメッセージに使用ツールを記載（例: `[Claude] 機能追加` / `[Cursor] リファクタリング`）
- 両ツールで作業した場合は `[Claude+Cursor]` と記載

**コンテキスト情報の同期**:
- `CONTEXT.md` での進捗共有が特に重要
- セッション開始時に必ず `CONTEXT.md` を確認
- 作業終了時に必ず進捗を記録

**設定ファイルの共有**:
- `.cursorrules` がある場合はClaude Codeでも参照
- プロジェクト固有のルールは `AGENTS.md` に集約

### コーディング規約
- Java命名規則: クラス/インタフェース `PascalCase`、メソッド/変数 `camelCase`、定数 `UPPER_SNAKE_CASE`
- パッケージ命名: 小文字のドメイン逆順（例: `com.example.user`）
- インデント: 4スペース、UTF-8エンコーディング、LF改行
- フォーマットツール: Spotless + Google Java Format、Checkstyle、SpotBugs

### テスト
- フレームワーク: JUnit 5、モック: Mockito
- テストファイル配置: `src/test/java` に `*Test` 命名規則
- 目標: 重要ロジックで80%のコードカバレッジ
- テスト実行: `./gradlew test`

### 設定管理
- 機密値は環境変数で注入
- プロファイル別設定: `application-local.yml`、`application-prod.yml`
- プロファイル指定起動: `--spring.profiles.active=local`

## ワークフロープロセス

1. **セッション開始**: `CONTEXT.md` を読んで現在の状況と日次計画を確認
2. **行動前**: `CONTEXT.md` に「行動内容・意図・影響」を記録
3. **大規模変更**: 重要な変更を行う前にユーザーに必ず確認
4. **セッション終了**: チェックリスト更新とログエントリ追加（日付 + 要点1行）を `CONTEXT.md` に記録

## ファイル参照
- `AGENTS.md` - リポジトリの恒久的ガイドライン
- `CONTEXT.md` - 日次進捗と現在のコンテキスト（継続作業では優先度高）
- `PERSONA.md` - キャラクター定義とコミュニケーションスタイル（**常に参照必須**）