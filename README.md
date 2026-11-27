# NegiLib API

NegiLib API defines UI documents, service lookup, render requests, sessions, and interaction callbacks for Minecraft plugins. It supports Java and Kotlin plugins on Paper 1.20.1 or newer and compatible Purpur and Folia servers. API bytecode targets Java 17. Use JDK 21 or newer to build this repository.

NegiLib API は、Minecraft プラグイン向けに UI ドキュメント、サービス取得、描画要求、セッション、操作コールバックを定義する。Paper 1.20.1 以降と互換性のある Purpur・Folia 上で、Java と Kotlin のプラグインから利用できる。API のバイトコードは Java 17 を対象とする。本リポジトリのビルドには JDK 21 以上を使用する。

## Installation / 導入

Install the NegiLib runtime plugin in the server's `plugins/` directory and declare `depend: [NegiLib]` in the consumer's `plugin.yml`. The runtime provides the API classes and registers `NegiLibService` with Bukkit's ServicesManager. Use the API library as a compile-time dependency. Deploy only the consumer plugin and NegiLib to the server.

サーバーの `plugins/` に NegiLib 本体を配置し、利用側の `plugin.yml` に `depend: [NegiLib]` を指定する。NegiLib 本体が API クラスを提供し、Bukkit の ServicesManager に `NegiLibService` を登録する。API ライブラリはコンパイル時依存とし、サーバーには利用側プラグインと NegiLib 本体を配置する。

### Gradle

```kotlin
repositories {
    mavenCentral()
    maven("https://mituba4154.github.io/NegiLib-API/")
}

dependencies {
    compileOnly("org.mituba01:negilib-api:1.22")
}
```

### Maven

```xml
<repositories>
  <repository>
    <id>negilib-api</id>
    <url>https://mituba4154.github.io/NegiLib-API/</url>
  </repository>
</repositories>
<dependencies>
  <dependency>
    <groupId>org.mituba01</groupId>
    <artifactId>negilib-api</artifactId>
    <version>1.22</version>
    <scope>provided</scope>
  </dependency>
</dependencies>
```

Consumers using Paper or Adventure types also declare their existing Paper API dependency.

Paper や Adventure の型を扱う利用側は、既存の Paper API 依存も指定する。

## Service lookup / サービス取得

Once NegiLib is enabled, look up the service. Pass a `RenderRequest` built from a player, a `UiDocument`, and a `UiSessionListener` to `service.open(request)`.

NegiLib が有効になった後でサービスを取得する。プレイヤー、`UiDocument`、`UiSessionListener` から `RenderRequest` を組み立て、`service.open(request)` に渡すと画面を開ける。

```java
import org.mituba01.negilib.api.NegiLib;
import org.mituba01.negilib.api.NegiLibService;

// In the consumer plugin's onEnable:
NegiLibService service = NegiLib.service(1, 0)
        .orElseThrow(() -> new IllegalStateException("NegiLib API 1.0 is required"));
getLogger().info("NegiLib " + service.implementationVersion());
```

## Versions / バージョン

Maven artifact versions identify releases. The service reports API major and minor versions separately. The first standalone artifact is `1.22`, and its service contract is API `1.0`. Existing releases are kept immutable, and compatible updates preserve existing JVM signatures. Plugins with the existing `1.20` dependency can continue using their existing coordinates and repository.

Maven 成果物のバージョンは配布版を識別する。サービスが示す API のメジャー・マイナーバージョンは別に管理する。最初の独立版は `1.22` で、サービス契約は API `1.0` である。公開済み成果物は固定し、互換更新では既存の JVM シグネチャを維持する。`1.20` を利用中のプラグインは、従来の Maven 座標と取得先を引き続き使用できる。

## Build / ビルド

```bash
mvn clean verify
```

## License / ライセンス

Copyright (C) 2026 mituba4154. LGPL-3.0-only covers the NegiLib API sources and corresponding API classes. The runtime distribution includes these API classes. Runtime implementation and external dependencies retain their respective licenses. The full GNU license terms are in [LICENSE](LICENSE) and [COPYING](COPYING).

著作権は mituba4154（2026年）に帰属する。LGPL-3.0-only は、NegiLib API のソースと対応する API クラスに適用する。NegiLib 本体の配布物にもこの API クラスが含まれる。Runtime の実装と外部依存ライブラリには、それぞれのライセンスが適用される。GNU の正式なライセンス文書は [LICENSE](LICENSE) と [COPYING](COPYING) に収録している。
