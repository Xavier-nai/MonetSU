# MonetSU 安全使用建议 · Security Recommendations

[返回项目](../README.md) · [安全政策](../SECURITY.md) · [免责声明](../DISCLAIMER.md) · [English](#english)

MonetSU 管理的是高权限操作。请始终遵循合法授权、最小权限、审慎授权和及时撤销原则；以下是常规安全使用建议，并非某个已确认漏洞的公告

## 一、普通用户使用建议

| 场景 | 建议 |
| --- | --- |
| 下载与更新 | 从 [GitHub Releases](https://github.com/monetcarlos2026/MonetSU/releases) 或 [Gitee Releases](https://gitee.com/monetcarlos/monetsu/releases) 获取最新正式安装包，核对 SHA-256 与原有签名，避免来源不明的修改版 |
| 服务启动方式 | 能使用 ADB / Shell 完成的操作不必使用 Root；已 Root 的设备如不需要 Root 专属权限，可考虑降权启动 |
| 应用授权 | 检查申请应用名称、包名、来源和真实用途，按需选择「仅本次允许」，不要为来源不明的应用提供长期授权 |
| 身份验证 | 需要保护授权和服务控制等敏感操作时，可设置身份验证，并确保设备拥有可用的安全解锁方式 |
| 无线调试与 TCP | 仅连接可信电脑及网络，不向他人泄露配对码、密钥或调试端口，不在公共网络开启持久 ADB TCP 监听；不再需要时关闭调试与服务 |
| 插件与脚本 | 优先选择安全模式，检查模块来源、内容及执行权限，仅运行可信且必要的代码。不要执行来源不明或无法理解的 Shell 命令 |
| 自动化与后台操作 | 仅允许明确需要的任务，谨慎启用后台执行及自动恢复；不再使用时停止服务、移除对应任务和授权 |
| 设备所有者与无障碍 | 授予此类高影响权限前应理解适用条件、影响和解除步骤，不要在未经合法管理授权的设备上操作 |
| 系统管理操作 | 冻结、修改权限、系统设置或删除数据前备份重要内容，确认目标与恢复办法，避免批量执行不确定的操作 |
| 日志与反馈 | 分享前检查并脱敏日志、截图和配置，避免上传账号信息、配对信息、访问令牌、私钥及个人数据 |

## 二、第三方开发者接入建议

- 在用户主动发起操作后请求授权，向用户真实说明用途、必要性与风险，避免重复弹出或诱导授权
- 使用公开 API 检查 Binder 连接和当前授权状态；接到拒绝、撤销、一次性授权到期或断线时及时停止相关操作
- 仅调用实现功能所需的系统能力，不将已经获得的权限无保护地暴露给其他应用、WebView、远程接口或后台任务
- 校验外部输入与调用者身份，不将来自不可信来源的数据直接作为高权限命令执行；不要在日志或外部存储中泄露敏感凭据
- 在隔离且合法授权的测试环境中覆盖授权成功、拒绝、撤销、服务异常停止及不同服务身份的情形，处理不同 Android 版本与设备策略限制
- 兼容 MonetSU 的第三方软件应自行维护其安全性及合规性，遵循 [免责声明](../DISCLAIMER.md) 所说明的独立责任边界

## 三、出现疑似滥用时

1. 立即停止 MonetSU 服务及有关任务，在合适的情况下关闭无线调试、USB 调试、持久 TCP 或断开不可信网络
2. 在授权列表中撤销可疑应用权限，停用可疑插件与自动化任务；按系统提供的正常方式移除不可信应用
3. 检查是否存在异常设置或账户活动，必要时从可信设备修改可能受影响的账户凭据，并使用可信备份进行恢复或向专业人员求助
4. 保存必要的脱敏诊断信息；如疑似问题源自 MonetSU 本身，通过 [私密漏洞报告](https://github.com/monetcarlos2026/MonetSU/security/advisories/new) 联系维护者，不要公开泄露敏感数据或漏洞细节

---

## English

MonetSU manages high-privilege operations. Follow lawful authorization, least privilege, careful consent, and timely revocation. These are general safety recommendations, not an advisory for a particular confirmed vulnerability.

### Recommendations for users

| Scenario | Recommendation |
| --- | --- |
| Downloads and updates | Download the latest stable APK from [GitHub Releases](https://github.com/monetcarlos2026/MonetSU/releases) or [Gitee Releases](https://gitee.com/monetcarlos/monetsu/releases). Verify SHA-256 and the existing signer; avoid untrusted modifications. |
| Service startup | Prefer ADB / Shell when it meets your needs. On rooted devices, consider privilege reduction when Root-only privileges are unnecessary. |
| App authorization | Verify the requesting app's name, package, origin and purpose. Prefer one-time approval when suitable; never grant ongoing authorization to untrusted apps. |
| Identity verification | Enable identity verification when protection for sensitive authorization and service-control actions is needed, and ensure a usable secure device credential. |
| Wireless debugging and TCP | Use trusted computers and networks only. Protect pairing codes, keys and debugging ports; do not expose persistent ADB TCP on public networks. Disable debugging and stop unused services. |
| Plugins and scripts | Prefer Safe mode, review module origin, content and privileges, and run only necessary, trusted code. Do not execute unknown or poorly understood shell commands. |
| Automation and background operations | Enable only clearly needed tasks; use care with background execution and automatic recovery. Stop unused services and remove their tasks and grants. |
| Device owner and accessibility | Understand eligibility, impact and removal procedures before granting high-impact privileges. Never operate on devices without lawful management authorization. |
| System management | Back up important data, verify targets and understand recovery before freezing apps, changing permissions or settings, or deleting data. Avoid uncertain bulk operations. |
| Logs and feedback | Inspect and redact logs, screenshots and configuration before sharing. Remove account information, pairing details, access tokens, private keys and personal data. |

### Recommendations for integrating developers

- Request permission following a user-initiated action, clearly explaining the purpose, necessity and risks. Avoid deceptive or repeated requests.
- Use the public API to check Binder connectivity and current authorization. Stop relevant operations when permission is denied, revoked, expired or disconnected.
- Use only capabilities necessary for the feature. Do not expose granted privileges to other apps, WebViews, remote interfaces or background tasks without adequate protection.
- Validate external inputs and caller identities. Do not execute untrusted data directly as privileged commands or disclose credentials in logs or external storage.
- In an isolated, lawfully authorized test environment, validate successful authorization, denial, revocation, unexpected service termination and different service identities. Handle Android-version and device-policy limits.
- Third-party developers remain responsible for their own product's security and legal compliance; see the independent responsibility boundaries in the [Disclaimer](../DISCLAIMER.en.md).

### In case of suspected misuse

1. Stop the MonetSU service and related tasks promptly. Disable wireless or USB debugging and persistent TCP where appropriate, or disconnect from untrusted networks.
2. Revoke suspicious grants and disable suspicious plugins and automation. Remove untrusted apps through normal system procedures.
3. Review unusual device settings or account activities; when necessary, change potentially affected credentials from a trusted device and restore from known-good backups or seek professional assistance.
4. Preserve necessary redacted diagnostics. If MonetSU itself may be affected, use [private vulnerability reporting](https://github.com/monetcarlos2026/MonetSU/security/advisories/new); do not publicly disclose sensitive data or vulnerability details.
