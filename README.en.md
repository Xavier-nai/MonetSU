<p align="center">
  <img src="manager/src/main/res/drawable-nodpi/ic_launcher.png" alt="MonetSU app icon" width="120" height="120">
</p>

<h1 align="center">MonetSU</h1>

<p align="center">
  <a href="README.md">简体中文</a> | <a href="README.zh-TW.md">繁體中文</a> | <strong>English</strong> | <a href="README.bo.md">བོད་སྐད།</a> | <a href="README.tr.md">Türkçe</a> | <a href="README.ar.md">العربية</a><br>
  <a href="README.id.md">Bahasa Indonesia</a> | <a href="README.ru.md">Русский</a> | <a href="README.ja.md">日本語</a> | <a href="README.ko.md">한국어</a> | <a href="README.ug.md">ئۇيغۇرچە</a> | <a href="README.hi.md">हिन्दी</a>
</p>

<p align="center">
  <strong>Android ADB / Root authorization manager with wireless debugging, computer ADB and Root startup, app authorization, ADB plugins, app freezing, companion tools, automation and terminal utilities, featuring an iOS-inspired real-time Liquid Glass UX design</strong>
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

> **Important safety notice**
>
> Use MonetSU only on devices and in environments that you own or have lawful authorization to operate, and comply with applicable law. ADB / Root privileges, third-party apps, and plugins carry security risks; grant access carefully and back up important data. The project does not endorse unlawful use. Third-party developers and actual actors are independently responsible under applicable law for operations performed by their software after MonetSU authorization. The software is provided under its applicable open-source licenses. Liability that cannot lawfully be excluded is unaffected. See the [Disclaimer and Safety Notice](DISCLAIMER.en.md) · [简体中文](DISCLAIMER.md).
>
> [Security Policy](SECURITY.md) · [Security Recommendations](docs/security-recommendations.md) · [Privacy Notice](PRIVACY.md)

## Overview

This project was developed for **2027**, with ongoing development and maintenance. The first official release, [MonetSU 27.0.0](https://github.com/monetcarlos2026/MonetSU/releases/tag/v27.0.0), was published on **December 21, 2026**. We recommend using the [latest release](https://github.com/monetcarlos2026/MonetSU/releases/latest).

MonetSU is an extensively customized Android authorization manager based on [Shizuku](https://github.com/RikkaApps/Shizuku), with its full source code maintained in an independent GitHub repository. It provides its own authorization interfaces, Shizuku API 13.6 compatibility, and privileged APIs for developers. Its Android package name is `com.monetcarlos.monetsu`.

Once the MonetSU service is started through wireless debugging, computer ADB, or an existing Root environment, authorized third-party apps can use system APIs available to the service's execution identity without obtaining Root themselves. MonetSU supports Android 12 (API 31) and later. Android 17 or later is recommended.

## Core Features and Improvements

### App Authorization and Developer Interfaces

- **Per-app authorization.** Choose Always allow, Allow this time only, or Deny for each request. Filter apps, inspect their authorization status, revoke multiple authorizations, and view recent connections and permission requests in the authorization diagnostics.
- **Client integration.** Apps can use the MonetSU API to check and request permissions, listen for authorization results, and bind user services. Once the service is running, it can deliver a Binder to clients that declare a compatible provider; the clients can then use the service after receiving authorization.
- **Shizuku compatibility plugin.** An optional bundled plugin supports some clients that depend on Shizuku's package name. Install or uninstall it from Settings, with warnings about conflicts with the original Shizuku app.
- **Dhizuku compatibility plugin.** An optional bundled plugin supports some clients that depend on Dhizuku interfaces, with installation, uninstallation, and conflict warnings.
- **Identity verification.** Protect sensitive operations such as app authorization and service controls using fingerprints, supported face authentication, or the device's screen-lock credentials. Screen-lock credentials can be preferred; normal access to the app remains available.

### Service Startup, Recovery and Privilege Reduction

- **Multiple startup methods.** Start through computer ADB, wireless debugging, Root, or an already authorized local TCP connection. Wireless debugging supports automatic port discovery, manual connection-port entry, and automatic startup after the Android pairing code is confirmed.
- **Offline startup without Wi-Fi.** After a successful authorized wireless-debugging startup, prepare offline startup for the current boot session so the service can be stopped and restarted after Wi-Fi is disconnected.
- **ADB TCP mode.** Supports fixed and randomly selected ports, discovery of already authorized local ports, and optional persistent TCP configuration using Root. Existing ADB authorization is required, and this mode is disabled by default. Non-TLS listeners may be accessible over the local network; use them only on trusted networks.
- **Startup after reboot.** Choose from boot broadcasts, Root, wireless debugging, offline-startup preparation, or an authorized TCP connection that remains available. Supported methods depend on the device's system and existing authorization.
- **Automatic recovery and process monitoring.** Perform a limited number of recovery attempts after unexpected service failures or stalls, with service-stop notifications, persistent status notifications, and status refresh on resume. Manual stops and system restrictions are respected.
- **Startup and background settings.** Optionally enable USB debugging at startup when the necessary permission has been granted, request exemption from battery optimization, follow manufacturer-specific autostart guidance, and keep the screen on during startup. Several major device brands are recognized, with manual guidance when the manufacturer's settings entry is unavailable.
- **Huawei compatibility startup.** Intended primarily for Huawei devices that still support Android apps and ADB (not native-only HarmonyOS). It connects only to local ADB services already authorized for MonetSU and does not bypass system security restrictions.
- **Root privilege reduction.** Enable privilege reduction to run the service under the Shell identity after starting it with existing Root access.

### App Management and Extended Tools

- **App firewall.** Provides additional controls for secure device management.
- **App permission manager.** Manage individual or multiple app permissions.
- **Freeze and restore without Root.** With the ADB service running, filter user apps, system apps, and frozen apps, then freeze or restore them individually or in batches. Freezing requires additional confirmation.
- **Independent ADB activation.** Start the independent ADB services of supported apps by package name from MonetSU, and inspect their status or stop them from the authorization screen.
- **Terminal and system logs.** Built-in Shell tools, rish and runtime-file export, live logs, startup diagnostics, keyword search, source and severity filters, recordings, snapshots, export, sharing, and crash logs.
- **ADB plugin management.** Import ZIP packages, inspect scripts and their output, start or stop plugins, and uninstall them. Choose Safe, Custom, or Full access for module permissions, configure Action confirmations, and optionally let manually started modules continue briefly in the background. No WebUI Shell bridge or automatic tasks are provided.
- **Wi-Fi hotspot sharing.** Check Wi-Fi and hotspot concurrency support, Wi-Fi connectivity, and hotspot status, and open Android's hotspot settings. The actual upstream network is selected by Android.
- **Super tools.** Open the installed Super Monet app from the home screen.
- **Automation intents.** Control the MonetSU service through Tasker, MacroDroid, or ADB.
- **Accessibility manager.** Search accessibility services and inspect their status. Enable or disable them through authorized ADB or Root when allowed by system policy, and configure monitoring and recovery after reboot for already authorized services.
- **Device owner management.** Check device owner status and follow removal guidance, with support for the Dhizuku compatibility plugin.

### Interface and Project Structure

- **Liquid Glass interactions.** Uses Super Monet's liquid glass components with redesigned startup guidance and authorization screens. Supports HDR glass highlights and HDR option backgrounds on Android 14 or later with an HDR-capable display.
- **Personalization.** Customize bottom navigation items, choose light mode, dark mode, or the system theme, and optionally hide MonetSU from recent apps.
- **Settings search and consistent interactions.** Find settings by name or description. Search fields and list press feedback follow a consistent visual style. Dialog titles and bottom action buttons remain fixed while the content scrolls independently.
- **Multilingual interface.** Supports 12 interface languages, with automatic system-language selection or manual switching, and right-to-left layouts for Arabic and Uyghur.
- **Modular architecture.** The manager, server and client API are organized into separate modules. The project is primarily written in Kotlin and Java, with C++, C, AIDL, CMake and Shell components. Startup includes connection retries, recovery strategies, and diagnostic records.

## How it works and troubleshooting

### Root startup and privilege reduction

- **Enable:** On a rooted device, open Settings, search for “Drop Root privileges”, enable it (off by default), then stop the service and select Root startup. Approve the request in your Root manager
- **How it works:** The authorized Root starter launches `libmonetsu.so`. Before launching the server, it switches its UID and GID to 2000 (Shell), drops supplementary groups, prevents privilege escalation and checks that no Linux capabilities remain. If the checks fail, startup stops rather than silently running as Root
- **Important:** Normal Root mode uses UID 0; ADB mode already uses UID 2000. Privilege reduction only affects Root startup, does not root your device, and removes Root-only capabilities. SELinux and Android restrictions still apply. If an operation needs Root, Shell mode cannot provide it

### Shizuku and Dhizuku compatibility

- **How it works:** Once the service starts, it delivers an Android Binder to a compatible client Provider (`.monetsu` or `.shizuku`). It checks the calling app's identity; the user authorizes the client in MonetSU before privileged calls are accepted. Authorization is separate from Shizuku
- **Enable and use:** Many Shizuku API clients work through the built-in protocol compatibility. If a client checks for the original package name, install the optional Shizuku compatibility plugin in Settings → Compatibility plugins. Start MonetSU and reopen the client to request authorization. The plugin only supplies package recognition; it is not a second Shizuku server. The original app and its same-package plugin cannot coexist
- **Dhizuku:** Available from 44.26.1224. The optional plugin provides package recognition, but the compatibility service requires MonetSU to already be an Android device/profile owner, the active administrator, and the compatibility service to be enabled. Session-authorized clients can hide, suspend or restore eligible apps only. It is not full Dhizuku API support, does not grant ownership by itself, and does not replace Root or ADB. Read the device-owner removal guidance before configuring ownership; the original Dhizuku and its plugin cannot coexist

### Supported core APIs

The native `MonetSU` API and Shizuku-compatible Binder protocol expose the following capabilities (server API 13, patch 6). See [native API source](api/api/src/main/java/com/monetcarlos/monetsu/MonetSU.java) and the developer integration guide below

| API | Purpose |
| --- | --- |
| `pingBinder()`, `getVersion()`, `getServerPatchVersion()`, `getUid()` | Connection, version and service identity |
| `addBinderReceivedListenerSticky()`, `addBinderDeadListener()` | Connection and disconnection callbacks |
| `checkSelfPermission()`, `requestPermission()`, `shouldShowRequestPermissionRationale()`, `addRequestPermissionResultListener()` | User authorization and result handling |
| `bindUserService()`, `peekUserService()`, `unbindUserService()` | Manage a client UserService |
| `transactRemote()`, `MonetSUBinderWrapper`, `checkRemotePermission()` | Authorized system Binder calls and service permission checks |

The old `newProcess()` endpoint remains for legacy protocol compatibility, but the method is private in the native SDK. Use the public UserService interfaces for new integrations. Receiving a Binder is not permission; check authorization and handle denial, expiry and disconnects. Device policy, service identity and Android version determine which system calls actually work

### Offline startup, boot and recovery

- Offline startup prepares an authorized local helper after successful wireless startup. It can restart the service without Wi-Fi in the same boot session while the helper remains available. It does not bypass initial ADB pairing, and restarting the device or upgrading the app may invalidate it
- Boot startup with wireless debugging or warm-up needs first unlock, Wi-Fi and existing pairing. Root mode needs an existing Root grant. Authenticated TCP boot reconnects only to a previously authorized local listener retained by Android; it does not open a new listener. Traditional non-TLS TCP is optional and may expose an ADB port to the network
- Automatic recovery and process monitoring retry unexpected service failures up to three times. Manual stops pause recovery. Manufacturer background restrictions and system force-stop can prevent recovery

### Common problems

- **Client says service not running:** Check MonetSU's home status, reopen the client and request authorization; install the appropriate compatibility plugin only if needed. Check whether another manager is competing for the same client and whether the client uses a different API
- **Wireless/Root startup fails:** Check Android wireless debugging, pairing, local network access (Android 17+), or the Root manager's approval. If offline startup is unavailable, start once again through authorized wireless debugging; if using a computer, copy the current startup command from MonetSU
- **Authorization dialog absent or operation fails:** Check the app's authorization status, manual-authorization-only mode and service identity. Do not disable system security to force a grant. For recurring failures, use System Logs → startup and recovery diagnostics, and include MonetSU version, Android version, device brand, startup mode and relevant errors when reporting an issue

## Developer Guide: MonetSU Authorization

If you are developing an ADB utility, app manager, or other Android app, you can integrate MonetSU's independent authorization API. **The user first starts the ADB or Root service in MonetSU, then explicitly approves your app's authorization request.** Your app may then use the appropriate APIs within the service's permitted privileges, without launching a separate ADB service.

### 1. Import the API source modules

The client API is in [api/](api) and requires four Android Library modules: `aidl`, `shared`, `api`, and `provider`. This repository does not currently provide verified public Maven dependency coordinates. We recommend pinning a release tag of the source modules for reproducible builds and retaining the [API license](api/LICENSE) and [NOTICE](NOTICE) attribution.

For example, run this from the root of your own Android project to use version 46.26.1227:

```sh
git clone --depth 1 --branch v46.26.1227 https://github.com/monetcarlos2026/MonetSU.git vendor/MonetSU
```

Add the following to your project's Groovy `settings.gradle`, preserving its existing configuration:

```groovy
def monetApi = file('vendor/MonetSU/api')
['aidl', 'shared', 'api', 'provider'].each { name ->
    include(":$name")
    project(":$name").projectDir = new File(monetApi, name)
}
```

In the root `build.gradle`, make sure the Android Library plugin is registered and configure the SDK for these source modules. This example uses MonetSU's AGP 8.11.1, JDK 21, and Android SDK 36:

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

If your project already declares the Android Library plugin, use the AGP version consistent with your app module rather than declaring it twice. Make sure the dependency repositories include `google()` and `mavenCentral()` and that your app module supports Android 12 (API 31) or later. The four module names must match the upstream source dependencies such as `project(':api')`; consistently adjust references if your project already has modules with those names.

In your app module's `build.gradle`, add:

```groovy
dependencies {
    implementation project(':api')
    implementation project(':provider')
}
```

### 2. Declare the permission and dedicated Provider

Merge the following into your app's `AndroidManifest.xml`. This uses MonetSU's dedicated `.monetsu` Provider authority for a single-process client. Do not copy another app's package name or remove Provider access protection.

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

- `moe.shizuku.manager.permission.API_V23` is a client identification marker for the current compatible protocol. Declaring it does not grant ADB or Root privileges; the user still authorizes your app in MonetSU.
- `android.permission.INTERACT_ACROSS_USERS_FULL` protects the Provider. Do not remove it or replace it with a permission available to ordinary apps. Keep `exported="true"` and `multiprocess="false"` so the authorized service can deliver its Binder.
- The `queries` entry is only for detecting whether MonetSU is installed on Android 11 or later. Broad package visibility is unnecessary.
- If you want MonetSU only, without automatic Sui initialization, call `MonetSUProvider.disableAutomaticSuiInitialization()` in the static initialization of your existing `Application` class, before the Provider is created.
- The current built-in cross-process Binder-request helper still uses the `.shizuku` authority, so this native integration example is single-process. Existing Shizuku API clients may keep their protected `.shizuku` Provider for compatibility; do not assume authorization is shared between the two managers.

### 3. Request authorization and handle the result (Java)

Import `com.monetcarlos.monetsu.MonetSU` and register `addBinderReceivedListenerSticky`, `addBinderDeadListener`, and `addRequestPermissionResultListener` for the screen's lifecycle. Wait for the Binder-received callback before enabling the user's Request authorization button. The core logic for a button press is:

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

The registered `OnRequestPermissionResultListener` receives the result. Match the same `requestCode` and continue authorized functionality only when the result is `PackageManager.PERMISSION_GRANTED`. Handle denial, one-time authorization expiring, and Binder disconnects without automatically repeating requests.

The complete [MonetSUAuthorizationActivity.java](docs/developer/MonetSUAuthorizationActivity.java) example includes a request button, Binder listeners, an authorization callback, status display, exception handling, and listener removal during lifecycle cleanup. Copy the example into your own app source, update its Java package and the Activity name in the manifest to match your project, and open that Activity from your app's UI. For debugging, the example reads the service UID only after authorization; it does not execute Shell commands.

### 4. Verify your integration

1. On Android 12 (API 31) or later, install the latest MonetSU and start its service using user-authorized ADB or Root.
2. Install and open your integrated app, wait for the Binder connection, and tap Request authorization. Verify the app name and package in MonetSU's authorization dialog.
3. After granting authorization, the example displays the service UID: typically 2000 for ADB/Shell and 0 for Root. Root startup with privilege reduction may also run as Shell.
4. Test denial, service shutdown, revocation, and service restart. Stop related operations as soon as authorization is unavailable, and do not treat merely receiving a Binder as authorization.
5. When using an authorized API, evaluate availability based on the service identity, system permissions, device policy, and API version. Do not bypass MonetSU's authorization flow or expose high-privilege operations through unprotected public interfaces.

Existing Shizuku clients may use MonetSU's compatibility support. Some clients that depend on Shizuku's original package name may also need the optional Shizuku compatibility plugin. For a new native MonetSU client, use the independent API integration above.

## Usage

1. Install and open MonetSU, then choose a startup method. For computer startup, copy the current device's command from the computer startup screen, enable USB debugging, and run the command on an authorized computer. The installation path may change after an update, so copy the command again after upgrading.
2. To start through wireless debugging, allow notifications and, on Android 17 and later, local network access. Enable Wireless debugging in Android Developer options, select pairing with a pairing code, and enter the code in the MonetSU notification. After pairing, the service can start automatically or you can return home and tap Start.

   When offline startup is enabled, one successful wireless-debugging startup prepares offline startup for the current boot session. After stopping the service and disconnecting Wi-Fi, tap Offline startup on the home screen to restart it. A reboot or MonetSU update may invalidate the preparation; repeat an authorized startup as required by your device. An already authorized TCP connection is an optional alternative.
3. Request access from an app that needs the service, then verify its name and package name before granting authorization. Authorization allows the app to use the service's ADB or Root privileges. Revoking authorization stops the affected app and its remote services, so save your work first.
4. Configure startup after reboot, automatic recovery, and process monitoring in Settings. Wireless preparation requires existing pairing and Wi-Fi after the first unlock. Root and authorized TCP startup require the corresponding authorization or an available connection. Automatic recovery and process monitoring are enabled by default. Manually stopping the service pauses automatic recovery for the current boot session; starting it manually allows recovery again. Use the battery optimization exemption and manufacturer's autostart guidance to manage background restrictions.
5. Super tools opens the installed Super Monet app. If it is not installed, MonetSU requests to open the [Gitee releases page](https://gitee.com/monetcarlos/super-monet-catalog/releases) in the browser so you can choose a version to download.
6. Terminal tools exports `rish` and `rish_monetsu.dex` to a selected folder without overwriting existing files of the same name.
7. Wi-Fi hotspot sharing checks device concurrency support and opens Android's hotspot settings. Android chooses the upstream network. To avoid mobile data charges, turn off mobile data for all SIM cards before enabling the hotspot, and turn off the hotspot if Wi-Fi disconnects.

## Logs

System Logs provides Live, Record, and Saved views. It displays only MonetSU application logs, service logs, and startup and recovery diagnostics. Search by keyword, filter by source or severity (information, warning, or error), refresh, save snapshots, export, share, or clear logs. Choose a retention period of 1, 3, or 7 days. Recording runs only while the page is visible and stops after at most 5 minutes or when the capacity limit is reached. Local snapshots are stored in the app's private directory. Previously recorded logs remain available even when the service is disconnected. The live runtime logs setting can disable the associated recording, while Crash logs lets you view, export, share, or clear the latest app crash report.

## Compatibility

MonetSU preserves the Binder interfaces, serialized types, parameter keys, and client provider conventions needed by Shizuku clients, while maintaining its own authorization records and management tools. Original permission names declared in client manifests are used to identify clients, but accessing the service still requires authorization in MonetSU.

Dhizuku compatibility was added in **MonetSU 44.26.1224** and later versions. The optional Dhizuku compatibility plugin in Settings supports some clients that depend on Dhizuku interfaces.

Super Monet 2.2.23 and later, together with MonetSU 27.0.2 or later, can connect to MonetSU and Shizuku simultaneously and request authorization from each separately. For other clients that only expose a Shizuku interface, running just one service is recommended. Clients may continue to display the original service name. Clients that enforce upstream signature checks or system runtime permissions may still be restricted.

The home screen shows the Android version, the service's execution identity, and the compatible Shizuku API version. Available interface languages are Simplified Chinese, Traditional Chinese, Tibetan (བོད་སྐད།), English, Turkish (Türkçe), Arabic (العربية), Indonesian (Bahasa Indonesia), Russian (Русский), Japanese (日本語), Korean (한국어), Uyghur (ئۇيغۇرچە), and Hindi (हिन्दी). The app can also follow the system language.

## Build

Use JDK 21, Android SDK 36 and 37, Build Tools 36.0.0, NDK 29.0.14206865, and CMake 3.31.6. Set `ANDROID_HOME` or the local `sdk.dir`, then run the following command from the repository root.

```sh
./gradlew :manager:assembleRelease
```

The unsigned APK is located in `manager/build/outputs/apk/release/`. Sign it locally with the Android SDK's apksigner. For a debug build, run `./gradlew :manager:assembleDebug` separately. Both build types share the rish generation path, so build them separately.

To bundle the Shizuku compatibility plugin in a release, provide the environment variables `MONETSU_SIGNING_STORE`, `MONETSU_SIGNING_PASSWORD`, and `MONETSU_SIGNING_ALIAS` (default: `monetcarlos`) before building. The app and plugins must use the same signing certificate.

## Contributing

Everyone is welcome to [fork the project](https://github.com/monetcarlos2026/MonetSU/fork) and add features, refine existing functionality, fix bugs, improve device compatibility, or contribute documentation and translations in their own branch. After making and testing your changes, please [submit a pull request (PR)](https://github.com/monetcarlos2026/MonetSU/pulls) to the official repository and describe the changes and test results. Let’s make MonetSU better together.

## Sources and Licensing

MonetSU is maintained by MonetCarlos, and its source code is published in the [official MonetSU GitHub repository](https://github.com/monetcarlos2026/MonetSU). When redistributing source code or APKs, retain the attribution and source information in [NOTICE](NOTICE) relevant to the distributed material, in accordance with the applicable licenses.

This project is independently modified from [RikkaApps/Shizuku](https://github.com/RikkaApps/Shizuku/tree/b844bc491f1790c72328e1a8e5b2349f8978f0ea) and includes an adapted version of [Shizuku-API](https://github.com/RikkaApps/Shizuku-API/tree/a27f6e4151ba7b39965ca47edb2bf0aeed7102e5). The interface components come from Super Monet 2.2.22 and include adapted [AndroidLiquidGlass](https://github.com/Kyant0/AndroidLiquidGlass) code. See [NOTICE](NOTICE), the [Apache 2.0 license](LICENSE), and the [MIT license for the API](api/LICENSE).

### Use of the MonetSU Name

Under [Section 6 of the Apache-2.0 license](LICENSE), using the MonetSU project name as a third-party app brand requires separate permission from MonetCarlos.

- Without permission, third-party apps and derivative versions must not use `MonetSU`, `MonetSU+`, `MonetSU Plus`, `MonetSU Pro`, or other confusingly similar names as their branding, package names, application IDs, or parts of custom permission names.
- Reasonable references to MonetSU are permitted to identify the source, retain [NOTICE](NOTICE) attribution, or describe compatibility (for example, "Based on MonetSU" or "Compatible with MonetSU"). Clients may reference permissions defined by MonetSU in accordance with its published interface conventions.

### Derivative Versions and Original Author Attribution

- Forks, modified versions, merged versions, and repackaged builds must retain the original author name **MonetCarlos** and the [original MonetSU repository](https://github.com/monetcarlos2026/MonetSU). Retain both in the project's README and applicable distribution credits, together with the relevant [NOTICE](NOTICE) contents. Downstream projects may also credit their own maintainers and repositories.
- The first numeric segment of a derivative version must not exceed the limit published by the official MonetSU repository. For example, in `46.26.1227`, the major version is `46`, the segment before the first dot. The current limit is **46**: `46.x.x` complies with this rule, while `47.x.x` exceeds it. This is enforced by the [build-time version check](gradle/version-policy.gradle).

When contributing to this repository or using AI tools to merge, modify, or package the project, follow [AGENTS.md](AGENTS.md). See [LICENSE](LICENSE) and the [API license](api/LICENSE) for the source code licensing terms.
