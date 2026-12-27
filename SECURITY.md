# MonetSU 安全政策 · Security Policy

[English](#english) · [安全使用建议 / Security Recommendations](docs/security-recommendations.md) · [免责声明 / Disclaimer](DISCLAIMER.md)

## 支持的版本

| 版本范围 | 安全维护 |
| --- | --- |
| [最新正式发行版](https://github.com/monetcarlos2026/MonetSU/releases/latest) | 优先评估安全问题并在适用时提供修复 |
| 先前正式发行版 | 不保证单独回移修复，建议升级到最新正式版本 |
| 测试版、非官方修改版或第三方重新打包版本 | 不属于正式发行版的维护范围 |

旧版本没有单独的长期支持承诺；如发现影响正式版的问题，请注明实际受影响的版本。最新正式版本及其更新记录以官方 Releases 为准

## 安全问题的报告范围

欢迎报告 MonetSU 官方代码、发行版及其随附官方兼容插件中可能造成安全影响的问题，例如授权校验缺陷、非预期的权限提升、未经授权的接口调用或数据访问、敏感信息泄露，以及影响项目的依赖组件安全问题

普通兼容性、界面、性能和功能故障请通过 [GitHub Issues](https://github.com/monetcarlos2026/MonetSU/issues) 反馈；第三方软件自身的行为或漏洞应优先联系其维护者。如果问题涉及 MonetSU 的授权机制或接口安全，也欢迎向本项目报告

## 如何私下报告漏洞

本仓库已开启 GitHub 私密漏洞报告功能。请使用 [Report a vulnerability（报告漏洞）](https://github.com/monetcarlos2026/MonetSU/security/advisories/new) 创建私密报告，而不是在公开 Issue、PR、讨论区或社交平台披露尚未修复的漏洞细节

建议报告包含以下信息：

- MonetSU 版本、安装来源、Android 版本、设备品牌与型号
- 服务运行身份（ADB / Shell、Root 或降权启动）及相关设置
- 受影响的组件或授权流程、实际表现及预期行为
- 在合法授权测试环境中的最小复现步骤、可证实的影响和必要的脱敏日志
- 已知受影响或不受影响的版本，以及可行的临时缓解措施（如有）

请勿提交真实设备的 ADB 配对码、私钥、访问令牌、身份信息或第三方个人数据；请先对截图、日志、附件和复现材料做脱敏处理。研究与测试应仅在本人拥有或已取得明确合法授权的设备和环境中进行，不应进一步访问或影响他人系统

## 处理与协调披露

1. 维护者将根据报告信息、可复现性和实际影响进行评估，必要时请求补充材料
2. 确认为项目安全问题后，优先评估风险范围、缓解措施与修复方案，并进行相应验证
3. 在适当时机通过 [GitHub Security Advisories](https://github.com/monetcarlos2026/MonetSU/security/advisories) 发布受影响版本、修复版本、风险说明及缓解措施；符合条件时可按 GitHub 流程申请 CVE
4. 如有必要，维护者可与报告者协调披露时间并在报告者同意时署名致谢

处理时间取决于信息完整性、问题复杂度与维护资源，不承诺固定响应或修复时限，也不保证每份报告均构成漏洞或获得 CVE；目前不承诺漏洞奖金或其他报酬

公开安全建议与安全公告不同：常规安全使用指引请参阅 [安全使用建议](docs/security-recommendations.md)。安全公告区仅用于实际安全漏洞的协调披露，公告为空不意味着软件不存在任何安全风险

---

## English

### Supported versions

| Version range | Security maintenance |
| --- | --- |
| [Latest stable release](https://github.com/monetcarlos2026/MonetSU/releases/latest) | Prioritized for assessment and fixes where applicable |
| Earlier stable releases | Separate backports are not guaranteed; upgrading is recommended |
| Test builds, unofficial modifications or third-party repackaged builds | Outside the scope of official release maintenance |

There is no separate long-term support commitment for older releases. When reporting a problem affecting an official release, identify the actual affected version. Consult the official Releases page for the current stable release and release notes.

### Scope

Reports of potential security issues in official MonetSU code, releases and bundled official compatibility plugins are welcome. Examples include authorization-validation failures, unintended privilege increases, unauthorized interface calls or data access, sensitive information exposure, and security issues in dependencies that affect the project.

Report ordinary compatibility, UI, performance or functional problems via [GitHub Issues](https://github.com/monetcarlos2026/MonetSU/issues). Contact the responsible third-party maintainer about issues in that party's own software; report any related MonetSU authorization or interface weakness to this project as well.

### Private vulnerability reporting

GitHub private vulnerability reporting is enabled. Use [Report a vulnerability](https://github.com/monetcarlos2026/MonetSU/security/advisories/new) to submit a private report, rather than disclosing unpatched vulnerability details in public issues, PRs, discussions, or social media.

Include where applicable:

- MonetSU version, installation source, Android version, device brand and model
- Service identity (ADB / Shell, Root or reduced-privilege startup) and relevant settings
- Affected component or authorization flow, observed and expected behavior
- Minimal reproduction in a lawfully authorized test environment, evidenced impact, and necessary redacted logs
- Known affected or unaffected versions and temporary mitigations, if any

Do not include real device ADB pairing codes, private keys, access tokens, identifying information or third-party personal data. Redact screenshots, logs, attachments and reproduction materials. Research and test only on devices and environments you own or are expressly and lawfully authorized to use; do not access or affect other people's systems.

### Handling and coordinated disclosure

1. Maintainers assess the report according to its evidence, reproducibility and actual impact and may request further information.
2. If confirmed as a project security issue, assess risk, mitigation and repair options and verify the relevant fix.
3. When appropriate, publish affected and patched versions, impact and mitigations via [GitHub Security Advisories](https://github.com/monetcarlos2026/MonetSU/security/advisories). Request a CVE through GitHub when eligible.
4. Where appropriate, coordinate disclosure timing with the reporter and credit them with their consent.

Response and remediation times depend on information quality, complexity and maintenance resources. No guaranteed response or fix timeline, CVE assignment, bounty, or other compensation is promised.

For routine safety practices, see the [Security Recommendations](docs/security-recommendations.md). Repository security advisories are reserved for coordinated disclosure of real security vulnerabilities; an empty advisory list does not establish that the software is free of security risks.
