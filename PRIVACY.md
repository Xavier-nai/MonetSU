# MonetSU 隐私说明 · Privacy Notice

更新日期：2026 年 12 月 27 日 · 适用范围：[MonetSU 官方 46.26.1227 发行版](https://github.com/monetcarlos2026/MonetSU/releases/tag/v46.26.1227) 的公开源码所描述的数据处理行为

[English](#english) · [安全政策](SECURITY.md) · [安全使用建议](docs/security-recommendations.md) · [免责声明](DISCLAIMER.md)

MonetSU 是由 MonetCarlos 维护的开源 Android 授权管理器（应用包名 `com.monetcarlos.monetsu`）。本说明介绍官方版本为提供授权管理、服务启动与本机工具等功能而处理的信息，以及用户可控制的相关设置；不适用于第三方应用、插件或非官方修改版自行实施的数据处理行为

## 一、本机处理的信息及用途

| 信息类别 | 用途与保存方式 |
| --- | --- |
| 应用与授权信息 | 读取设备已安装的应用名称、包名、图标、UID、权限和授权状态，用于应用列表、逐应用授权、冻结、权限管理等。服务端在本机保存授权记录及规则，近期连接和请求时间用于授权诊断 |
| 设备及服务状态 | 读取 Android 版本、运行身份、设备相关信息、无线调试状态、网络连接以及端口等，用于兼容性、启动和诊断 |
| 应用设置与个性化 | 保存语言、主题、底栏布局、启动与保活选项、更新渠道及首页个性化选择。首页性别显示设置可选「未设置」，也可以在设置中修改，相关选择用于本机显示 |
| ADB 配对信息及密钥 | 用于用户授权的本机无线调试与重新连接。应用生成的 ADB 私钥经 Android Keystore 中的加密密钥使用 AES-GCM 加密后保存在本机私有设置中；配对和调试协议会与相应调试服务交换必要的认证信息 |
| 身份验证 | 启用身份保护时使用 Android 系统生物识别或锁屏凭据验证接口，应用处理认证结果，不直接获取或保存原始指纹、人脸模板或锁屏密码 |
| 使用情况访问 | 在用户启用有关调试状态控制并授予使用情况访问权限时，读取前台应用使用事件，用于判断选定应用的运行状态；该功能不是远程行为统计 |
| 无障碍与设备管理 | 查看设备无障碍服务的安装、启用和锁定状态以及设备管理状态，用于本机管理与监控；官方内置无障碍服务声明不获取窗口内容，且不处理无障碍事件内容 |
| 用户选择的文件及操作内容 | 导入插件 ZIP、选择备份或恢复文件、使用终端及系统工具时，处理用户选择的文件、操作命令、运行结果和必要的本机状态。第三方插件或已授权应用的独立行为不属于 MonetSU 自身的数据处理范围 |

相关权限及用途可在 [应用 Manifest](manager/src/main/AndroidManifest.xml)、[服务授权配置](server/src/main/java/com/monetcarlos/monetsu/server/MonetSUConfig.java)、[ADB 密钥管理](manager/src/main/java/com/monetcarlos/monetsu/manager/adb/AdbKey.kt)、[身份验证](manager/src/main/java/com/monetcarlos/monetsu/manager/IdentityProtection.kt) 及 [无障碍服务](manager/src/main/java/com/monetcarlos/monetsu/manager/accessibility/MonetSUAccessibilityService.kt) 中核查。实际可用能力受 Android 版本、厂商系统、已授予权限及服务身份限制

## 二、网络连接及外部服务

- **检查更新**：官方版本默认开启自动检查更新，默认渠道为 GitHub，也可选择 Gitee 或关闭自动检查。应用向所选平台的公开 Releases API 或发行页发起 HTTPS 请求，并在发现新版本时检查对应 APK 资源是否存在；当前安装版本与发行版本在本机比较。请求可能使平台获得正常网络访问所需的 IP 地址、请求时间、请求头等网络信息，不需要使用者向更新服务登录账户。源码见 [UpdateFeed.kt](manager/src/main/java/com/monetcarlos/monetsu/manager/UpdateFeed.kt)
- **本地网络及调试**：使用无线调试、设备上的 ADB 服务或已授权 TCP 连接时，根据相关功能在本地网络进行服务发现、连接与认证，并可能读取网络状态或本机端口。Android 17 及以上版本的本地网络访问还受系统授权控制。本地调试连接与互联网更新请求属于不同用途；请勿在不可信网络暴露调试监听
- **外部链接**：点击 GitHub、Gitee、教程、作者主页或其他应用的链接时，相应浏览器或应用处理访问和后续下载；相关平台依据各自的隐私规则处理访问数据，例如 [GitHub 隐私声明](https://docs.github.com/en/site-policy/privacy-policies/github-general-privacy-statement)。MonetSU 不控制外部平台自身的处理行为
- **遥测与账号**：本次对官方版本公开源码和项目中声明的依赖进行核查，未发现独立的开发者分析统计、广告追踪 SDK 或将应用授权列表、诊断日志自动上传至开发者服务器的实现。核心授权管理不要求注册 MonetSU 账户。此结论针对已审查的官方版本，不代表所有 Android 系统、外部服务、第三方应用或未来版本均无联网或数据处理行为，也不等同于独立的运行时网络流量审计

## 三、诊断日志、备份与分享

- **运行日志**：应用和服务的运行及启动诊断日志用于查看问题，运行日志开关可在设置中关闭。日志显示及启动诊断清理使用 1、3 或 7 天的保留设置，默认 1 天；本机运行缓冲区还受容量、进程生命周期和手动清理影响
- **录制与快照**：用户主动开启录制时在页面可见期间运行，最长 5 分钟或达到容量上限后停止；已保存的本机录制或快照最多 8 份、每份最多 80,000 个字符，超过上限时清除较旧记录，可手动删除
- **闪退记录**：在本机保存最近一次应用崩溃的版本、Android 版本、时间、异常类型和调用栈等诊断信息，代码避免记录可能含用户信息的原始异常消息。用户可查看、导出、分享或清除记录，不会由现有闪退记录功能自动发给开发者
- **备份与恢复**：用户主动选择文件位置导出时，设置备份包含选定的应用设置、个性化选项及已导入的 ADB 插件 ZIP；官方设置备份并不导出 ADB 私钥或服务端逐应用授权数据库。Android 应用清单禁用了系统自动备份；手动导出到云盘或其他应用时，由用户选择的服务处理相关文件
- **分享或导出**：日志、备份和其他文件的保存或分享由用户主动触发，可能经 Android 文件选择器、文件提供器或分享面板传给用户所选的目标。分享前请检查内容并移除账户、密钥、配对码、第三方个人数据和可能敏感的终端输出

依据：[日志设置](manager/src/main/java/com/monetcarlos/monetsu/manager/diagnostics/Diagnostics.kt)、[本机录制](manager/src/main/java/com/monetcarlos/monetsu/manager/diagnostics/ConsoleRecordings.kt)、[闪退记录](manager/src/main/java/com/monetcarlos/monetsu/manager/diagnostics/CrashJournal.kt)、[设置备份](manager/src/main/java/com/monetcarlos/monetsu/manager/tools/SettingsBackup.kt)

## 四、用户选择与数据控制

- 在设置中关闭自动检查更新、运行日志或不需要的启动、后台及调试功能；通过系统设置管理本地网络访问、使用情况访问、无障碍及其他权限
- 在 MonetSU 授权列表中检查或撤销已授予第三方应用的权限，停止服务，并在不需要时删除插件及自动化任务
- 清除日志和本机快照；如不再使用应用，可在撤销授权、停止服务并按需解除设备所有者等影响系统的配置之后，通过系统设置清除应用数据或卸载。服务端授权记录、外部导出的文件、系统备份和第三方软件保存的信息可能位于不同位置，不保证随应用卸载自动删除；请分别通过相应功能和系统设置管理
- 在 Android 的开发者选项中管理或撤销无线调试配对及电脑调试授权；不需要该功能时关闭相关调试开关

## 五、第三方应用与安全反馈

MonetSU 提供经用户授权的接口。第三方应用、脚本、模块及自动化工具可能自行处理数据、执行命令或联网，应由其自身开发者告知实际行为并负责。兼容 MonetSU 不代表获得本项目的背书。授权前三思，并遵循[安全使用建议](docs/security-recommendations.md)

对于隐私相关的普通问题，可通过 [GitHub Issues](https://github.com/monetcarlos2026/MonetSU/issues) 请求维护者提供适当的反馈渠道，不要公开个人信息或敏感日志。涉及安全漏洞时请使用[私密漏洞报告](https://github.com/monetcarlos2026/MonetSU/security/advisories/new)

本说明会随官方软件实际功能与数据处理行为调整，使用新版本时可查看最新版文档。它不构成对适用法律要求、第三方软件行为或设备安全的担保，也不修改项目适用的开源许可证

---

## English

Updated: December 27, 2026. Scope: the data-handling behavior described by the public source of the [official MonetSU 46.26.1227 release](https://github.com/monetcarlos2026/MonetSU/releases/tag/v46.26.1227).

MonetSU is an open-source Android authorization manager maintained by MonetCarlos (package `com.monetcarlos.monetsu`). This notice describes information handled by the official release to provide app authorization, service startup, and on-device tools, along with available user controls. It does not cover the independent data practices of third-party apps, plugins, or unofficial modified builds.

### 1. On-device information and purpose

| Information | Purpose and storage |
| --- | --- |
| Apps and authorization | Installed app names, package names, icons, UIDs, permissions and authorization status support app lists, authorization, freezing and permission management. The service stores authorization records and rules locally; recent connection and request times support diagnostics. |
| Device and service state | Android version, service identity, device information, wireless debugging status, network connectivity and ports support compatibility, startup and diagnostics. |
| Settings and personalization | Language, appearance, navigation, startup/recovery options, update channel and home personalization selections are stored locally. The optional gender display can be set to Not set or changed in settings. |
| ADB pairing and keys | Used for user-authorized on-device debugging and reconnection. The generated ADB private key is encrypted using AES-GCM with an encryption key in Android Keystore and stored in private local settings. Authentication information is exchanged as necessary with the relevant debugging service. |
| Identity verification | When enabled, Android system biometric/device credential interfaces perform verification. The app handles the result, not raw fingerprints, facial templates, or lock-screen passwords. |
| Usage access | When the relevant debugging-state controls are enabled and usage access is granted, foreground app usage events are inspected to determine selected apps' running state. This is not remote behavior tracking. |
| Accessibility and device management | Installed, enabled or locked accessibility-service status and device-management status support on-device management and monitoring. The official built-in accessibility service declares that it cannot retrieve window content and does not process accessibility event contents. |
| User-selected files and operations | Importing plugin ZIPs, selecting backup/restore files, and using terminal or system tools involves processing the selected files, commands, outputs and necessary local state. Independent third-party behavior is outside this notice. |

See the [manifest](manager/src/main/AndroidManifest.xml), [service authorization configuration](server/src/main/java/com/monetcarlos/monetsu/server/MonetSUConfig.java), [ADB key handling](manager/src/main/java/com/monetcarlos/monetsu/manager/adb/AdbKey.kt), [identity verification](manager/src/main/java/com/monetcarlos/monetsu/manager/IdentityProtection.kt), and [accessibility service](manager/src/main/java/com/monetcarlos/monetsu/manager/accessibility/MonetSUAccessibilityService.kt). Actual capabilities depend on Android version, ROM, granted permissions and service identity.

### 2. Network connections and external services

- **Update checks:** enabled by default, using GitHub by default; users can choose Gitee or disable automatic checks. The app makes HTTPS requests to the chosen platform's public Releases API or release pages and checks APK availability when a newer release is found. Version comparison is local. The platform may receive normal network information such as IP address, request time and headers. No user login to the update service is required. See [UpdateFeed.kt](manager/src/main/java/com/monetcarlos/monetsu/manager/UpdateFeed.kt).
- **Local networking and debugging:** wireless debugging, on-device ADB and authorized TCP connections involve local service discovery, connection and authentication, and may inspect network state or local ports. On Android 17 and later, local network access also depends on OS permission. Debugging and Internet update checks serve different purposes. Do not expose debugging listeners on untrusted networks.
- **External links:** clicking GitHub, Gitee, tutorials, author profiles or other-app links lets the chosen browser or app handle the visit and any later downloads. The external services handle access data under their own policies, such as the [GitHub Privacy Statement](https://docs.github.com/en/site-policy/privacy-policies/github-general-privacy-statement). MonetSU does not control those services' own processing.
- **Telemetry and accounts:** the reviewed public source and declared dependencies for this official release did not reveal a separate developer analytics/advertising tracking SDK or an implementation that automatically uploads app authorization lists or diagnostic logs to a developer server. Core authorization management does not require a MonetSU account. This finding is limited to the reviewed official release; it is not a guarantee about Android, external services, third-party software or future releases and is not an independent runtime network-traffic audit.

### 3. Diagnostics, backup and sharing

- **Runtime logs:** app, service and startup diagnostics support troubleshooting. Runtime logging can be disabled. The display and startup-journal pruning use a selectable one-, three-, or seven-day retention setting, defaulting to one day; runtime buffers also depend on capacity, process lifetime and manual clearing.
- **Recordings and snapshots:** user-initiated recording operates while the page is visible, stopping after up to five minutes or on reaching capacity. Local saved recordings or snapshots are limited to eight, with up to 80,000 characters per record; older records are removed beyond the limit, and users can delete records manually.
- **Crash reports:** the most recent app crash report stores diagnostic information locally, such as app version, Android version, time, exception type and stack frames. The code avoids recording raw exception messages that may contain user data. Users can view, export, share or clear the report; the current crash-reporting feature does not automatically send it to the developer.
- **Backup and restore:** a user-initiated export to a selected file includes selected app settings, personalization options and imported ADB plugin ZIPs. The official settings backup does not export the ADB private key or the service-side per-app authorization database. Android automatic application backup is disabled in the manifest. If the user exports to a cloud drive or other app, that selected service handles the file.
- **Sharing and export:** logs, backups and other file exports are initiated by the user and may be sent to destinations chosen through the Android file picker, file provider or share sheet. Inspect and redact account details, keys, pairing codes, third-party personal information, and potentially sensitive terminal outputs before sharing.

Source references: [diagnostics settings](manager/src/main/java/com/monetcarlos/monetsu/manager/diagnostics/Diagnostics.kt), [local recordings](manager/src/main/java/com/monetcarlos/monetsu/manager/diagnostics/ConsoleRecordings.kt), [crash journal](manager/src/main/java/com/monetcarlos/monetsu/manager/diagnostics/CrashJournal.kt), [settings backup](manager/src/main/java/com/monetcarlos/monetsu/manager/tools/SettingsBackup.kt).

### 4. User controls

- Disable automatic update checks, runtime logging and unnecessary startup, background and debugging functionality in settings; manage local network access, usage access, accessibility and other permissions through Android settings.
- Review and revoke third-party authorization in MonetSU, stop the service, and remove unnecessary plugins and automation tasks.
- Clear logs and local snapshots. Before clearing app data or uninstalling, revoke grants, stop the service and remove device-owner or other system-level configuration where applicable. Service-side records, exported files, OS backups and third-party data may reside separately and are not guaranteed to be deleted by uninstalling the app; manage those separately through the relevant feature or system setting.
- Manage or revoke wireless debugging pairings and computer debugging authorizations in Android Developer Options; turn off debugging when no longer needed.

### 5. Third-party software and privacy feedback

MonetSU provides user-authorized interfaces. Third-party apps, scripts, modules and automation tools may independently process information, execute commands or connect to other services. Their own developers are responsible for describing and managing their practices. Compatibility with MonetSU does not imply project endorsement. Review the [Security Recommendations](docs/security-recommendations.md) before granting privileges.

For ordinary privacy questions, use [GitHub Issues](https://github.com/monetcarlos2026/MonetSU/issues) to request an appropriate feedback channel without posting personal information or sensitive logs. Report security vulnerabilities via [private vulnerability reporting](https://github.com/monetcarlos2026/MonetSU/security/advisories/new).

This notice will be updated as official features and data-handling behavior change. Refer to the latest documentation when using a new release. It is not a guarantee of compliance with applicable law, third-party behavior or device security, and does not alter the applicable open-source licenses.
