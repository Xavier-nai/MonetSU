<p align="center">
  <img src="manager/src/main/res/drawable-nodpi/ic_launcher.png" alt="MonetSU 앱 아이콘" width="120" height="120">
</p>

<h1 align="center">MonetSU</h1>

<p align="center">
  <a href="README.md">简体中文</a> | <a href="README.zh-TW.md">繁體中文</a> | <a href="README.en.md">English</a> | <a href="README.bo.md">བོད་སྐད།</a> | <a href="README.tr.md">Türkçe</a> | <a href="README.ar.md">العربية</a><br>
  <a href="README.id.md">Bahasa Indonesia</a> | <a href="README.ru.md">Русский</a> | <a href="README.ja.md">日本語</a> | <strong>한국어</strong> | <a href="README.ug.md">ئۇيغۇرچە</a> | <a href="README.hi.md">हिन्दी</a>
</p>

<p align="center">
  <strong>무선 디버깅, PC ADB 및 Root 시작, 앱 권한 부여, ADB 플러그인, 앱 동결, 확장 도구, 자동화 및 터미널 도구를 지원하는 Android ADB / Root 권한 관리자, iOS 스타일의 실시간 Liquid Glass UX 디자인 적용</strong>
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

> **중요한 보안 안내**
>
> MonetSU는 본인이 소유하거나 적법한 권한을 부여받은 기기와 환경에서만 관련 법률을 준수하여 사용하세요. ADB / Root 권한, 타사 앱 및 플러그인에는 보안 위험이 있으므로 권한 부여에 주의하고 중요한 데이터를 백업하세요. 프로젝트는 불법적인 이용을 지지하지 않으며 소프트웨어는 적용되는 오픈 소스 라이선스에 따라 제공됩니다. 법률상 면제할 수 없는 책임은 영향을 받지 않습니다. [면책 조항 및 안전 안내 (English)](DISCLAIMER.en.md) · [简体中文](DISCLAIMER.md).
>
> [보안 정책](SECURITY.md) · [보안 권장 사항](docs/security-recommendations.md) · [개인정보 처리 안내](PRIVACY.md)

## 프로젝트 소개

이 프로젝트는 **2027년**을 목표로 개발되었으며 지속적으로 개발 및 유지보수되고 있습니다. 첫 공식 릴리스인 [MonetSU 27.0.0](https://github.com/monetcarlos2026/MonetSU/releases/tag/v27.0.0)은 **2026년 12월 21일**에 공개되었습니다. [최신 버전](https://github.com/monetcarlos2026/MonetSU/releases/latest) 사용을 권장합니다.

MonetSU는 [Shizuku](https://github.com/RikkaApps/Shizuku)를 기반으로 대폭 수정한 Android 권한 관리자이며, 독립된 GitHub 저장소에서 전체 소스 코드를 관리합니다. 자체 권한 부여 인터페이스, Shizuku API 13.6 호환 기능, 개발자용 특권 API를 제공합니다. Android 패키지 이름은 `com.monetcarlos.monetsu`입니다.

무선 디버깅, PC ADB 또는 기존 Root 환경을 통해 MonetSU 서비스를 시작하면, 사용자가 승인한 서드파티 앱은 자체적으로 Root 권한을 얻을 필요 없이 서비스의 실행 신원에 허용된 시스템 API를 사용할 수 있습니다. MonetSU는 Android 12(API 31) 이상을 지원하며 Android 17 이상에서 사용하는 것을 권장합니다.

## 주요 기능 및 개선 사항

### 앱 권한 부여 및 개발자 인터페이스

- **앱별 권한 부여.** 각 요청에 대해 항상 허용, 이번에만 허용 또는 거부를 선택할 수 있습니다. 앱 필터링, 권한 부여 상태 확인, 여러 권한 일괄 취소, 권한 진단에서 최근 연결 및 권한 요청 확인을 지원합니다.
- **클라이언트 연동.** 앱은 MonetSU API를 사용하여 권한을 확인 및 요청하고, 권한 부여 결과를 수신하며 사용자 서비스에 바인딩할 수 있습니다. 서비스 실행 후 호환 Provider를 선언한 클라이언트에 Binder를 전달할 수 있으며, 클라이언트는 권한 부여를 받은 후 서비스를 이용할 수 있습니다.
- **Shizuku 호환 플러그인.** Shizuku 패키지 이름에 의존하는 일부 클라이언트를 지원하는 선택형 내장 플러그인입니다. 설정에서 설치 및 제거할 수 있으며 원본 Shizuku 앱과의 충돌 시 경고를 표시합니다.
- **Dhizuku 호환 플러그인.** Dhizuku 인터페이스에 의존하는 일부 클라이언트를 지원하는 선택형 내장 플러그인으로, 설치, 제거 및 충돌 경고를 지원합니다.
- **본인 인증.** 지문, 지원되는 얼굴 인증 또는 기기의 화면 잠금 인증 정보를 사용하여 앱 권한 부여 및 서비스 제어와 같은 민감한 작업을 보호합니다. 화면 잠금 인증 정보를 우선적으로 사용할 수 있으며 일반적인 앱 접근은 계속 가능합니다.

### 서비스 시작, 복구 및 권한 축소

- **다양한 시작 방법.** PC ADB, 무선 디버깅, Root 또는 이미 승인된 로컬 TCP 연결을 통해 시작할 수 있습니다. 무선 디버깅은 자동 포트 검색, 연결 포트 직접 입력 및 Android 페어링 코드 확인 후 자동 시작을 지원합니다.
- **Wi-Fi 없는 오프라인 시작.** 승인된 무선 디버깅을 통한 첫 시작에 성공하면 현재 부팅 세션에 사용할 오프라인 시작을 준비하여, Wi-Fi 연결이 끊어진 후에도 서비스를 중지하고 다시 시작할 수 있습니다.
- **ADB TCP 모드.** 고정 포트와 무작위 포트, 이미 승인된 로컬 포트 검색, Root를 이용한 선택적 TCP 지속 설정을 지원합니다. 기존 ADB 승인이 필요하며 기본적으로 비활성화되어 있습니다. TLS를 사용하지 않는 수신 포트는 로컬 네트워크에서 접근할 수 있으므로 신뢰할 수 있는 네트워크에서만 사용하세요.
- **재부팅 후 시작.** 부팅 브로드캐스트, Root, 무선 디버깅, 오프라인 시작 준비 또는 계속 사용 가능한 승인된 TCP 연결 중 선택할 수 있습니다. 지원되는 방법은 기기 시스템 및 기존 승인 상태에 따라 다릅니다.
- **자동 복구 및 프로세스 모니터링.** 서비스가 예기치 않게 종료되거나 응답하지 않는 경우 제한된 횟수로 복구를 시도합니다. 서비스 중지 알림, 지속 상태 알림 및 앱 복귀 시 상태 갱신을 지원하며 수동 중지와 시스템 제한을 준수합니다.
- **시작 및 백그라운드 설정.** 필요한 권한이 부여된 경우 시작 시 USB 디버깅 활성화, 배터리 최적화 예외 요청, 제조사별 자동 시작 안내, 시작 중 화면 켜짐 유지를 선택할 수 있습니다. 여러 주요 제조사 기기를 인식하고 제조사별 설정 화면을 열 수 없으면 수동 설정 방법을 안내합니다.
- **Huawei 호환 시작.** Android 앱과 ADB를 지원하는 Huawei 기기(네이티브 전용 HarmonyOS 제외)를 주 대상으로 합니다. MonetSU에서 이미 승인된 로컬 ADB 서비스에만 연결하며 시스템 보안 제한을 우회하지 않습니다.
- **Root 권한 축소.** 기존 Root 권한으로 서비스를 시작한 후 권한 축소를 활성화하여 Shell 신원으로 서비스를 실행할 수 있습니다.

### 앱 관리 및 확장 도구

- **앱 방화벽.** 기기를 안전하게 관리할 수 있도록 추가 제어 기능을 제공합니다.
- **앱 권한 관리자.** 단일 또는 여러 앱의 권한을 관리할 수 있습니다.
- **Root 없이 동결 및 복원.** ADB 서비스가 실행 중일 때 사용자 앱, 시스템 앱, 동결된 앱을 필터링하고 개별 또는 일괄 동결 및 복원할 수 있습니다. 동결 시 추가 확인이 필요합니다.
- **독립 ADB 활성화.** MonetSU에서 패키지 이름을 기준으로 지원되는 앱의 독립 ADB 서비스를 실행하고, 권한 관리 화면에서 상태를 확인하거나 중지할 수 있습니다.
- **터미널 및 시스템 로그.** 내장 Shell 도구, rish 및 실행 파일 내보내기, 실시간 로그, 시작 진단, 키워드 검색, 출처 및 심각도 필터, 기록, 스냅샷, 내보내기, 공유 및 충돌 로그를 지원합니다.
- **ADB 플러그인 관리.** ZIP 패키지 가져오기, 스크립트와 출력 확인, 플러그인 시작·중지·제거를 지원합니다. 모듈 권한을 안전, 사용자 지정, 전체 접근 중 선택하고 Action 확인을 설정할 수 있으며, 수동으로 시작한 모듈이 잠시 백그라운드에서 계속 실행되도록 선택할 수 있습니다. WebUI Shell 브리지 또는 자동 작업은 제공하지 않습니다.
- **Wi-Fi 핫스팟 공유.** Wi-Fi와 핫스팟 동시 사용 지원 여부, Wi-Fi 연결 및 핫스팟 상태를 확인하고 Android 핫스팟 설정을 엽니다. 실제 업스트림 네트워크는 Android에서 선택합니다.
- **확장 도구.** 홈 화면에서 설치된 Super Monet 앱을 엽니다.
- **자동화 Intent.** Tasker, MacroDroid 또는 ADB를 통해 MonetSU 서비스를 제어할 수 있습니다.
- **접근성 관리자.** 접근성 서비스를 검색하고 상태를 확인합니다. 시스템 정책이 허용할 경우 승인된 ADB 또는 Root를 통해 서비스를 활성화하거나 비활성화하고, 이미 승인된 서비스의 모니터링 및 재부팅 후 복구를 설정할 수 있습니다.
- **기기 소유자 관리.** 기기 소유자 상태를 확인하고 제거 방법을 안내하며 Dhizuku 호환 플러그인도 지원합니다.

### 인터페이스 및 프로젝트 구조

- **Liquid Glass 상호작용.** Super Monet의 리퀴드 글래스 구성 요소를 사용하고 시작 안내 및 권한 부여 화면을 새롭게 디자인했습니다. HDR 디스플레이를 지원하는 Android 14 이상 기기에서 HDR 유리 하이라이트 및 HDR 옵션 배경을 지원합니다.
- **개인화.** 하단 탐색 항목을 사용자 지정하고 라이트 모드, 다크 모드 또는 시스템 테마를 선택할 수 있습니다. 최근 앱 목록에서 MonetSU를 숨기는 것도 선택할 수 있습니다.
- **설정 검색 및 일관된 상호작용.** 이름이나 설명으로 설정 항목을 찾을 수 있습니다. 검색창과 목록 터치 피드백에 일관된 디자인을 적용했습니다. 대화상자의 제목과 하단 작업 버튼은 고정되며 내용은 독립적으로 스크롤됩니다.
- **다국어 인터페이스.** 12개 언어, 시스템 언어 자동 선택 및 수동 전환, 아랍어와 위구르어의 오른쪽에서 왼쪽으로 읽는 레이아웃을 지원합니다.
- **모듈형 구조.** 관리자, 서버 및 클라이언트 API를 독립된 모듈로 구성합니다. 주로 Kotlin과 Java로 작성되었으며 C++, C, AIDL, CMake 및 Shell 구성 요소도 포함합니다. 시작 과정에서 연결 재시도, 복구 전략 및 진단 기록을 제공합니다.

## 작동 원리와 문제 해결

### 루트 권한으로 시작 및 권한 축소

- **활성화 방법:** 루팅된 기기에서 설정을 열고 ‘루트 권한 내려놓기’를 검색하여 활성화하세요(기본값은 꺼짐). 서비스를 중지한 후 ‘루트 권한으로 시작’을 선택하고 루트 관리자에서 권한 요청을 승인하세요.
- **작동 원리:** 루트 권한을 승인받은 시작 실행기가 `libmonetsu.so`를 실행합니다. 서버를 시작하기 전에 UID와 GID를 2000(Shell)으로 전환하고 보조 그룹을 제거하며, 권한 상승을 방지하고 남아 있는 Linux capability가 없는지 확인합니다. 확인에 실패하면 사용자 모르게 루트 권한으로 실행하는 대신 시작을 중단합니다.
- **주의사항:** 일반 루트 모드의 UID는 0이며, ADB 모드는 처음부터 UID 2000을 사용합니다. 권한 축소는 루트 권한으로 시작할 때만 적용되며, 기기를 루팅하는 기능이 아닙니다. 루트 전용 권한은 제거되고 SELinux와 Android의 제한은 계속 적용됩니다. 루트 권한이 필요한 작업은 Shell 모드에서 실행할 수 없습니다.

### Shizuku 및 Dhizuku 호환 기능

- **작동 원리:** 서비스가 시작되면 호환되는 클라이언트 Provider(`.monetsu` 또는 `.shizuku`)에 Android Binder를 전달합니다. 호출하는 앱의 신원을 확인하고, 사용자가 MonetSU에서 클라이언트를 승인한 후에 특권이 필요한 호출을 허용합니다. 권한 승인은 Shizuku와 독립적으로 이루어집니다.
- **활성화 및 사용 방법:** 많은 Shizuku API 클라이언트는 내장된 프로토콜 호환 기능으로 실행할 수 있습니다. 클라이언트가 원본 패키지 이름을 확인하는 경우 ‘설정 → 호환 플러그인’에서 선택 사항인 Shizuku 호환 플러그인을 설치하세요. MonetSU를 시작하고 클라이언트를 다시 열어 권한을 요청합니다. 플러그인은 패키지 인식만 제공하며, 두 번째 Shizuku 서비스가 아닙니다. 원본 앱과 같은 패키지 이름을 사용하는 플러그인은 공존할 수 없습니다.
- **Dhizuku:** 44.26.1224 버전부터 사용할 수 있습니다. 선택 사항인 플러그인은 패키지 인식을 제공하지만, 호환 서비스를 사용하려면 MonetSU가 이미 Android의 기기 또는 프로필 소유자이고 기기 관리자 상태가 활성화되어 있으며 호환 서비스가 켜져 있어야 합니다. 현재 세션에서 권한을 승인받은 클라이언트는 조건에 맞는 앱의 숨기기, 일시중지 또는 복원만 실행할 수 있습니다. 모든 Dhizuku API를 지원하는 것은 아니며 자동으로 소유자 권한을 부여하거나 루트 또는 ADB를 대체하지 않습니다. 소유자를 설정하기 전에 기기 소유자 해제 안내를 읽어 보세요. 원본 Dhizuku와 해당 플러그인은 공존할 수 없습니다.

### 지원하는 핵심 API

독립 `MonetSU` API와 Shizuku 호환 Binder 프로토콜은 다음 기능을 제공합니다(서버 API 13, 패치 버전 6). [독립 API 소스 코드](api/api/src/main/java/com/monetcarlos/monetsu/MonetSU.java) 및 아래의 개발자 연동 가이드를 참조하세요.

| API | 용도 |
| --- | --- |
| `pingBinder()`, `getVersion()`, `getServerPatchVersion()`, `getUid()` | 연결 상태, 버전 및 서비스 실행 주체 확인 |
| `addBinderReceivedListenerSticky()`, `addBinderDeadListener()` | 연결 및 연결 끊김 콜백 |
| `checkSelfPermission()`, `requestPermission()`, `shouldShowRequestPermissionRationale()`, `addRequestPermissionResultListener()` | 사용자 권한 승인 및 결과 처리 |
| `bindUserService()`, `peekUserService()`, `unbindUserService()` | 클라이언트 UserService 관리 |
| `transactRemote()`, `MonetSUBinderWrapper`, `checkRemotePermission()` | 권한이 승인된 시스템 Binder 호출 및 서비스 권한 확인 |

이전 `newProcess()` 엔드포인트는 기존 프로토콜과의 호환성을 위해 유지되지만, 독립 SDK의 해당 메서드는 비공개(private)입니다. 새로운 연동에는 공개 UserService 인터페이스를 사용하세요. Binder를 받는 것만으로는 권한이 부여되지 않으므로 승인 상태를 확인하고 거부, 만료 및 연결 끊김을 처리해야 합니다. 실제로 실행할 수 있는 시스템 호출은 기기 정책, 서비스 실행 주체 및 Android 버전에 따라 달라집니다.

### 오프라인 시작, 부팅 시 시작 및 복구

- 오프라인 시작은 무선 시작에 성공한 후 승인된 로컬 시작 도우미를 준비합니다. 도우미를 사용할 수 있는 동안에는 같은 부팅 세션에서 Wi-Fi 없이 서비스를 다시 시작할 수 있습니다. 처음 ADB 페어링하는 절차를 우회하지 않으며, 기기를 재부팅하거나 앱을 업데이트하면 사용할 수 없게 될 수 있습니다.
- 부팅 시 무선 디버깅 또는 사전 준비를 사용하려면 첫 잠금 해제, Wi-Fi 및 기존 페어링이 필요합니다. 루트 모드에는 기존 루트 권한 승인이 필요합니다. 부팅 시 인증된 TCP 기능은 Android가 활성 상태로 유지한 기존 승인 로컬 리스너에만 다시 연결하며 새 리스너를 열지 않습니다. 기존 비 TLS TCP는 선택 사항으로, ADB 포트가 네트워크에 노출될 수 있습니다.
- 자동 복구 및 프로세스 감시는 예기치 않게 서비스가 중지되면 최대 세 번 다시 시도합니다. 수동으로 중지하면 복구가 일시 정지됩니다. 제조사의 백그라운드 실행 제한과 시스템의 강제 종료로 인해 복구가 불가능할 수 있습니다.

### 자주 발생하는 문제

- **클라이언트에 서비스가 실행 중이 아니라고 표시됨:** MonetSU 홈 화면의 서비스 상태를 확인하고 클라이언트를 다시 열어 권한을 요청하세요. 필요한 경우에만 적절한 호환 플러그인을 설치합니다. 다른 관리자 앱이 같은 클라이언트와 충돌하고 있지 않은지, 클라이언트가 다른 API를 사용하는지도 확인하세요.
- **무선 또는 루트 권한으로 시작하지 못함:** Android의 무선 디버깅, 페어링, 로컬 네트워크 액세스(Android 17 이상) 또는 루트 관리자의 권한 승인을 확인하세요. 오프라인 시작을 사용할 수 없다면 승인된 무선 디버깅을 통해 한 번 다시 시작하세요. PC를 사용할 경우 MonetSU에서 현재 시작 명령을 복사합니다.
- **권한 승인 대화상자가 표시되지 않거나 작업 실패:** 앱의 권한 승인 상태, ‘수동 승인만 허용’ 모드 및 서비스 실행 주체를 확인하세요. 권한을 강제로 승인하기 위해 시스템 보안 기능을 비활성화하지 마세요. 문제가 반복되면 ‘시스템 로그 → 시작 및 복구 진단’을 확인하고, 문제를 보고할 때 MonetSU 버전, Android 버전, 기기 브랜드, 시작 모드 및 관련 오류를 함께 첨부하세요.

## 개발자 가이드: MonetSU 권한 부여 연동

ADB 유틸리티, 앱 관리자 또는 기타 Android 앱을 개발할 때 MonetSU의 독립된 권한 부여 API를 연동할 수 있습니다. **사용자는 먼저 MonetSU에서 ADB 또는 Root 서비스를 시작한 다음 개발자의 앱이 요청하는 권한을 명시적으로 승인합니다.** 그러면 앱은 별도의 ADB 서비스를 시작하지 않고도 서비스에 허용된 권한 범위 안에서 적절한 API를 사용할 수 있습니다.

### 1. API 소스 모듈 가져오기

클라이언트 API는 [api/](api)에 있으며 `aidl`, `shared`, `api`, `provider`라는 네 개의 Android Library 모듈이 필요합니다. 현재 이 저장소에는 검증된 공개 Maven 의존성 좌표가 없습니다. 빌드 재현성을 위해 소스 모듈의 릴리스 태그를 고정하고 [API 라이선스](api/LICENSE) 및 [NOTICE](NOTICE)의 출처 표기를 유지하는 것을 권장합니다.

예를 들어 46.26.1227 버전을 사용하려면 자신의 Android 프로젝트 루트에서 다음을 실행합니다.

```sh
git clone --depth 1 --branch v46.26.1227 https://github.com/monetcarlos2026/MonetSU.git vendor/MonetSU
```

기존 구성을 유지하면서 프로젝트의 Groovy `settings.gradle`에 다음을 추가합니다.

```groovy
def monetApi = file('vendor/MonetSU/api')
['aidl', 'shared', 'api', 'provider'].each { name ->
    include(":$name")
    project(":$name").projectDir = new File(monetApi, name)
}
```

루트 `build.gradle`에 Android Library 플러그인이 등록되어 있는지 확인하고 해당 소스 모듈의 SDK를 구성합니다. 이 예제는 MonetSU의 AGP 8.11.1, JDK 21, Android SDK 36을 사용합니다.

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

프로젝트에 이미 Android Library 플러그인이 선언되어 있다면 중복 선언하지 말고 앱 모듈과 일치하는 AGP 버전을 사용하세요. 의존성 저장소에 `google()`과 `mavenCentral()`이 포함되어 있고 앱 모듈이 Android 12(API 31) 이상을 지원하는지 확인하세요. 네 모듈의 이름은 `project(':api')` 등 업스트림 소스의 의존성 선언과 일치해야 합니다. 프로젝트에 이미 같은 이름의 모듈이 있다면 참조를 일관되게 조정하세요.

앱 모듈의 `build.gradle`에 다음을 추가합니다.

```groovy
dependencies {
    implementation project(':api')
    implementation project(':provider')
}
```

### 2. 권한 및 전용 Provider 선언

다음 내용을 앱의 `AndroidManifest.xml`에 병합합니다. 단일 프로세스 클라이언트용 MonetSU 전용 `.monetsu` Provider authority를 사용합니다. 다른 앱의 패키지 이름을 복사하거나 Provider 접근 보호를 제거하지 마세요.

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

- `moe.shizuku.manager.permission.API_V23`은 현재 호환 프로토콜에서 클라이언트를 식별하는 표식입니다. 선언만으로 ADB 또는 Root 권한을 얻을 수 없으며, 사용자가 MonetSU에서 앱에 권한을 부여해야 합니다.
- `android.permission.INTERACT_ACROSS_USERS_FULL`은 Provider를 보호합니다. 제거하거나 일반 앱에 허용되는 권한으로 대체하지 마세요. 승인된 서비스가 Binder를 전달할 수 있도록 `exported="true"`와 `multiprocess="false"`를 유지하세요.
- `queries` 항목은 Android 11 이상에서 MonetSU 설치 여부를 감지하기 위한 용도에 한정되며, 광범위한 패키지 가시성은 필요하지 않습니다.
- Sui 자동 초기화 없이 MonetSU만 사용하려면 Provider가 생성되기 전에 기존 `Application` 클래스의 정적 초기화 구문에서 `MonetSUProvider.disableAutomaticSuiInitialization()`을 호출하세요.
- 현재 기본 제공되는 프로세스 간 Binder 요청 도우미는 여전히 `.shizuku` authority를 사용하므로, 이 네이티브 연동 예제는 단일 프로세스용입니다. 기존 Shizuku API 클라이언트는 호환성을 위해 보호된 `.shizuku` Provider를 유지할 수 있습니다. 두 관리자 사이에서 권한 부여가 공유된다고 가정하지 마세요.

### 3. 권한 요청 및 결과 처리(Java)

`com.monetcarlos.monetsu.MonetSU`를 가져오고 화면의 생명주기에 맞춰 `addBinderReceivedListenerSticky`, `addBinderDeadListener`, `addRequestPermissionResultListener`를 등록합니다. Binder 수신 콜백을 기다린 뒤 사용자용 권한 요청 버튼을 활성화하세요. 버튼을 눌렀을 때의 핵심 로직은 다음과 같습니다.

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

등록한 `OnRequestPermissionResultListener`가 결과를 수신합니다. 동일한 `requestCode`인지 확인하고 결과가 `PackageManager.PERMISSION_GRANTED`인 경우에만 권한이 필요한 기능을 계속 실행합니다. 거부, 일회성 권한 만료 및 Binder 연결 해제를 처리하되 요청을 자동으로 반복하지 마세요.

완전한 [MonetSUAuthorizationActivity.java](docs/developer/MonetSUAuthorizationActivity.java) 예제에는 권한 요청 버튼, Binder 리스너, 권한 부여 콜백, 상태 표시, 예외 처리 및 생명주기 종료 시 리스너 제거가 포함됩니다. 예제를 앱 소스에 복사하고 Java 패키지와 매니페스트의 Activity 이름을 자신의 프로젝트에 맞게 변경한 후 앱 UI에서 해당 Activity를 엽니다. 디버깅용으로 권한 부여 이후에만 서비스 UID를 읽으며 Shell 명령은 실행하지 않습니다.

### 4. 연동 검증

1. Android 12(API 31) 이상에서 최신 MonetSU를 설치하고 사용자가 승인한 ADB 또는 Root로 서비스를 시작합니다.
2. 연동한 앱을 설치하고 실행합니다. Binder 연결을 기다린 뒤 권한 요청 버튼을 눌러 MonetSU 권한 부여 대화상자에 표시된 앱 이름과 패키지 이름을 확인합니다.
3. 권한 부여 후 예제에서 서비스 UID를 표시합니다. 일반적으로 ADB/Shell은 2000, Root는 0입니다. 권한 축소를 적용하여 Root로 시작한 서비스도 Shell로 실행될 수 있습니다.
4. 거부, 서비스 중지, 권한 취소 및 서비스 재시작을 테스트하세요. 권한을 사용할 수 없게 되는 즉시 관련 작업을 중단하고 Binder 수신 자체를 권한 부여로 간주하지 마세요.
5. 승인된 API를 사용할 때는 서비스의 실행 신원, 시스템 권한, 기기 정책 및 API 버전을 기준으로 사용 가능 여부를 평가하세요. MonetSU의 권한 부여 절차를 우회하거나 보호되지 않는 공개 인터페이스를 통해 높은 권한의 작업을 노출하지 마세요.

기존 Shizuku 클라이언트는 MonetSU의 호환 기능을 사용할 수 있습니다. 원본 Shizuku 패키지 이름에 의존하는 일부 클라이언트는 선택형 Shizuku 호환 플러그인도 필요할 수 있습니다. 새 MonetSU 네이티브 클라이언트에는 위의 독립 API 연동 방식을 사용하세요.

## 사용 방법

1. MonetSU를 설치하고 열어 시작 방법을 선택합니다. PC에서 시작하려면 PC 시작 화면의 현재 기기용 명령을 복사하고 USB 디버깅을 활성화한 다음 승인된 PC에서 실행합니다. 업데이트 후 설치 경로가 변경될 수 있으므로 업그레이드 후 명령을 다시 복사하세요.
2. 무선 디버깅으로 시작하려면 알림을 허용하고 Android 17 이상에서는 로컬 네트워크 접근 권한도 허용합니다. Android 개발자 옵션에서 무선 디버깅을 켜고 페어링 코드를 사용한 페어링을 선택한 다음 MonetSU 알림에 코드를 입력합니다. 페어링이 완료되면 서비스가 자동으로 시작되거나 홈 화면으로 돌아가 시작 버튼을 누를 수 있습니다.

   오프라인 시작이 활성화되어 있으면 무선 디버깅으로 한 번 성공적으로 시작하는 것으로 현재 부팅 세션의 오프라인 시작이 준비됩니다. 서비스를 중지하고 Wi-Fi 연결을 끊은 후 홈 화면에서 오프라인 시작을 눌러 다시 시작할 수 있습니다. 재부팅하거나 MonetSU를 업데이트하면 준비가 무효화될 수 있으므로 기기의 요구에 따라 승인된 시작을 다시 진행하세요. 이미 승인된 TCP 연결을 선택적인 대체 수단으로 사용할 수도 있습니다.
3. 서비스가 필요한 앱에서 접근 권한을 요청하고, 권한을 부여하기 전에 이름과 패키지 이름을 확인하세요. 권한 부여를 통해 앱이 서비스의 ADB 또는 Root 권한을 사용할 수 있습니다. 권한을 취소하면 해당 앱과 원격 서비스가 중지되므로 먼저 작업 내용을 저장하세요.
4. 설정에서 재부팅 후 시작, 자동 복구 및 프로세스 모니터링을 구성합니다. 무선 시작 준비에는 기존 페어링과 최초 잠금 해제 후 Wi-Fi가 필요합니다. Root 및 승인된 TCP 시작은 각각 해당 승인 또는 사용 가능한 연결이 필요합니다. 자동 복구와 프로세스 모니터링은 기본적으로 활성화됩니다. 수동으로 서비스를 중지하면 현재 부팅 세션의 자동 복구가 일시 중단되며 수동으로 다시 시작하면 복구가 재개됩니다. 배터리 최적화 예외 및 제조사별 자동 시작 안내를 사용하여 백그라운드 제한을 관리하세요.
5. 확장 도구를 누르면 설치된 Super Monet 앱이 열립니다. 설치되어 있지 않으면 MonetSU가 브라우저에서 [Gitee 릴리스 페이지](https://gitee.com/monetcarlos/super-monet-catalog/releases)를 열도록 요청하여 다운로드할 버전을 선택할 수 있습니다.
6. 터미널 도구는 선택한 폴더에 `rish` 및 `rish_monetsu.dex`를 내보내며 같은 이름의 기존 파일을 덮어쓰지 않습니다.
7. Wi-Fi 핫스팟 공유는 기기의 동시 사용 지원 여부를 확인하고 Android 핫스팟 설정을 엽니다. 업스트림 네트워크는 Android에서 선택합니다. 모바일 데이터 요금을 방지하려면 핫스팟을 활성화하기 전에 모든 SIM의 모바일 데이터를 끄고 Wi-Fi 연결이 끊기면 핫스팟도 끄세요.

## 로그

시스템 로그에서는 실시간, 기록 및 저장됨 보기를 제공합니다. MonetSU 앱 로그, 서비스 로그, 시작 및 복구 진단만 표시합니다. 키워드 검색, 출처 또는 심각도(정보, 경고, 오류) 필터링, 새로 고침, 스냅샷 저장, 내보내기, 공유 및 로그 지우기를 지원합니다. 보관 기간은 1일, 3일, 7일 중 선택할 수 있습니다. 기록은 해당 화면이 표시되는 동안에만 실행되며 최대 5분이 지나거나 용량 제한에 도달하면 중지됩니다. 로컬 스냅샷은 앱의 비공개 디렉터리에 저장됩니다. 서비스 연결이 해제되어도 이전에 기록된 로그는 확인할 수 있습니다. 실시간 실행 로그 설정에서 해당 기록을 비활성화할 수 있으며 충돌 로그에서는 최근 앱 충돌 보고서를 확인, 내보내기, 공유 또는 삭제할 수 있습니다.

<a name="compatibility"></a>

## 호환성

MonetSU는 Shizuku 클라이언트에 필요한 Binder 인터페이스, 직렬화 타입, 매개변수 키 및 클라이언트 Provider 규약을 유지하는 동시에 자체 권한 부여 기록 및 관리 도구를 사용합니다. 클라이언트의 매니페스트에 선언된 기존 권한 이름은 클라이언트 식별에 사용되지만, 서비스 접근에는 여전히 MonetSU에서 권한 부여를 받아야 합니다.

**MonetSU 44.26.1224** 버전부터 Dhizuku 호환 기능이 추가되었습니다. 설정의 선택형 Dhizuku 호환 플러그인은 Dhizuku 인터페이스에 의존하는 일부 클라이언트를 지원합니다.

Super Monet 2.2.23 이상과 MonetSU 27.0.2 이상을 함께 사용하면 MonetSU와 Shizuku에 동시에 연결하고 각각 별도로 권한을 요청할 수 있습니다. Shizuku 인터페이스만 제공하는 다른 클라이언트는 서비스 하나만 실행하는 것을 권장합니다. 클라이언트가 원래 서비스 이름을 계속 표시할 수도 있습니다. 업스트림 서명 검사 또는 시스템 런타임 권한을 강제하는 클라이언트에는 여전히 제한이 적용될 수 있습니다.

홈 화면에는 Android 버전, 서비스의 실행 신원 및 호환되는 Shizuku API 버전이 표시됩니다. 인터페이스 지원 언어는 중국어 간체, 중국어 번체, 티베트어(བོད་སྐད།), 영어, 튀르키예어(Türkçe), 아랍어(العربية), 인도네시아어(Bahasa Indonesia), 러시아어(Русский), 일본어(日本語), 한국어(한국어), 위구르어(ئۇيغۇرچە), 힌디어(हिन्दी)입니다. 시스템 언어에 맞추도록 설정할 수도 있습니다.

## 빌드

JDK 21, Android SDK 36 및 37, Build Tools 36.0.0, NDK 29.0.14206865, CMake 3.31.6을 사용하세요. `ANDROID_HOME` 또는 로컬 `sdk.dir`을 설정한 뒤 저장소 루트에서 다음 명령을 실행합니다.

```sh
./gradlew :manager:assembleRelease
```

서명되지 않은 APK는 `manager/build/outputs/apk/release/`에 생성됩니다. Android SDK의 apksigner를 사용해 로컬에서 서명합니다. 디버그 빌드의 경우 `./gradlew :manager:assembleDebug`를 별도로 실행합니다. 두 빌드 유형은 rish 생성 경로를 공유하므로 각각 따로 빌드하세요.

릴리스에 Shizuku 호환 플러그인을 포함하려면 빌드 전에 환경 변수 `MONETSU_SIGNING_STORE`, `MONETSU_SIGNING_PASSWORD`, `MONETSU_SIGNING_ALIAS`(기본값: `monetcarlos`)를 지정하세요. 앱과 플러그인은 동일한 서명 인증서를 사용해야 합니다.

## 기여하기

누구나 [프로젝트를 포크(Fork)](https://github.com/monetcarlos2026/MonetSU/fork) 하여 자신의 브랜치에서 새로운 기능을 추가하고 기존 기능을 개선하거나, 버그 수정, 기기 호환성 개선, 문서 및 번역 개선에 참여할 수 있습니다. 변경 및 테스트를 완료한 뒤 변경 내용과 테스트 결과를 설명하여 공식 저장소에 [Pull Request(PR)를 제출](https://github.com/monetcarlos2026/MonetSU/pulls)해 주세요. 함께 MonetSU를 더 나은 프로젝트로 만들어 갑시다.

## 출처 및 라이선스

MonetSU는 MonetCarlos가 유지보수하고 있으며 소스 코드는 [공식 MonetSU GitHub 저장소](https://github.com/monetcarlos2026/MonetSU)에 공개됩니다. 소스 코드 또는 APK를 재배포할 때는 적용되는 라이선스에 따라 배포 대상에 해당하는 [NOTICE](NOTICE)의 출처 및 저작자 표기를 유지하세요.

이 프로젝트는 [RikkaApps/Shizuku](https://github.com/RikkaApps/Shizuku/tree/b844bc491f1790c72328e1a8e5b2349f8978f0ea)를 독립적으로 수정한 프로젝트이며 조정된 [Shizuku-API](https://github.com/RikkaApps/Shizuku-API/tree/a27f6e4151ba7b39965ca47edb2bf0aeed7102e5) 버전을 포함합니다. 인터페이스 구성 요소는 Super Monet 2.2.22에서 가져왔고 수정된 [AndroidLiquidGlass](https://github.com/Kyant0/AndroidLiquidGlass) 코드도 포함합니다. [NOTICE](NOTICE), [Apache 2.0 라이선스](LICENSE), [API MIT 라이선스](api/LICENSE)를 참고하세요.

### MonetSU 이름 사용

[Apache-2.0 라이선스 제6조](LICENSE)에 따라 MonetSU 프로젝트 이름을 서드파티 앱 브랜드로 사용하려면 MonetCarlos의 별도 허가가 필요합니다.

- 허가 없이는 서드파티 앱과 파생 버전에서 `MonetSU`, `MonetSU+`, `MonetSU Plus`, `MonetSU Pro` 및 기타 혼동하기 쉬운 이름을 브랜드, 패키지 이름, 애플리케이션 ID 또는 사용자 정의 권한 이름의 일부로 사용해서는 안 됩니다.
- 출처를 식별하거나 [NOTICE](NOTICE)의 저작자 표기를 유지하거나 호환성을 설명하기 위한 MonetSU의 합리적인 언급(예: "MonetSU 기반" 또는 "MonetSU 호환")은 허용됩니다. 클라이언트는 공개된 인터페이스 규약에 따라 MonetSU가 정의한 권한을 참조할 수 있습니다.

### 파생 버전 및 원저작자 표기

- 포크, 수정 버전, 병합 버전 및 재패키징된 빌드는 원저작자 이름 **MonetCarlos**와 [원본 MonetSU 저장소](https://github.com/monetcarlos2026/MonetSU)를 유지해야 합니다. 프로젝트 README와 해당 배포 크레디트에 두 정보를 모두 남기고 관련 [NOTICE](NOTICE) 내용을 유지하세요. 다운스트림 프로젝트의 자체 유지보수 담당자와 저장소도 함께 표기할 수 있습니다.
- 파생 버전의 첫 번째 숫자 구간은 공식 MonetSU 저장소에서 공개한 상한을 초과해서는 안 됩니다. 예를 들어 `46.26.1227`의 메이저 버전은 첫 번째 점 앞의 `46`입니다. 현재 상한은 **46**으로, `46.x.x`는 규칙을 준수하지만 `47.x.x`는 상한을 초과합니다. 이 규칙은 [빌드 시 버전 검사](gradle/version-policy.gradle)에서 적용됩니다.

이 저장소에 기여하거나 AI 도구를 사용하여 프로젝트를 병합, 수정 또는 패키징할 때는 [AGENTS.md](AGENTS.md)를 준수하세요. 소스 코드 라이선스 조건은 [LICENSE](LICENSE) 및 [API 라이선스](api/LICENSE)를 참고하세요.
