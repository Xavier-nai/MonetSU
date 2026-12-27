<p align="center">
  <img src="manager/src/main/res/drawable-nodpi/ic_launcher.png" alt="MonetSU アプリアイコン" width="120" height="120">
</p>

<h1 align="center">MonetSU</h1>

<p align="center">
  <a href="README.md">简体中文</a> | <a href="README.zh-TW.md">繁體中文</a> | <a href="README.en.md">English</a> | <a href="README.bo.md">བོད་སྐད།</a> | <a href="README.tr.md">Türkçe</a> | <a href="README.ar.md">العربية</a><br>
  <a href="README.id.md">Bahasa Indonesia</a> | <a href="README.ru.md">Русский</a> | <strong>日本語</strong> | <a href="README.ko.md">한국어</a> | <a href="README.ug.md">ئۇيغۇرچە</a> | <a href="README.hi.md">हिन्दी</a>
</p>

<p align="center">
  <strong>ワイヤレスデバッグ、PC の ADB、Root による起動、アプリの権限付与、ADB プラグイン、アプリの凍結、拡張ツール、自動化、ターミナル機能を備えた Android ADB / Root 権限管理ツール。iOS スタイルのリアルタイム Liquid Glass UX デザインを採用</strong>
</p>

<p align="center">
  <a href="https://github.com/monetcarlos2026/MonetSU"><img src="https://img.shields.io/static/v1?label=GitHub&amp;message=monetcarlos2026%2FMonetSU&amp;color=1855a5&amp;labelColor=343e50&amp;style=flat" alt="GitHub · monetcarlos2026/MonetSU"></a>
  <a href="LICENSE"><img src="https://img.shields.io/static/v1?label=License&amp;message=Apache-2.0&amp;color=1855a5&amp;labelColor=343e50&amp;style=flat" alt="License · Apache-2.0"></a>
  <a href="https://github.com/monetcarlos2026/MonetSU/releases"><img src="https://img.shields.io/github/downloads/monetcarlos2026/MonetSU/total?color=1855a5&amp;label=GitHub%20Downloads&amp;labelColor=343e50&amp;style=flat" alt="Total GitHub release asset downloads"></a>
  <img src="https://img.shields.io/static/v1?label=Design%20Style&amp;message=Liquid%20Glass&amp;color=1855a5&amp;labelColor=343e50&amp;style=flat" alt="Design Style · Liquid Glass">
</p>

<p align="center">
  <a href="#compatibility"><img src="docs/badges/platform.svg" alt="Platform · Android"></a>
  <a href="#compatibility"><img src="docs/badges/android.svg" alt="Minimum supported Android version: Android 12 (API 31)"></a>
  <a href="#compatibility"><img src="docs/badges/api-level.svg" alt="Android API level 31 and later"></a>
  <a href="#compatibility"><img src="docs/badges/shizuku-api.svg" alt="Shizuku API 13.6 compatible"></a>
</p>

<p align="center">
  <a href="https://github.com/monetcarlos2026/MonetSU/releases"><img src="https://img.shields.io/github/v/release/monetcarlos2026/MonetSU?label=GitHub&amp;labelColor=343e50&amp;color=1855a5&amp;style=flat" height="26" alt="GitHub Releases"></a>
  <a href="https://gitee.com/monetcarlos/monetsu/releases"><img src="docs/badges/download-gitee.svg" height="26" alt="Gitee Releases"></a>
</p>

> **重要な安全上の注意**
>
> MonetSU は、ご自身が所有するか正当な操作権限を得た端末・環境でのみ、適用法令を遵守して使用してください。ADB / Root 権限、サードパーティ製アプリやプラグインにはセキュリティ上のリスクがあります。権限付与は慎重に行い、重要なデータをバックアップしてください。本プロジェクトは違法な利用を支持せず、ソフトウェアは適用されるオープンソースライセンスに従って提供されます。法令により免除できない責任には影響しません。詳しくは [免責事項と安全上の注意（English）](DISCLAIMER.en.md) · [简体中文](DISCLAIMER.md)
>
> [セキュリティポリシー](SECURITY.md) · [安全上の推奨事項](docs/security-recommendations.md) · [プライバシーに関するお知らせ](PRIVACY.md)

## プロジェクト概要

本プロジェクトは **2027 年** に向けて開発され、継続的に開発・保守を行っています。初の正式リリースである [MonetSU 27.0.0](https://github.com/monetcarlos2026/MonetSU/releases/tag/v27.0.0) は **2026 年 12 月 21 日** に公開されました。[最新版](https://github.com/monetcarlos2026/MonetSU/releases/latest) の利用をおすすめします

MonetSU は [Shizuku](https://github.com/RikkaApps/Shizuku) を大幅にカスタマイズした Android の権限管理ツールです。完全なソースコードを独立した GitHub リポジトリで管理しています。MonetSU 独自の権限付与インターフェース、Shizuku API 13.6 との互換性、開発者向けの特権 API を提供します。Android のパッケージ名は `com.monetcarlos.monetsu` です

ワイヤレスデバッグ、PC の ADB、または既存の Root 環境を使用して MonetSU サービスを起動すると、許可されたサードパーティアプリは、自身で Root 権限を取得することなく、サービスの実行ユーザーが利用できるシステム API を使用できます。MonetSU は Android 12（API 31）以降に対応しています。Android 17 以降での利用を推奨します

## 主な機能と改善点

### アプリの権限管理と開発者向けインターフェース

- **アプリごとの権限付与。** 各リクエストについて「常に許可」「今回のみ許可」「拒否」を選択できます。アプリの絞り込み、権限状態の確認、一括取り消し、権限診断での最近の接続や権限リクエストの確認に対応します
- **クライアント連携。** MonetSU API を利用して、権限の確認・リクエスト、権限付与結果の受信、ユーザーサービスへのバインドができます。サービス起動後、互換性のある Provider を宣言したクライアントに Binder を配信でき、権限付与を受けたクライアントがサービスを利用できます
- **Shizuku 互換プラグイン。** Shizuku のパッケージ名に依存する一部クライアントをサポートする任意の同梱プラグインです。設定からインストール・アンインストールでき、元の Shizuku アプリと競合する場合は警告します
- **Dhizuku 互換プラグイン。** Dhizuku のインターフェースに依存する一部クライアントに対応する任意の同梱プラグインです。インストール・アンインストールと競合警告に対応します
- **本人確認。** 指紋、対応する顔認証、端末の画面ロック認証情報を使用して、アプリの権限付与やサービス制御などの機密操作を保護します。画面ロック認証を優先でき、通常のアプリへのアクセスは可能です

### サービスの起動、復旧、権限縮小

- **複数の起動方法。** PC の ADB、ワイヤレスデバッグ、Root、または認証済みのローカル TCP 接続から起動できます。ワイヤレスデバッグではポートの自動検出、接続ポートの手動入力、Android のペアリングコード確認後の自動起動に対応します
- **Wi-Fi なしでのオフライン起動。** 認証済みワイヤレスデバッグによる起動が成功すると、現在の起動セッションでオフライン起動を準備し、Wi-Fi 切断後にもサービスの停止と再起動ができます
- **ADB TCP モード。** 固定ポートとランダムポート、認証済みローカルポートの検出、Root による任意の TCP 永続化設定をサポートします。既存の ADB 認証が必要で、初期状態では無効です。TLS を使用しない待受ポートはローカルネットワーク経由でアクセス可能な場合があるため、信頼できるネットワークでのみ使用してください
- **端末再起動後の起動。** 起動ブロードキャスト、Root、ワイヤレスデバッグ、オフライン起動の準備、または引き続き利用可能な認証済み TCP 接続から選択します。利用可能な方法は端末のシステムと既存の認証状態によって異なります
- **自動復旧とプロセス監視。** サービスの予期しない停止や応答停止後に、限られた回数の復旧を試行します。サービス停止通知、常駐状態通知、画面復帰時の状態更新をサポートします。手動停止とシステムの制限は尊重します
- **起動・バックグラウンド設定。** 必要な権限が付与されている場合の起動時 USB デバッグ有効化、バッテリー最適化の除外申請、メーカー別自動起動の案内、起動中の画面点灯維持をオプションで利用できます。主要メーカーの端末に対応し、メーカー固有の設定を開けない場合は手動設定を案内します
- **Huawei 互換起動。** 主に Android アプリと ADB をサポートする Huawei 端末（ネイティブ専用 HarmonyOS 以外）向けです。MonetSU で認証済みのローカル ADB サービスにのみ接続し、システムのセキュリティ制限は回避しません
- **Root 権限の縮小。** 既存の Root 権限で起動した後に、権限縮小を有効にしてサービスを Shell ユーザーとして実行できます

### アプリ管理と拡張ツール

- **アプリファイアウォール。** 端末の安全な管理のための追加制御機能を提供します
- **アプリ権限管理。** 個別または複数アプリの権限を管理できます
- **Root 不要の凍結・復元。** ADB サービスの起動中にユーザーアプリ、システムアプリ、凍結済みアプリを絞り込み、個別または一括で凍結・復元できます。凍結には追加確認が必要です
- **独立 ADB の起動。** MonetSU からパッケージ名に基づき対応アプリの独立した ADB サービスを起動し、権限付与画面で状態確認や停止ができます
- **ターミナルとシステムログ。** 組み込み Shell ツール、rish と実行ファイルのエクスポート、リアルタイムログ、起動診断、キーワード検索、ログ元・重要度のフィルター、記録、スナップショット、エクスポート、共有、クラッシュログに対応します
- **ADB プラグイン管理。** ZIP パッケージのインポート、スクリプトとその出力の確認、プラグインの起動・停止・アンインストールに対応します。モジュール権限を「安全」「カスタム」「完全アクセス」から選択し、Action の確認を設定できます。手動起動したモジュールを短時間バックグラウンドで実行し続けることも可能です。WebUI Shell ブリッジや自動タスクは提供しません
- **Wi-Fi ホットスポット共有。** Wi-Fi とホットスポットの同時利用可否、Wi-Fi の接続状態、ホットスポットの状態を確認し、Android のホットスポット設定を開きます。実際の上流ネットワークは Android が選択します
- **拡張ツール。** ホーム画面からインストール済みの Super Monet アプリを開きます
- **自動化 Intent。** Tasker、MacroDroid、ADB から MonetSU サービスを制御できます
- **ユーザー補助サービス管理。** ユーザー補助サービスを検索し、状態を確認できます。システムポリシーが許可する場合は認証済み ADB または Root で有効化・無効化し、許可済みサービスの監視と再起動後の復旧を設定できます
- **デバイスオーナー管理。** デバイスオーナーの状態確認と解除の案内を提供し、Dhizuku 互換プラグインにも対応します

### インターフェースとプロジェクト構成

- **Liquid Glass の操作体験。** Super Monet の液体ガラスコンポーネントを採用し、起動案内画面と権限付与画面を再設計しています。HDR 対応ディスプレイを搭載した Android 14 以降の端末で、HDR ガラスのハイライトと HDR 選択肢の背景に対応します
- **パーソナライズ。** 下部ナビゲーション項目をカスタマイズし、ライトモード、ダークモード、システムテーマから選択できます。最近使ったアプリの一覧から MonetSU を非表示にすることも可能です
- **設定検索と統一された操作。** 設定の名称や説明から項目を検索できます。検索欄とリストを押したときの反応に一貫したデザインを適用しています。ダイアログのタイトルと下部の操作ボタンは固定され、内容のみ独立してスクロールします
- **多言語インターフェース。** 12 言語に対応し、システム言語の自動選択と手動切り替え、アラビア語・ウイグル語の右から左へのレイアウトに対応します
- **モジュール構成。** 管理アプリ、サーバー、クライアント API を独立したモジュールに分割しています。主に Kotlin と Java で記述され、C++、C、AIDL、CMake、Shell のコンポーネントを含みます。起動時の接続再試行、復旧戦略、診断記録を実装しています

## 動作の仕組みとトラブルシューティング

### Root 起動と権限縮小

- **有効にする方法：** Root 化済みの端末で設定を開き、「Root 権限を放棄」を検索して有効にします（既定では無効）。サービスを停止した後、「Root で起動」を選択し、Root マネージャーで要求を許可してください
- **動作の仕組み：** Root 権限を付与された起動処理は `libmonetsu.so` を起動します。サーバーを起動する前に UID と GID を 2000（Shell）に切り替え、補助グループを破棄し、権限の昇格を防ぎ、Linux capabilities が残っていないことを確認します。確認に失敗した場合は、黙って Root として動作するのではなく、起動を中止します
- **注意事項：** 通常の Root モードでは UID 0、ADB モードでは初めから UID 2000 を使用します。権限縮小は Root 起動時のみ有効で、端末を Root 化する機能ではなく、Root 固有の権限も失われます。SELinux と Android の制限は引き続き適用されます。Root 権限が必要な操作は Shell モードでは実行できません

### Shizuku と Dhizuku の互換性

- **動作の仕組み：** サービスの起動後、互換クライアントの Provider（`.monetsu` または `.shizuku`）に Android Binder を渡します。呼び出し元アプリの身元を検証し、ユーザーが MonetSU でクライアントを承認した後に、特権を必要とする呼び出しが許可されます。承認は Shizuku とは独立しています
- **有効にする方法と使い方：** 多くの Shizuku API クライアントは、内蔵のプロトコル互換機能で動作します。クライアントが元のパッケージ名を確認する場合は、「設定 → 互換プラグイン」から任意の Shizuku 互換プラグインをインストールしてください。MonetSU を起動してクライアントを開き直し、権限をリクエストします。プラグインはパッケージを認識させるためのものであり、第2の Shizuku サーバーではありません。元のアプリと同じパッケージ名のプラグインを同時にインストールすることはできません
- **Dhizuku：** 44.26.1224 以降で利用できます。任意のプラグインはパッケージの認識に使用されますが、互換サービスを利用するには、Android のデバイスまたはプロファイルのオーナーに MonetSU がすでに設定され、デバイス管理者が有効であり、互換サービスが有効になっている必要があります。現在のセッションで承認されたクライアントが実行できるのは、対象となるアプリの非表示化、一時停止、復元のみです。Dhizuku API のすべてに対応するわけではなく、オーナー権限を自動取得したり、Root や ADB の代わりになったりするものでもありません。オーナー設定前にデバイスオーナーの解除手順を確認してください。元の Dhizuku とその互換プラグインは共存できません

### 対応する主要 API

ネイティブの `MonetSU` API と Shizuku 互換の Binder プロトコルは、以下の機能を提供します（サーバー API 13、パッチバージョン 6）。[ネイティブ API ソース](api/api/src/main/java/com/monetcarlos/monetsu/MonetSU.java) と下記の開発者向け連携ガイドも参照してください

| API | 用途 |
| --- | --- |
| `pingBinder()`, `getVersion()`, `getServerPatchVersion()`, `getUid()` | 接続状態、バージョン、サービスの実行ユーザーの確認 |
| `addBinderReceivedListenerSticky()`, `addBinderDeadListener()` | 接続と切断のコールバック |
| `checkSelfPermission()`, `requestPermission()`, `shouldShowRequestPermissionRationale()`, `addRequestPermissionResultListener()` | ユーザーの承認と結果の処理 |
| `bindUserService()`, `peekUserService()`, `unbindUserService()` | クライアントの UserService の管理 |
| `transactRemote()`, `MonetSUBinderWrapper`, `checkRemotePermission()` | 承認済みのシステム Binder 呼び出しとサービス権限の確認 |

旧バージョンの `newProcess()` エンドポイントは旧プロトコルとの互換性のために残っていますが、ネイティブ SDK のメソッドは非公開です。新規連携には公開されている UserService インターフェースを使用してください。Binder の受信は権限の付与を意味しません。承認状態を確認し、拒否、期限切れ、切断を処理してください。実際に利用できるシステム呼び出しは端末のポリシー、サービスの実行ユーザー、Android バージョンによって決まります

### オフライン起動、端末起動時の開始、復旧

- オフライン起動では、ワイヤレス起動が成功した後に承認済みのローカルヘルパーを準備します。ヘルパーが利用可能であれば、端末を再起動するまで Wi-Fi がなくてもサービスを再起動できます。最初の ADB ペアリングを省略するものではなく、端末の再起動やアプリの更新で利用できなくなる場合があります
- 端末起動時にワイヤレスデバッグまたは事前準備を使用する場合は、初回のロック解除、Wi-Fi、既存のペアリングが必要です。Root モードでは事前の Root 権限の付与が必要です。起動時に認証済み TCP を使用する機能では、Android が維持している許可済みのローカルリスナーにのみ再接続し、新規リスナーは開きません。従来の非 TLS TCP は任意の機能で、ADB ポートがネットワークに公開される可能性があります
- 自動復旧とプロセス監視では、予期しないサービス停止時に最大3回再試行します。手動で停止した場合は復旧が一時停止します。メーカーによるバックグラウンド制限やシステムによる強制停止が復旧を妨げる場合があります

### よくある問題

- **クライアントにサービスが動作していないと表示される：** MonetSU のホーム画面で状態を確認し、クライアントを開き直して権限をリクエストしてください。必要な場合のみ適切な互換プラグインをインストールします。別の管理アプリが同じクライアントと競合していないか、クライアントが別の API を使用していないか確認してください
- **ワイヤレスまたは Root 起動に失敗する：** Android のワイヤレスデバッグ、ペアリング、ローカルネットワークへのアクセス（Android 17 以降）、または Root マネージャーでの承認を確認してください。オフライン起動が利用できない場合は、承認済みのワイヤレスデバッグで再度起動してください。PC を使う場合は MonetSU から現在の起動コマンドをコピーします
- **承認ダイアログが表示されない、または処理に失敗する：** アプリの承認状態、「手動承認のみ」の設定、サービスの実行ユーザーを確認してください。権限付与を強制するためにシステムのセキュリティを無効にしないでください。問題が繰り返し発生する場合は、「システムログ → 起動と復旧の診断」を利用し、問題報告に MonetSU のバージョン、Android バージョン、端末メーカー、起動モード、関連するエラーを添付してください

## 開発者ガイド：MonetSU の権限付与

ADB ユーティリティ、アプリ管理ツール、その他の Android アプリを開発する場合、MonetSU 独自の権限付与 API を組み込めます。**ユーザーはまず MonetSU で ADB または Root サービスを起動し、次にあなたのアプリからの権限リクエストを明示的に許可します。** これにより、アプリは独自の ADB サービスを起動することなく、サービスの許可された権限の範囲内で対応する API を使用できます

### 1. API ソースモジュールをインポートする

クライアント API は [api/](api) にあり、`aidl`、`shared`、`api`、`provider` の 4 つの Android Library モジュールが必要です。現時点でこのリポジトリでは、検証済みの公開 Maven 依存関係の座標を提供していません。ビルドの再現性を確保するため、ソースモジュールのリリースタグを固定し、[API ライセンス](api/LICENSE) と [NOTICE](NOTICE) の帰属表示を保持することを推奨します

たとえば、バージョン 46.26.1227 を使用する場合、自分の Android プロジェクトのルートで次を実行します

```sh
git clone --depth 1 --branch v46.26.1227 https://github.com/monetcarlos2026/MonetSU.git vendor/MonetSU
```

プロジェクトの Groovy 形式の `settings.gradle` に既存の設定を保持したまま以下を追加します

```groovy
def monetApi = file('vendor/MonetSU/api')
['aidl', 'shared', 'api', 'provider'].each { name ->
    include(":$name")
    project(":$name").projectDir = new File(monetApi, name)
}
```

ルートの `build.gradle` で Android Library プラグインが登録されていることを確認し、ソースモジュールの SDK を設定します。この例では MonetSU の AGP 8.11.1、JDK 21、Android SDK 36 を使用します

```groovy
plugins {
    id 'com.android.library' version '8.11.1' apply false
}

subprojects {
    plugins.withId('com.android.library') {
        if (project.name in ['aidl', 'shared', 'api', 'provider']) {
            android {
                compileSdk 36
                defaultConfig { minSdk 31 }
            }
        }
    }
}
```

既に Android Library プラグインを宣言している場合は、二重に宣言せず、アプリモジュールと整合する AGP バージョンを使用してください。依存関係のリポジトリに `google()` と `mavenCentral()` が含まれていること、アプリモジュールが Android 12（API 31）以降に対応していることを確認してください。4 つのモジュール名は `project(':api')` などの上流ソースの依存関係と一致する必要があります。既に同名のモジュールがある場合は、参照先を一貫して調整してください

アプリモジュールの `build.gradle` に以下を追加します

```groovy
dependencies {
    implementation project(':api')
    implementation project(':provider')
}
```

### 2. 権限と専用 Provider を宣言する

以下をアプリの `AndroidManifest.xml` に統合します。単一プロセスのクライアントで MonetSU 専用の `.monetsu` Provider authority を使用します。他のアプリのパッケージ名をコピーしたり、Provider のアクセス保護を削除したりしないでください

```xml
<manifest xmlns:android="http://schemas.android.com/apk/res/android">
    <uses-permission android:name="moe.shizuku.manager.permission.API_V23" />

    <queries>
        <package android:name="com.monetcarlos.monetsu" />
    </queries>

    <application>
        <provider
            android:name="com.monetcarlos.monetsu.MonetSUProvider"
            android:authorities="${applicationId}.monetsu"
            android:exported="true"
            android:multiprocess="false"
            android:permission="android.permission.INTERACT_ACROSS_USERS_FULL" />

        <activity
            android:name=".MonetSUAuthorizationActivity"
            android:exported="false" />
    </application>
</manifest>
```

- `moe.shizuku.manager.permission.API_V23` は現在の互換プロトコルにおけるクライアント識別用のマーカーです。宣言するだけで ADB や Root 権限が付与されるわけではなく、ユーザーによる MonetSU での権限付与が引き続き必要です
- `android.permission.INTERACT_ACROSS_USERS_FULL` は Provider を保護するためのものです。削除または一般アプリが利用できる権限への置き換えは行わないでください。認証済みサービスから Binder を配信できるように `exported="true"` と `multiprocess="false"` を維持してください
- `queries` は Android 11 以降で MonetSU がインストールされているか検出するためだけに使用します。広範なパッケージの可視性は不要です
- Sui の自動初期化を行わず MonetSU のみを使用したい場合は、Provider が作成される前に、既存の `Application` クラスの静的初期化処理で `MonetSUProvider.disableAutomaticSuiInitialization()` を呼び出してください
- 現在の組み込みプロセス間 Binder リクエストヘルパーは引き続き `.shizuku` authority を使用するため、このネイティブ連携例は単一プロセス用です。既存の Shizuku API クライアントでは互換性維持のために保護された `.shizuku` Provider をそのまま使用できますが、2 つの管理ツールで権限付与が共有されるとはみなさないでください

### 3. 権限をリクエストして結果を処理する（Java）

`com.monetcarlos.monetsu.MonetSU` をインポートし、画面のライフサイクルに合わせて `addBinderReceivedListenerSticky`、`addBinderDeadListener`、`addRequestPermissionResultListener` を登録します。Binder 受信コールバックを待ってからユーザー向けの権限リクエストボタンを有効にしてください。ボタン押下時の基本的な処理は次のとおりです

```java
// Only on a user-initiated action, after the Binder-received callback.
if (MonetSU.pingBinder()) {
    if (MonetSU.checkSelfPermission() == PackageManager.PERMISSION_GRANTED) {
        // Authorized: you may use the appropriate API within its permissions.
    } else if (!MonetSU.shouldShowRequestPermissionRationale()) {
        MonetSU.requestPermission(1001);
    }
}
```

登録した `OnRequestPermissionResultListener` で結果を受信します。同一の `requestCode` を照合し、結果が `PackageManager.PERMISSION_GRANTED` の場合にのみ権限が必要な処理を続行してください。拒否、今回のみの許可の失効、Binder の切断を処理し、自動的な再リクエストは行わないでください

完全な [MonetSUAuthorizationActivity.java](docs/developer/MonetSUAuthorizationActivity.java) の例には、権限リクエストボタン、Binder リスナー、権限付与コールバック、状態表示、例外処理、ライフサイクル終了時のリスナー削除が含まれています。自分のアプリのソースに例をコピーし、Java のパッケージ名とマニフェスト内の Activity 名を自分のプロジェクトに合わせ、アプリの UI からその Activity を開いてください。デバッグ用に権限付与後のみサービス UID を取得しますが、Shell コマンドは実行しません

### 4. 連携を検証する

1. Android 12（API 31）以降で最新版の MonetSU をインストールし、ユーザーが許可した ADB または Root でサービスを起動します
2. 連携したアプリをインストールして開き、Binder 接続を待って権限リクエストボタンを押します。MonetSU の権限付与ダイアログに表示されるアプリ名とパッケージ名を確認します
3. 権限付与後、例ではサービス UID が表示されます。通常、ADB/Shell は 2000、Root は 0 です。Root 起動時に権限縮小を有効にした場合も Shell として動作することがあります
4. 権限の拒否、サービス停止、権限取り消し、サービス再起動をテストしてください。権限が利用できなくなった場合は関連操作を直ちに停止し、Binder の受信だけを権限付与とみなさないでください
5. 許可された API を使用する際には、サービスの実行ユーザー、システム権限、端末ポリシー、API バージョンに基づいて利用可否を評価してください。MonetSU の権限付与フローを回避したり、保護されていない公開インターフェース経由で高権限の操作を公開したりしないでください

既存の Shizuku クライアントは MonetSU の互換機能を利用できる場合があります。Shizuku の元のパッケージ名に依存する一部のクライアントでは、任意の Shizuku 互換プラグインも必要になります。新規の MonetSU ネイティブクライアントでは、上記の独自 API による連携を使用してください

## 使用方法

1. MonetSU をインストールして開き、起動方法を選択します。PC から起動する場合、PC 起動画面に表示される現在の端末用のコマンドをコピーし、USB デバッグを有効にして認証済みの PC で実行します。アップデート後にインストールパスが変わる可能性があるため、アップグレード後はコマンドを再度コピーしてください
2. ワイヤレスデバッグによる起動には通知を許可し、Android 17 以降ではローカルネットワークへのアクセスも許可します。Android の開発者向けオプションでワイヤレスデバッグを有効にし、ペアリングコードによるペアリングを選択して MonetSU の通知にコードを入力します。ペアリング後はサービスを自動起動するか、ホーム画面に戻って「起動」を押すことができます

   オフライン起動を有効にした場合、ワイヤレスデバッグによる一度の起動成功で現在の端末起動セッションにおけるオフライン起動が準備されます。サービス停止と Wi-Fi 切断後はホーム画面のオフライン起動を押すと再起動できます。端末の再起動や MonetSU のアップデートで準備が無効になる場合があるため、端末に応じて認証済みの起動をもう一度行ってください。認証済み TCP 接続も任意の代替手段です
3. サービスを必要とするアプリから権限をリクエストし、許可する前にアプリ名とパッケージ名を確認します。権限付与を行うことでアプリはサービスの ADB または Root 権限を利用できます。権限取り消しによって対象アプリとそのリモートサービスが停止するため、作業内容を先に保存してください
4. 設定で端末再起動後の起動、自動復旧、プロセス監視を設定します。ワイヤレス起動の準備には既存のペアリングと最初の画面ロック解除後の Wi-Fi が必要です。Root または認証済み TCP による起動には、それぞれの認証または利用可能な接続が必要です。自動復旧とプロセス監視は初期状態で有効です。サービスの手動停止により現在の端末起動セッションでの自動復旧が一時停止し、手動起動で再び復旧が可能になります。バックグラウンド制限の管理にはバッテリー最適化の除外とメーカー別の自動起動案内を利用してください
5. 拡張ツールからインストール済みの Super Monet アプリを開きます。インストールされていない場合、MonetSU はブラウザーで [Gitee リリースページ](https://gitee.com/monetcarlos/super-monet-catalog/releases) を開く確認を行い、ダウンロードするバージョンを選択できます
6. ターミナルツールは、選択したフォルダーに `rish` と `rish_monetsu.dex` をエクスポートします。同名の既存ファイルは上書きしません
7. Wi-Fi ホットスポット共有では端末の同時利用可否を確認し、Android のホットスポット設定を開きます。上流ネットワークは Android が選択します。モバイルデータ通信料金を避けたい場合は、ホットスポット有効化前にすべての SIM のモバイルデータ通信を無効にし、Wi-Fi が切断されたらホットスポットも無効にしてください

## ログ

システムログには「リアルタイム」「記録」「保存済み」の表示があります。MonetSU のアプリログ、サービスログ、起動・復旧診断のみ表示します。キーワード検索、ログ元や重要度（情報、警告、エラー）の絞り込み、更新、スナップショット保存、エクスポート、共有、ログ消去に対応します。保存期間は 1、3、7 日から設定できます。記録はページを表示している間のみ実行され、最大 5 分が経過するか容量制限に達した時点で終了します。ローカルスナップショットはアプリのプライベートディレクトリに保存されます。サービス切断中も過去に記録したログを確認できます。リアルタイム実行ログの設定で対応する記録を無効にでき、クラッシュログでは最新のアプリクラッシュレポートの表示、エクスポート、共有、消去が可能です

<a name="compatibility"></a>

## 互換性

MonetSU は Shizuku クライアントに必要な Binder インターフェース、シリアル化された型、パラメーターキー、クライアント Provider の規約を維持しつつ、独自の権限付与記録と管理機能を使用します。クライアントのマニフェストに宣言された従来の権限名はクライアント識別に利用しますが、サービスの利用には MonetSU での権限付与が必要です

**MonetSU 44.26.1224** 以降で Dhizuku との互換性が追加されました。設定の任意の Dhizuku 互換プラグインを利用すると、Dhizuku のインターフェースに依存する一部のクライアントに対応できます

Super Monet 2.2.23 以降と MonetSU 27.0.2 以降を併用する場合、MonetSU と Shizuku に同時に接続し、それぞれ個別に権限をリクエストできます。Shizuku のインターフェースのみを公開する他のクライアントでは、いずれか一方のサービスのみを起動することを推奨します。クライアント側に元のサービス名が表示される場合があります。上流の署名チェックやシステム実行時権限を厳格に適用するクライアントでは、引き続き制限を受ける可能性があります

ホーム画面には Android バージョン、サービスの実行ユーザー、互換性のある Shizuku API バージョンが表示されます。対応するインターフェース言語は、簡体字中国語、繁体字中国語、チベット語（བོད་སྐད།）、英語、トルコ語（Türkçe）、アラビア語（العربية）、インドネシア語（Bahasa Indonesia）、ロシア語（Русский）、日本語（日本語）、韓国語（한국어）、ウイグル語（ئۇيغۇرچە）、ヒンディー語（हिन्दी）です。システム言語に従うこともできます

## ビルド

JDK 21、Android SDK 36 および 37、Build Tools 36.0.0、NDK 29.0.14206865、CMake 3.31.6 を使用します。`ANDROID_HOME` またはローカルの `sdk.dir` を設定し、リポジトリのルートで以下を実行してください

```sh
./gradlew :manager:assembleRelease
```

未署名の APK は `manager/build/outputs/apk/release/` に生成されます。Android SDK の apksigner でローカル署名してください。デバッグビルドには `./gradlew :manager:assembleDebug` を個別に実行します。両ビルドタイプが rish の生成パスを共有するため、個別にビルドしてください

リリースに Shizuku 互換プラグインを同梱するには、ビルド前に環境変数 `MONETSU_SIGNING_STORE`、`MONETSU_SIGNING_PASSWORD`、`MONETSU_SIGNING_ALIAS`（既定値：`monetcarlos`）を指定します。アプリとプラグインには同じ署名証明書を使用する必要があります

## コントリビューション

ぜひ [本プロジェクトを Fork](https://github.com/monetcarlos2026/MonetSU/fork) し、ご自身のブランチで新機能の追加、既存機能の改善、不具合の修正、端末への対応、ドキュメントや翻訳の改善にご協力ください。変更とテストが完了したら、変更内容とテスト結果を添えて公式リポジトリに [Pull Request（PR）を送信](https://github.com/monetcarlos2026/MonetSU/pulls) してください。一緒に MonetSU をより良いものにしていきましょう

## ソースとライセンス

MonetSU は MonetCarlos が保守しており、ソースコードは [MonetSU 公式 GitHub リポジトリ](https://github.com/monetcarlos2026/MonetSU) で公開されています。ソースコードや APK を再配布する際には適用されるライセンスに従い、配布物に関連する [NOTICE](NOTICE) 内の帰属表示と出典情報を保持してください

本プロジェクトは [RikkaApps/Shizuku](https://github.com/RikkaApps/Shizuku/tree/b844bc491f1790c72328e1a8e5b2349f8978f0ea) を独自に改変したもので、[Shizuku-API](https://github.com/RikkaApps/Shizuku-API/tree/a27f6e4151ba7b39965ca47edb2bf0aeed7102e5) を適応させたバージョンを含みます。インターフェースコンポーネントは Super Monet 2.2.22 に由来し、[AndroidLiquidGlass](https://github.com/Kyant0/AndroidLiquidGlass) のコードを適応させたものを含みます。[NOTICE](NOTICE)、[Apache 2.0 ライセンス](LICENSE)、[API の MIT ライセンス](api/LICENSE) を参照してください

### MonetSU の名称の使用

[Apache-2.0 ライセンス第 6 条](LICENSE) に基づき、MonetSU のプロジェクト名をサードパーティアプリのブランドとして使用する場合、MonetCarlos から別途許可を得る必要があります

- 許可がない場合、サードパーティアプリや派生版は、`MonetSU`、`MonetSU+`、`MonetSU Plus`、`MonetSU Pro` など、混同を招く類似の名称をブランド名、パッケージ名、アプリケーション ID、カスタム権限名の一部として使用してはなりません
- ソースの明示、[NOTICE](NOTICE) の帰属表示の保持、互換性の説明（「MonetSU ベース」「MonetSU 互換」など）のために MonetSU を適切に言及することは許可されています。クライアントは、公開されたインターフェースの規約に従って MonetSU が定義する権限を参照できます

### 派生版と原作者の帰属表示

- フォーク、改変版、マージ版、再パッケージ版では、原作者名 **MonetCarlos** と [MonetSU のオリジナルリポジトリ](https://github.com/monetcarlos2026/MonetSU) を保持する必要があります。プロジェクトの README と関連する配布クレジットに両方を記載し、関連する [NOTICE](NOTICE) の内容を保持してください。派生プロジェクト独自の保守者やリポジトリも記載できます
- 派生版のバージョン番号の最初の数値要素は、MonetSU の公式リポジトリが公開する上限を超えてはなりません。たとえば `46.26.1227` のメジャーバージョンは、最初のドットより前の `46` です。現在の上限は **46** で、`46.x.x` はこの規則に適合しますが、`47.x.x` は上限を超えます。[ビルド時のバージョンチェック](gradle/version-policy.gradle) によってこの規則が適用されます

本リポジトリへの貢献、AI ツールによるマージ、改変、パッケージ化の際には [AGENTS.md](AGENTS.md) に従ってください。ソースコードのライセンス条項については [LICENSE](LICENSE) と [API ライセンス](api/LICENSE) を参照してください
