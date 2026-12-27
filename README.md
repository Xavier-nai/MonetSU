# MonetSU-美化版

本项目由小鱼冻干基于 MonetCarlos 的 [MonetSU](https://github.com/monetcarlos2026/MonetSU) 修改，使用独立包名 `com.monetsu.bond.liquidglass`。请从[美化版发布页](https://github.com/Xavier-nai/MonetSU/releases/latest)下载。应用内更新也只检查这个仓库。

首页可进入应用授权，或打开 Kesu。设备未安装 Kesu 时，只有确认后才会打开浏览器。插件和终端在「工具」中切换。

## 构建美化版

使用 JDK 21、Android SDK 37.2、Build Tools 37.0.0、NDK 29.0.14206865 和 CMake 3.31.6。设置 ANDROID_HOME 或在 local.properties 中配置 sdk.dir。

如持有 LumaGlass UIKit 0.9.0 的 Maven 压缩包，请解压到仓库根目录的 `local-maven/`，使该目录下包含 `dev/lumaglass/glass/0.9.0/` 和 `dev/lumaglass/uikit/0.9.0/`。Gradle 会自动启用 LumaGlass 底栏、开关和分段选择器。如同时提供 KeSu 的 `dev/lumaglass/glass/0.9.0-kesu.2/` 本地 Maven 组件，底栏会使用 KeSu 的高光、暗边和浅色玻璃。仅有标准版组件时沿用标准版材质。该库由本地提供，未收录在公开仓库中。Android 12 和未提供本地库的构建使用 KeSu 底栏、开关和分段选择器。

运行 `./gradlew :manager:assembleDebug` 或 `./gradlew :manager:assembleRelease`。两种构建共用 rish 输出，请分别运行。APK 位于 `manager/build/outputs/apk/`。

主程序可通过环境变量 `MONETSU_PREVIEW_STORE` 和 `MONETSU_PREVIEW_PASSWORD` 指定本地密钥库和密码，密钥别名为 `monetsu-preview`。如需随发行包附带 Shizuku 和 Dhizuku 兼容插件，将 `MONETSU_SIGNING_STORE`、`MONETSU_SIGNING_PASSWORD` 和 `MONETSU_SIGNING_ALIAS` 指向同一签名。请勿提交密钥。

## 原项目说明

以下是原项目及其 API 的文档。原版包名、签名、下载地址、界面和构建配置仅适用于原项目。

<p align="center">
  <img src="manager/src/main/res/drawable-nodpi/ic_launcher.png" alt="MonetSU 应用图标" width="120" height="120">
</p>

<h1 align="center">MonetSU</h1>

<p align="center">
  <strong>简体中文</strong> | <a href="README.zh-TW.md">繁體中文</a> | <a href="README.en.md">English</a> | <a href="README.bo.md">བོད་སྐད།</a> | <a href="README.tr.md">Türkçe</a> | <a href="README.ar.md">العربية</a><br>
  <a href="README.id.md">Bahasa Indonesia</a> | <a href="README.ru.md">Русский</a> | <a href="README.ja.md">日本語</a> | <a href="README.ko.md">한국어</a> | <a href="README.ug.md">ئۇيغۇرچە</a> | <a href="README.hi.md">हिन्दी</a>
</p>

<p align="center">
  <strong>支持无线调试、电脑 ADB 和 Root 启动，提供应用授权、ADB 插件、应用冻结、超级外置工具、自动化接入和终端工具，采用 iOS 实时液态玻璃（Liquid Glass）UX 设计</strong>
</p>

<p align="center">
  <a href="https://github.com/monetcarlos2026/MonetSU"><img src="https://img.shields.io/static/v1?label=GitHub&amp;message=monetcarlos2026%2FMonetSU&amp;color=1855a5&amp;labelColor=343e50&amp;style=flat" alt="GitHub · monetcarlos2026/MonetSU"></a>
  <a href="LICENSE"><img src="https://img.shields.io/static/v1?label=License&amp;message=Apache-2.0&amp;color=1855a5&amp;labelColor=343e50&amp;style=flat" alt="License · Apache-2.0"></a>
  <a href="https://github.com/monetcarlos2026/MonetSU/releases"><img src="https://img.shields.io/github/downloads/monetcarlos2026/MonetSU/total?color=1855a5&amp;label=GitHub%20Downloads&amp;labelColor=343e50&amp;style=flat" alt="GitHub 累计发行附件下载次数"></a>
  <img src="https://img.shields.io/static/v1?label=Design%20Style&amp;message=Liquid%20Glass&amp;color=1855a5&amp;labelColor=343e50&amp;style=flat" alt="Design Style · Liquid Glass">
</p>

<p align="center">
  <a href="#兼容性"><img src="docs/badges/platform.svg" alt="Platform · Android"></a>
  <a href="#兼容性"><img src="docs/badges/android.svg" alt="最低支持 Android 12（API 31）"></a>
  <a href="#兼容性"><img src="docs/badges/api-level.svg" alt="Android API Level 31 及以上"></a>
  <a href="#兼容性"><img src="docs/badges/shizuku-api.svg" alt="兼容 Shizuku API 13.6"></a>
</p>

<p align="center">
  <a href="https://github.com/monetcarlos2026/MonetSU/releases"><img src="https://img.shields.io/github/v/release/monetcarlos2026/MonetSU?label=GitHub&amp;labelColor=343e50&amp;color=1855a5&amp;style=flat" height="26" alt="GitHub Releases"></a>
  <a href="https://gitee.com/monetcarlos/monetsu/releases"><img src="docs/badges/download-gitee.svg" height="26" alt="Gitee Releases"></a>
</p>

> **重要安全提示**
>
> 请仅在本人拥有或已取得合法授权的设备和环境中使用 MonetSU，遵守适用法律。ADB / Root 权限、第三方应用和插件存在安全风险，请谨慎授权并提前备份重要数据。项目不支持违法用途，第三方通过 MonetSU 获得授权后自行执行的操作由相应主体依法负责，软件按适用开源许可证提供，依法不得免除的责任不受本说明影响。详见 [免责声明与安全使用说明](DISCLAIMER.md) · [English](DISCLAIMER.en.md)
>
> [安全政策](SECURITY.md) · [安全建议](docs/security-recommendations.md) · [隐私说明](PRIVACY.md)

## 项目简介

本项目面向 **2027 年度** 进行开发与持续维护，首个正式发行版本 [MonetSU 27.0.0](https://github.com/monetcarlos2026/MonetSU/releases/tag/v27.0.0) 于 **2026 年 12 月 21 日** 发布，推荐使用 [最新版本](https://github.com/monetcarlos2026/MonetSU/releases/latest)

MonetSU 是基于 [Shizuku](https://github.com/RikkaApps/Shizuku) 深度定制的 Android 授权管理器，以独立 GitHub 仓库维护完整源码。项目提供 MonetSU 授权接口、Shizuku API 13.6 兼容能力和面向开发者的特权 API。应用包名为 `com.monetcarlos.monetsu`

通过无线调试、电脑 ADB 或已有的 Root 环境启动 MonetSU 服务后，获得用户授权的第三方应用可以通过服务调用其运行身份允许的系统 API，无需应用本身取得 Root 权限。MonetSU 支持 Android 12（API 31）及以上版本，推荐在 Android 17 或更新版本上体验

## 核心特性与改进

### 应用授权与开发接口

- **逐应用授权**。根据请求选择「始终允许」「仅本次允许」或「拒绝」。授权页支持应用筛选、状态查看和多选撤销。授权诊断可查看最近连接和授权请求
- **客户端接入**。应用可使用 MonetSU API 检查和申请权限、监听授权结果、绑定用户服务。服务启动后可向已声明兼容 Provider 的客户端交付 Binder，客户端获得对应授权后即可使用服务
- **Shizuku 兼容插件**。提供可选安装的内置插件，适配依赖 Shizuku 包名的部分客户端。设置页可安装、卸载插件，并提示与原版 Shizuku 的安装冲突
- **Dhizuku 兼容插件**。提供可选安装的内置插件，适配依赖 Dhizuku 接口的部分客户端，支持安装、卸载及安装冲突提示
- **身份验证**。可使用指纹、受支持的人脸或锁屏密码保护应用授权、服务控制等敏感操作，并可优先使用锁屏密码，不限制正常打开应用

### 服务启动、恢复与降权

- **多种启动方式**。支持电脑 ADB、无线调试、Root 和已授权本机 TCP 连接。无线调试支持自动发现端口、手动输入连接端口及确认系统配对码后自动启动
- **离线启动与无 Wi-Fi 激活**。通过已授权的无线调试成功启动后，可为本次开机准备离线启动，在断开 Wi-Fi 后停止并重新启动服务
- **ADB TCP 模式**。支持固定端口、随机端口及发现已授权本机端口，并提供可选的 Root 持久 TCP 设置。需要已有 ADB 授权，默认关闭；非 TLS 监听可能被局域网访问，请仅在可信网络使用
- **开机启动**。支持开机广播、Root、无线调试、离线预热以及系统仍保留的已授权 TCP 连接等模式，实际可用方式取决于设备系统和既有授权
- **掉线自动恢复与进程守护**。服务意外停止或卡死时有限重试，支持服务停止通知、常驻服务状态及恢复时刷新状态；尊重手动停止和系统限制
- **启动与保活设置**。提供启动时自动开启 USB 调试（需已授予相应权限）、电池优化豁免、厂商自启动引导及启动时保持屏幕常亮选项。支持识别多个主流品牌，并在厂商入口不可用时提供手动设置引导
- **华为兼容启动**。主要供仍支持 Android 应用及 ADB 的华为设备（非纯血鸿蒙）尝试使用，仅连接本应用已有授权的本机 ADB 服务，不绕过系统安全限制
- **Root 降权启动**。可开启「降权启动」，在使用已有的 Root 权限启动后，让服务以 Shell 身份运行

### 应用管理与扩展工具

- **应用防火墙**。让你的设备管理更安全
- **应用权限管理器**。让你能够自定义管理应用的单个/多个权限
- **免 Root 冻结和恢复**。ADB 服务运行时，可按用户应用、系统应用和冻结状态筛选，单选或批量冻结、恢复应用。冻结前需要二次确认
- **独立 ADB 激活**。可在 MonetSU 内按包名启动已适配应用的独立 ADB 服务，并在授权页查看状态或停止服务
- **终端与系统日志**。内置 Shell 命令工具，支持导出 rish 和运行文件，并提供实时日志、启动诊断、日志搜索、来源与级别筛选、录制、快照、导出、分享及闪退日志
- **ADB 插件管理**。支持 ZIP 导入、查看代码和运行输出、启动、停止及卸载。提供安全、自定义、完全访问三种模块访问模式，可配置 Action 确认和已手动启动模块的短时后台继续运行，不提供 WebUI Shell 桥接或自动任务
- **Wi-Fi 热点共享**。检测设备的 Wi-Fi 与热点并发能力、Wi-Fi 连接及热点状态，并提供系统热点设置入口。实际网络共享由 Android 系统决定
- **超级工具**。首页可打开已安装的超级莫奈
- **自动化 Intent**。支持通过 Tasker、MacroDroid 或 ADB 控制 MonetSU 服务
- **无障碍管理器**。支持搜索、查看服务状态，在系统允许且已获授权时通过 ADB 或 Root 启停无障碍服务，并提供已授权服务的监控及开机恢复选项
- **设备所有者管理**。提供设备所有者状态检查及解除引导，兼容 Dhizuku 特性插件

### 界面与项目结构

- **Liquid Glass 交互**。界面沿用超级莫奈的液态玻璃控件，重做启动引导和授权管理界面。支持 HDR 玻璃高光和 HDR 选项背景。HDR 效果需要 Android 14 或更新版本及支持 HDR 的屏幕
- **个性化设置**。可自定义底栏显示的功能，选择浅色、深色或跟随系统，并可将 MonetSU 从最近任务中隐藏
- **设置搜索与统一交互**。支持根据设置名称和描述快速查找选项，统一搜索栏与列表按压反馈；弹窗标题和底部操作按钮固定，中间内容独立滚动
- **多语言适配**。提供 12 种界面语言，支持跟随系统或手动切换，适配阿拉伯语、维吾尔语等从右向左的界面布局
- **分模块维护**。管理端、服务端和客户端 API 分模块组织。项目以 Kotlin 和 Java 为主，另包含 C++、C、AIDL、CMake 和 Shell。启动流程包含连接重试、恢复策略和可查看的诊断记录

## 工作原理与使用指南

### Root 启动与降权启动

- **启用方式**：已 Root 的设备可在设置中搜索「降权启动」，开启开关（默认关闭），停止当前服务后选择 Root 启动，并在设备的 Root 管理器中确认授权
- **工作原理**：获得 Root 授权后调用 `libmonetsu.so` 启动器，在启动服务前将进程 UID 与 GID 切换为 2000（Shell），清除附加用户组、禁止再次提升权限，并检查是否已移除 Linux capabilities。降权检查失败时中止启动，不会悄悄改为 Root 运行
- **注意事项**：普通 Root 模式为 UID 0，ADB 模式本身为 UID 2000。降权只影响 Root 启动，不会为设备获取 Root，且不再具备 Root 专属能力，仍受 SELinux 与 Android 系统限制。需要 Root 的操作无法在 Shell 模式下完成

### Shizuku 与 Dhizuku 兼容

- **工作原理**：服务启动后，通过兼容的客户端 Provider（`.monetsu` 或 `.shizuku`）交付 Android Binder。服务校验调用应用的身份，经用户在 MonetSU 内授权后才允许特权调用，与 Shizuku 的授权记录相互独立
- **启用方式**：内置协议兼容支持许多 Shizuku API 客户端。如果客户端必须识别原版包名，可在「设置 → 兼容插件」安装可选的 Shizuku 兼容插件，启动 MonetSU 后重新打开客户端申请授权。插件用于包名识别，并非第二个 Shizuku 服务；原版与同包名插件无法同时安装
- **Dhizuku**：自 44.26.1224 起支持部分兼容。可选插件提供包名识别，但兼容服务要求 MonetSU 已成为 Android 设备或资料所有者、管理员处于有效状态且兼容服务已开启。获得本次会话授权的客户端仅可隐藏、暂停或恢复符合条件的应用，并非完整 Dhizuku API，也不会自动取得所有者身份或替代 Root/ADB。配置前请先阅读设备所有者解除引导；原版 Dhizuku 与其插件无法共存

### 支持的核心 API

`MonetSU` 独立 API 与 Shizuku 兼容 Binder 协议提供以下能力（服务端 API 13，补丁版本 6），详见 [API 源码](api/api/src/main/java/com/monetcarlos/monetsu/MonetSU.java) 及下方开发者接入指南

| API | 用途 |
| --- | --- |
| `pingBinder()`、`getVersion()`、`getServerPatchVersion()`、`getUid()` | 查询连接、版本与服务运行身份 |
| `addBinderReceivedListenerSticky()`、`addBinderDeadListener()` | 连接与断线回调 |
| `checkSelfPermission()`、`requestPermission()`、`shouldShowRequestPermissionRationale()`、`addRequestPermissionResultListener()` | 用户授权与结果处理 |
| `bindUserService()`、`peekUserService()`、`unbindUserService()` | 管理客户端 UserService |
| `transactRemote()`、`MonetSUBinderWrapper`、`checkRemotePermission()` | 已授权的系统 Binder 调用及服务权限检查 |

旧版 `newProcess()` 服务端接口保留用于旧协议兼容，但原生 SDK 中该方法为私有，新接入建议使用公开的 UserService 接口。收到 Binder 不等于获得权限，必须检查授权并处理拒绝、到期和断线。实际可用系统调用取决于服务运行身份、设备策略及 Android 版本

### 离线启动、开机自启与恢复

- 无线调试成功启动后可准备已授权的本机离线启动器。本次开机内，只要启动器仍可用，就能在断开 Wi-Fi 后重启服务。首次需要正常 ADB 配对，重启设备或更新应用可能使准备状态失效
- 无线调试自启或预热需要首次解锁、Wi-Fi 和已有配对。Root 自启需要已有 Root 授权。已授权 TCP 自启仅重连系统仍保留的已授权本机端口，不主动开放新端口；传统非 TLS TCP 为可选功能，可能将 ADB 端口暴露于局域网
- 掉线自动恢复与进程守护在服务意外停止时最多重试三次。手动停止会暂停自动恢复，厂商后台限制及系统强行停止仍可能阻止恢复

### 常见问题

- **客户端提示服务未运行**：先检查 MonetSU 首页服务状态，再打开客户端申请授权；仅在需要时安装对应兼容插件。检查是否同时运行其他授权管理器导致客户端连接冲突，以及客户端是否使用其他 API
- **无线或 Root 启动失败**：检查无线调试、配对、本地网络访问权限（Android 17 及以上）或 Root 管理器授权。离线启动不可用时重新通过已授权的无线调试启动一次；使用电脑启动时从 MonetSU 重新复制当前启动命令
- **没有授权弹窗或操作失败**：检查应用授权状态、是否开启仅允许手动授权以及服务运行身份，不要为强行授权而关闭系统安全保护。反复失败时，在「系统日志」查看启动与恢复诊断，反馈 MonetSU 版本、Android 版本、设备品牌、启动方式与相关错误

## 开发者接入 MonetSU 授权

如果你正在开发 ADB 工具、应用管理器等 Android 应用，可以通过 MonetSU 的独立 API 接入授权。**用户先在 MonetSU 中启动 ADB 或 Root 服务，再主动允许你的应用授权请求**，应用即可在服务允许的权限范围内使用相应 API，无需自行启动另一个 ADB 服务

### 1. 导入 API 源码

MonetSU 客户端 API 源码位于 [api/](api)，包含 `aidl`、`shared`、`api` 和 `provider` 四个所需 Android Library 模块。目前本仓库未提供经验证的公开 Maven 依赖坐标，建议使用指定发行标签的源码作为依赖，方便复现构建并保留 [API 许可](api/LICENSE) 和 [NOTICE](NOTICE) 的署名信息

以下以 46.26.1227 为例，在你自己的 Android 项目根目录中执行：

```sh
git clone --depth 1 --branch v46.26.1227 https://github.com/monetcarlos2026/MonetSU.git vendor/MonetSU
```

在项目的 Groovy `settings.gradle` 中加入以下内容（保留现有设置）：

```groovy
def monetApi = file('vendor/MonetSU/api')
['aidl', 'shared', 'api', 'provider'].each { name ->
    include(":$name")
    project(":$name").projectDir = new File(monetApi, name)
}
```

在根目录 `build.gradle` 中确保已注册 Android Library 插件，并为这些独立源码模块设置 SDK。示例以 MonetSU 使用的 AGP 8.11.1、JDK 21 和 Android SDK 36 为准：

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

若项目已声明 Android Library 插件版本，应沿用与应用模块一致的 AGP 版本，而不是重复声明。确保依赖仓库包含 `google()` 和 `mavenCentral()`，应用模块也采用支持 Android 12（API 31）或更高版本的配置。四个模块名需与上游源码中的 `project(':api')` 等依赖保持一致；若现有项目有同名模块，须统一调整引用

在应用模块的 `build.gradle` 中添加：

```groovy
dependencies {
    implementation project(':api')
    implementation project(':provider')
}
```

### 2. 声明权限与独立 Provider

在你的应用 `AndroidManifest.xml` 中合并以下内容。这里使用 MonetSU 的独立 `.monetsu` Provider authority，适合单进程客户端；请不要复制其他应用的包名或移除 Provider 的访问保护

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

- `moe.shizuku.manager.permission.API_V23` 是当前兼容协议的客户端识别标记，声明本身不会授予 ADB 或 Root 权限；授权仍由 MonetSU 在用户确认后处理
- `android.permission.INTERACT_ACROSS_USERS_FULL` 用于保护 Provider，不应改成普通应用可获得的权限或删除；务必保留 `exported="true"` 与 `multiprocess="false"`，由已授权启动的服务传递 Binder
- `queries` 只用于在 Android 11 及以上版本检测 MonetSU 是否安装，不需要声明所有应用的查询权限
- 如需只接入 MonetSU 而不自动连接 Sui，可在现有 `Application` 类的静态初始化阶段、Provider 创建前调用 `MonetSUProvider.disableAutomaticSuiInitialization()`
- 当前上游 Provider 的内建跨进程 Binder 请求辅助方法仍使用 `.shizuku` authority，因此本原生接入示例限定单进程；已有 Shizuku API 客户端可保留其受保护的 `.shizuku` Provider，按兼容方式适配，不能认为两个管理器的授权互通

### 3. 请求授权并处理结果（Java）

导入 `com.monetcarlos.monetsu.MonetSU`，在界面生命周期内注册 `addBinderReceivedListenerSticky`、`addBinderDeadListener` 及 `addRequestPermissionResultListener`。等待 Binder 收到回调后，才允许用户点击“申请授权”。下面是点击按钮时的核心逻辑：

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

申请结果通过注册的 `OnRequestPermissionResultListener` 返回，使用相同的 `requestCode` 匹配请求，只有结果为 `PackageManager.PERMISSION_GRANTED` 才能继续授权后的功能；处理拒绝、一次性授权失效或 Binder 断开，不应自动重复申请

完整的 [MonetSUAuthorizationActivity.java](docs/developer/MonetSUAuthorizationActivity.java) 示例包含一个申请授权按钮、Binder 监听、授权回调、状态显示、异常处理以及生命周期内移除监听器。请将示例放入你自己的应用源码并按项目修改 Java 包名、Manifest 中的 Activity 名称，再从你的应用界面打开该 Activity。示例仅在用户已授权时读取服务 UID 供调试，不执行 Shell 命令

### 4. 接入验证与注意事项

1. 在 Android 12（API 31）或更新版本安装最新 MonetSU，并通过用户授权的 ADB 或 Root 启动服务
2. 安装并打开接入后的应用，等待 Binder 连接，再点选申请授权；确认 MonetSU 弹出的应用名称和包名是否正确
3. 允许授权后示例显示服务 UID，通常 ADB/Shell 模式为 2000，Root 模式为 0；Root 降权启动后也可能以 Shell 身份运行
4. 分别验证用户拒绝、服务停止、用户撤销授权和重启服务后的行为；在授权失效时立即停止相关操作，且不要把接收到 Binder 当作已经授权
5. 使用经过授权的具体 API 时，仍须根据服务运行身份、系统权限、设备策略和 API 版本判断功能是否可用。不要让第三方应用绕过 MonetSU 的授权流程，也不要将高权限操作暴露为未经保护的对外接口

现有 Shizuku 客户端可使用 MonetSU 的兼容支持，依赖 Shizuku 原包名的部分客户端还可能需要安装可选 Shizuku 兼容插件。新开发的 MonetSU 原生客户端建议使用上述独立 API 接入方式

## 使用说明

1. 安装后打开 MonetSU，选择一种启动方式。使用电脑时，在「电脑启动」里复制当前设备的命令，开启 USB 调试并在授权电脑上执行。安装路径可能随升级变化，每次升级后应重新复制
2. 无线启动需先允许通知，在 Android 17 及以上版本还需要允许本地网络访问。在系统开发者选项中开启无线调试，选择使用配对码配对设备，在 MonetSU 通知中输入配对码。配对成功后可自动启动或回到首页点「启动」

   开启「离线启动」后，通过无线调试成功启动一次即可为本次开机准备离线启动。停止服务并断开 Wi-Fi 后，可在首页点「离线启动」重新启动服务。手机重启或更新 MonetSU 后，原离线启动准备可能失效，需根据设备实际状态重新授权启动。已有授权的 TCP 连接可作为可选启动方式
3. 在需要使用服务的应用中发起请求，核对应用名称和包名后再授权。授权将允许应用使用服务的 ADB 或 Root 权限。关闭授权会停止相关应用及其远程服务，请先保存工作
4. 在「设置」中可调整开机启动模式、掉线自动恢复和进程守护。无线预热需已有配对并在首次解锁后连上 Wi-Fi；Root 和已授权 TCP 自启需相应权限或连接仍可用。掉线自动恢复和进程守护默认开启。手动停止会暂停本次开机期间的自动恢复，手动启动服务后可恢复。可通过电池优化豁免和厂商自启动引导管理后台限制
5. 「超级工具」会打开已安装的超级莫奈。没有安装时会请求浏览器打开 [Gitee 发行页](https://gitee.com/monetcarlos/super-monet-catalog/releases)，由用户自行选择版本下载
6. 「终端工具」将 rish 和 rish_monetsu.dex 写入选定的文件夹，不覆盖同名文件
7. 「Wi-Fi 热点共享」可检查设备并发能力并打开系统热点设置。上游网络由 Android 选择，如需避免移动数据费用，请先关闭所有 SIM 卡的移动数据，Wi-Fi 断开后关闭热点

## 日志

「系统日志」提供实时、录制和已保存三个页面，仅显示 MonetSU 应用、服务及启动和恢复诊断日志。支持关键词搜索、来源及信息／警告／错误级别筛选、刷新、保存快照、导出、分享和清除。日志保留期限可选择 1 天、3 天或 7 天；录制仅在页面可见时进行，最长 5 分钟或达到容量上限后停止。本机快照保存在应用私有目录。服务尚未连接时仍可查看已有日志。设置中的「实时运行日志」可关闭相关记录，「闪退日志」可查看、导出、分享或清除最近一次崩溃记录

## 兼容性

MonetSU 保留 Shizuku 客户端所需的 Binder 接口、序列化类型、参数键与客户端 Provider 约定，并在此基础上提供独立的授权记录与管理工具。客户端清单中的原有权限名称用于识别客户端，访问服务仍需在 MonetSU 中获得授权

自 **MonetSU 44.26.1224** 起新增 Dhizuku 兼容支持，可通过设置中的可选 Dhizuku 兼容插件适配部分依赖 Dhizuku 接口的客户端

超级莫奈 2.2.23 起，配合 MonetSU 27.0.2 或更新版本可同时连接 MonetSU 和 Shizuku，并分别申请授权。只提供 Shizuku 接口的其他客户端建议只运行一个服务。客户端可以继续显示原有的服务名称。强制检查上游签名或系统运行时权限的客户端仍可能受限

首页状态卡显示 Android 版本、服务运行身份和兼容的 Shizuku API 版本。界面支持简体中文、繁體中文、བོད་སྐད།（藏语）、English、Türkçe、العربية、Bahasa Indonesia、Русский、日本語、한국어、ئۇيغۇرچە（维吾尔语）和 हिन्दी（印地语），也可跟随系统语言

## 构建

使用 JDK 21、Android SDK 36 和 37、Build Tools 36.0.0、NDK 29.0.14206865 和 CMake 3.31.6。设置 ANDROID_HOME 或本地 sdk.dir 后在仓库根目录运行以下命令

```sh
./gradlew :manager:assembleRelease
```

未签名 APK 位于 `manager/build/outputs/apk/release/`。用 Android SDK 的 apksigner 在本地签名。调试可单独运行 `./gradlew :manager:assembleDebug`。两种构建共享 rish 的生成路径，请分别构建

要在发行包内附带 Shizuku 兼容插件，构建前通过环境变量提供 `MONETSU_SIGNING_STORE`、`MONETSU_SIGNING_PASSWORD` 和 `MONETSU_SIGNING_ALIAS`（默认 `monetcarlos`）。主程序与插件必须使用同一张签名证书

## 参与贡献

欢迎大家 [Fork 本项目](https://github.com/monetcarlos2026/MonetSU/fork)，在自己的分支中新增功能、完善现有功能、修复问题、适配设备或改进文档与翻译。完成修改并进行测试后，欢迎向官方仓库 [提交 Pull Request（PR）](https://github.com/monetcarlos2026/MonetSU/pulls)，说明改动内容和测试结果，一起将 MonetSU 做得更好

## 来源与许可

MonetSU 由 MonetCarlos 维护，源码发布于 [MonetSU 官方 GitHub 仓库](https://github.com/monetcarlos2026/MonetSU)。再分发源码或 APK 时，请按适用许可证保留 [NOTICE](NOTICE) 中与所分发内容有关的署名和来源信息

本项目独立修改自 [RikkaApps/Shizuku](https://github.com/RikkaApps/Shizuku/tree/b844bc491f1790c72328e1a8e5b2349f8978f0ea)，并内含 [Shizuku-API](https://github.com/RikkaApps/Shizuku-API/tree/a27f6e4151ba7b39965ca47edb2bf0aeed7102e5) 的适配版本。界面控件来自超级莫奈 2.2.22，包含 [AndroidLiquidGlass](https://github.com/Kyant0/AndroidLiquidGlass) 的改编代码。详见 [NOTICE](NOTICE)、[Apache 2.0](LICENSE) 和 [API 的 MIT 许可](api/LICENSE)

### MonetSU 名称使用

依据 [Apache-2.0 第 6 条](LICENSE)，使用 MonetSU 项目名称作为第三方应用品牌须另行取得 MonetCarlos 的许可

- 未经许可，第三方应用及衍生版本不得以 `MonetSU` 或 `MonetSU+`、`MonetSU Plus`、`MonetSU Pro` 等易混淆的变体命名，也不得将这些名称用作其包名、应用 ID 或自定义权限名称的组成部分
- 可以合理引用 MonetSU 名称来注明源码来源、保留 [NOTICE](NOTICE) 署名或说明兼容性，例如「基于 MonetSU」或「兼容 MonetSU」。客户端可按公开接口约定引用 MonetSU 已定义的权限名称

### 衍生版本与原作者署名

- Fork、修改版、合并版和重新打包的版本须保留原作者名 **MonetCarlos** 与 [MonetSU 原仓库地址](https://github.com/monetcarlos2026/MonetSU)。请在衍生项目的 README 与适用的分发署名中保留这两项，并随分发保留相关的 [NOTICE](NOTICE) 内容。衍生项目可另列自己的维护者和仓库
- 衍生版的版本号第一段不得超过 MonetSU 官方仓库公布的上限。以 `46.26.1227` 为例，比较的是第一个点前的主版本号 `46`。当前上限为 **46**，`46.x.x` 符合本项规则，`47.x.x` 超过上限。构建时会校验 [版本检查](gradle/version-policy.gradle)

提交到本仓库或使用 AI 工具合并、修改及打包时，请遵循 [AGENTS.md](AGENTS.md)。源码的许可条款见 [LICENSE](LICENSE) 和 [API 许可](api/LICENSE)
