<p align="center">
  <img src="manager/src/main/res/drawable-nodpi/ic_launcher.png" alt="MonetSU app icon" width="120" height="120">
</p>

<h1 align="center">MonetSU</h1>

<p align="center">
  <a href="README.md">简体中文</a> | <a href="README.zh-TW.md">繁體中文</a> | <a href="README.en.md">English</a> | <a href="README.bo.md">བོད་སྐད།</a> | <a href="README.tr.md">Türkçe</a> | <a href="README.ar.md">العربية</a><br>
  <strong>Bahasa Indonesia</strong> | <a href="README.ru.md">Русский</a> | <a href="README.ja.md">日本語</a> | <a href="README.ko.md">한국어</a> | <a href="README.ug.md">ئۇيغۇرچە</a> | <a href="README.hi.md">हिन्दी</a>
</p>

<p align="center">
  <strong>Pengelola otorisasi ADB / Root untuk Android dengan dukungan mulai melalui debugging nirkabel, ADB komputer, dan Root, otorisasi aplikasi, plugin ADB, pembekuan aplikasi, alat pendamping, otomatisasi, dan utilitas terminal, dengan desain UX Liquid Glass real-time bergaya iOS</strong>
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

> **Pemberitahuan keamanan penting**
>
> Gunakan MonetSU hanya pada perangkat dan lingkungan yang Anda miliki atau yang telah diizinkan secara sah, serta patuhi hukum yang berlaku. Hak akses ADB / Root, aplikasi pihak ketiga, dan plugin memiliki risiko keamanan; berikan izin secara hati-hati dan cadangkan data penting. Proyek tidak mendukung penggunaan ilegal; perangkat lunak disediakan berdasarkan lisensi sumber terbuka yang berlaku. Tanggung jawab yang tidak dapat dikecualikan secara hukum tetap berlaku. [Penafian dan Pemberitahuan Keselamatan (English)](DISCLAIMER.en.md) · [简体中文](DISCLAIMER.md).
>
> [Kebijakan Keamanan](SECURITY.md) · [Rekomendasi Keamanan](docs/security-recommendations.md) · [Pemberitahuan Privasi](PRIVACY.md)

## Gambaran Umum

Proyek ini dikembangkan untuk **tahun 2027** dan terus dikembangkan serta dipelihara. Rilis resmi pertama, [MonetSU 27.0.0](https://github.com/monetcarlos2026/MonetSU/releases/tag/v27.0.0), diterbitkan pada **21 Desember 2026**. Kami menyarankan penggunaan [rilis terbaru](https://github.com/monetcarlos2026/MonetSU/releases/latest).

MonetSU adalah pengelola otorisasi Android yang dimodifikasi secara luas berdasarkan [Shizuku](https://github.com/RikkaApps/Shizuku), dengan kode sumber lengkap yang dipelihara dalam repositori GitHub tersendiri. MonetSU menyediakan antarmuka otorisasinya sendiri, kompatibilitas Shizuku API 13.6, dan API berhak istimewa untuk pengembang. Nama paket Android-nya adalah `com.monetcarlos.monetsu`.

Setelah layanan MonetSU dimulai melalui debugging nirkabel, ADB komputer, atau lingkungan Root yang sudah ada, aplikasi pihak ketiga yang telah diberi otorisasi dapat menggunakan API sistem yang tersedia bagi identitas eksekusi layanan tanpa harus memperoleh Root sendiri. MonetSU mendukung Android 12 (API 31) dan versi yang lebih baru. Android 17 atau versi yang lebih baru disarankan.

## Fitur Utama dan Peningkatan

### Otorisasi Aplikasi dan Antarmuka Pengembang

- **Otorisasi per aplikasi.** Pilih Selalu izinkan, Izinkan hanya kali ini, atau Tolak untuk setiap permintaan. Filter aplikasi, periksa status otorisasinya, cabut beberapa otorisasi sekaligus, serta lihat koneksi dan permintaan izin terbaru dalam diagnostik otorisasi.
- **Integrasi klien.** Aplikasi dapat menggunakan API MonetSU untuk memeriksa dan meminta izin, mendengarkan hasil otorisasi, serta mengikat layanan pengguna. Setelah layanan berjalan, Binder dapat dikirim ke klien yang mendeklarasikan provider yang kompatibel; klien kemudian dapat menggunakan layanan setelah mendapat otorisasi.
- **Plugin kompatibilitas Shizuku.** Plugin bawaan opsional mendukung beberapa klien yang bergantung pada nama paket Shizuku. Pasang atau hapus plugin melalui Pengaturan, dengan peringatan mengenai konflik dengan aplikasi Shizuku asli.
- **Plugin kompatibilitas Dhizuku.** Plugin bawaan opsional mendukung beberapa klien yang bergantung pada antarmuka Dhizuku, dengan dukungan pemasangan, penghapusan, dan peringatan konflik.
- **Verifikasi identitas.** Lindungi tindakan sensitif seperti otorisasi aplikasi dan kontrol layanan menggunakan sidik jari, autentikasi wajah yang didukung, atau kredensial kunci layar perangkat. Kredensial kunci layar dapat diprioritaskan; akses normal ke aplikasi tetap tersedia.

### Memulai Layanan, Pemulihan, dan Pengurangan Hak Istimewa

- **Berbagai metode memulai layanan.** Mulai melalui ADB komputer, debugging nirkabel, Root, atau koneksi TCP lokal yang telah diotorisasi. Debugging nirkabel mendukung penemuan port otomatis, pemasukan port koneksi secara manual, dan mulai otomatis setelah kode penyandingan Android dikonfirmasi.
- **Mulai secara luring tanpa Wi-Fi.** Setelah berhasil memulai layanan melalui debugging nirkabel yang sah, siapkan pemulaian luring untuk sesi boot saat ini agar layanan dapat dihentikan dan dimulai kembali setelah Wi-Fi terputus.
- **Mode ADB TCP.** Mendukung port tetap maupun acak, penemuan port lokal yang telah diotorisasi, serta konfigurasi TCP persisten opsional menggunakan Root. Otorisasi ADB yang sudah ada diperlukan dan mode ini dinonaktifkan secara bawaan. Listener non-TLS mungkin dapat diakses melalui jaringan lokal; gunakan hanya pada jaringan tepercaya.
- **Mulai setelah reboot.** Pilih broadcast saat boot, Root, debugging nirkabel, persiapan pemulaian luring, atau koneksi TCP terotorisasi yang tetap tersedia. Metode yang didukung bergantung pada sistem perangkat dan otorisasi yang sudah ada.
- **Pemulihan otomatis dan pemantauan proses.** Lakukan sejumlah percobaan pemulihan yang terbatas setelah layanan mengalami kegagalan tak terduga atau macet, dengan notifikasi penghentian layanan, notifikasi status persisten, dan pembaruan status saat aplikasi dibuka kembali. Penghentian manual dan pembatasan sistem tetap dihormati.
- **Pengaturan pemulaian dan latar belakang.** Secara opsional aktifkan debugging USB saat memulai layanan apabila izin yang diperlukan telah diberikan, minta pengecualian dari pengoptimalan baterai, ikuti panduan mulai otomatis khusus produsen, dan pertahankan layar tetap menyala selama proses pemulaian. Sejumlah merek perangkat utama dikenali, dengan panduan manual apabila entri pengaturan produsen tidak tersedia.
- **Pemulaian kompatibilitas Huawei.** Ditujukan terutama untuk perangkat Huawei yang masih mendukung aplikasi Android dan ADB (bukan HarmonyOS yang hanya mendukung aplikasi native). Fitur ini hanya terhubung ke layanan ADB lokal yang telah diotorisasi untuk MonetSU dan tidak melewati pembatasan keamanan sistem.
- **Pengurangan hak istimewa Root.** Aktifkan pengurangan hak istimewa agar layanan dijalankan dengan identitas Shell setelah dimulai menggunakan akses Root yang sudah tersedia.

### Pengelolaan Aplikasi dan Alat Tambahan

- **Firewall aplikasi.** Menyediakan kontrol tambahan untuk pengelolaan perangkat yang aman.
- **Pengelola izin aplikasi.** Kelola izin aplikasi satu per satu atau sekaligus pada beberapa aplikasi.
- **Bekukan dan pulihkan tanpa Root.** Saat layanan ADB berjalan, filter aplikasi pengguna, aplikasi sistem, dan aplikasi yang dibekukan, lalu bekukan atau pulihkan secara individual maupun sekaligus. Pembekuan memerlukan konfirmasi tambahan.
- **Aktivasi ADB independen.** Mulai layanan ADB independen dari aplikasi yang didukung berdasarkan nama paket melalui MonetSU, serta periksa statusnya atau hentikan layanan tersebut dari layar otorisasi.
- **Terminal dan log sistem.** Alat Shell bawaan, ekspor rish dan berkas runtime, log langsung, diagnostik pemulaian, pencarian kata kunci, filter sumber dan tingkat keparahan, perekaman, snapshot, ekspor, berbagi, dan log crash.
- **Pengelolaan plugin ADB.** Impor paket ZIP, periksa skrip dan keluarannya, mulai atau hentikan plugin, serta hapus plugin. Pilih Aman, Kustom, atau Akses penuh untuk izin modul, atur konfirmasi Action, dan secara opsional biarkan modul yang dimulai secara manual berjalan sebentar di latar belakang. Tidak ada jembatan Shell WebUI maupun tugas otomatis.
- **Berbagi hotspot Wi-Fi.** Periksa dukungan penggunaan Wi-Fi dan hotspot secara bersamaan, konektivitas Wi-Fi, dan status hotspot, lalu buka pengaturan hotspot Android. Jaringan sumber yang sebenarnya dipilih oleh Android.
- **Alat super.** Buka aplikasi Super Monet yang telah terpasang dari layar beranda.
- **Intent otomatisasi.** Kendalikan layanan MonetSU melalui Tasker, MacroDroid, atau ADB.
- **Pengelola aksesibilitas.** Cari layanan aksesibilitas dan periksa statusnya. Aktifkan atau nonaktifkan melalui ADB atau Root yang sah jika diizinkan oleh kebijakan sistem, serta atur pemantauan dan pemulihan setelah reboot untuk layanan yang telah diotorisasi.
- **Pengelolaan pemilik perangkat.** Periksa status pemilik perangkat dan ikuti panduan penghapusannya, dengan dukungan plugin kompatibilitas Dhizuku.

### Antarmuka dan Struktur Proyek

- **Interaksi Liquid Glass.** Menggunakan komponen liquid glass Super Monet dengan panduan pemulaian dan layar otorisasi yang didesain ulang. Mendukung sorotan kaca HDR dan latar belakang opsi HDR pada Android 14 atau lebih baru dengan layar berkemampuan HDR.
- **Personalisasi.** Sesuaikan item navigasi bawah, pilih mode terang, gelap, atau tema sistem, serta sembunyikan MonetSU dari aplikasi terbaru jika diinginkan.
- **Pencarian pengaturan dan interaksi yang konsisten.** Temukan pengaturan berdasarkan nama atau deskripsi. Kolom pencarian dan umpan balik saat daftar ditekan mengikuti gaya visual yang seragam. Judul dialog dan tombol tindakan di bawah tetap pada tempatnya saat konten digulir secara terpisah.
- **Antarmuka multibahasa.** Mendukung 12 bahasa antarmuka, dengan pemilihan bahasa sistem secara otomatis atau penggantian manual serta tata letak kanan-ke-kiri untuk bahasa Arab dan Uyghur.
- **Arsitektur modular.** Pengelola, server, dan API klien disusun dalam modul terpisah. Proyek ini terutama ditulis dalam Kotlin dan Java, dengan komponen C++, C, AIDL, CMake, dan Shell. Proses pemulaian mencakup percobaan koneksi ulang, strategi pemulihan, dan catatan diagnostik.

## Cara kerja dan pemecahan masalah

### Mulai dengan Root dan pelepasan hak istimewa

- **Cara mengaktifkan:** Pada perangkat yang telah memiliki akses Root, buka Setelan, cari “Lepaskan hak Root”, aktifkan opsi tersebut (nonaktif secara default), lalu hentikan layanan dan pilih “Mulai dengan Root”. Setujui permintaan di pengelola Root perangkat Anda
- **Cara kerja:** Peluncur yang telah memperoleh izin Root menjalankan `libmonetsu.so`. Sebelum menjalankan server, peluncur mengubah UID dan GID proses menjadi 2000 (Shell), menghapus keanggotaan grup tambahan, mencegah peningkatan hak istimewa, dan memeriksa bahwa tidak ada kapabilitas Linux yang tersisa. Jika pemeriksaan gagal, proses mulai layanan dihentikan, bukan diam-diam dijalankan dengan Root
- **Penting:** Mode Root biasa menggunakan UID 0, sedangkan mode ADB sudah menggunakan UID 2000. Pelepasan hak istimewa hanya berlaku saat mulai dengan Root, tidak memberikan akses Root pada perangkat, dan menghilangkan kapabilitas khusus Root. Pembatasan SELinux dan Android tetap berlaku. Operasi yang memerlukan Root tidak dapat dilakukan dalam mode Shell

### Kompatibilitas Shizuku dan Dhizuku

- **Cara kerja:** Setelah layanan berjalan, layanan mengirimkan Android Binder ke Provider klien yang kompatibel (`.monetsu` atau `.shizuku`). Layanan memverifikasi identitas aplikasi pemanggil; panggilan berhak istimewa hanya diterima setelah pengguna mengotorisasi klien di MonetSU. Otorisasi ini terpisah dari Shizuku
- **Aktivasi dan penggunaan:** Banyak klien API Shizuku berfungsi melalui kompatibilitas protokol bawaan. Jika klien memeriksa nama paket asli, pasang plugin kompatibilitas Shizuku opsional di Setelan → Plugin kompatibilitas. Mulai MonetSU, lalu buka kembali klien untuk meminta otorisasi. Plugin hanya menyediakan pengenalan nama paket, bukan server Shizuku kedua. Aplikasi asli dan plugin dengan nama paket yang sama tidak dapat terpasang bersamaan
- **Dhizuku:** Tersedia mulai versi 44.26.1224. Plugin opsional menyediakan pengenalan nama paket, tetapi layanan kompatibilitas mengharuskan MonetSU sudah menjadi pemilik perangkat/profil Android, berstatus administrator aktif, dan layanan kompatibilitas harus diaktifkan. Klien yang diberi izin untuk sesi tersebut hanya dapat menyembunyikan, menangguhkan, atau memulihkan aplikasi yang memenuhi syarat. Fitur ini bukan dukungan API Dhizuku secara penuh, tidak memberikan status pemilik secara otomatis, dan bukan pengganti Root atau ADB. Baca panduan penghapusan status pemilik perangkat sebelum mengonfigurasi kepemilikan; aplikasi Dhizuku asli dan pluginnya tidak dapat terpasang bersamaan

### API inti yang didukung

API native `MonetSU` dan protokol Binder yang kompatibel dengan Shizuku menyediakan kemampuan berikut (API server 13, patch 6). Lihat [kode sumber API native](api/api/src/main/java/com/monetcarlos/monetsu/MonetSU.java) dan panduan integrasi pengembang di bawah ini

| API | Kegunaan |
| --- | --- |
| `pingBinder()`, `getVersion()`, `getServerPatchVersion()`, `getUid()` | Status koneksi, versi, dan identitas layanan |
| `addBinderReceivedListenerSticky()`, `addBinderDeadListener()` | Callback saat koneksi tersambung dan terputus |
| `checkSelfPermission()`, `requestPermission()`, `shouldShowRequestPermissionRationale()`, `addRequestPermissionResultListener()` | Otorisasi oleh pengguna dan penanganan hasilnya |
| `bindUserService()`, `peekUserService()`, `unbindUserService()` | Pengelolaan UserService klien |
| `transactRemote()`, `MonetSUBinderWrapper`, `checkRemotePermission()` | Panggilan Binder sistem yang terotorisasi dan pemeriksaan izin layanan |

Endpoint lama `newProcess()` tetap tersedia untuk kompatibilitas protokol lama, tetapi metodenya bersifat privat dalam SDK native. Untuk integrasi baru, gunakan antarmuka publik UserService. Menerima Binder tidak berarti memperoleh izin; periksa status otorisasi dan tangani penolakan, kedaluwarsa izin, serta koneksi yang terputus. Kebijakan perangkat, identitas layanan, dan versi Android menentukan panggilan sistem mana yang benar-benar dapat digunakan

### Mulai luring, mulai saat boot, dan pemulihan

- Mulai secara luring menyiapkan proses pembantu lokal yang terotorisasi setelah berhasil memulai layanan secara nirkabel. Proses tersebut dapat memulai ulang layanan tanpa Wi-Fi dalam sesi boot yang sama selama masih tersedia. Fitur ini tidak melewati penyandingan ADB awal, dan memulai ulang perangkat atau memperbarui aplikasi dapat membuat persiapan tersebut tidak berlaku
- Mulai saat boot melalui debugging nirkabel atau persiapan awal memerlukan pembukaan kunci pertama, Wi-Fi, dan penyandingan yang sudah ada. Mode Root memerlukan izin Root yang telah diberikan. TCP terotorisasi saat boot hanya menyambungkan kembali ke port lokal yang telah diotorisasi dan masih aktif di Android; fitur ini tidak membuka port baru. TCP tradisional tanpa TLS bersifat opsional dan dapat membuat port ADB dapat diakses dari jaringan
- Pemulihan otomatis dan penjaga proses mencoba memulihkan layanan yang berhenti secara tidak terduga hingga tiga kali. Penghentian manual menjeda pemulihan. Pembatasan aktivitas latar belakang dari produsen serta penghentian paksa oleh sistem dapat menghalangi pemulihan

### Masalah umum

- **Klien melaporkan layanan tidak berjalan:** Periksa status di halaman utama MonetSU, buka ulang klien, lalu minta otorisasi; pasang plugin kompatibilitas terkait hanya bila diperlukan. Periksa apakah pengelola lain bersaing melayani klien yang sama dan apakah klien menggunakan API yang berbeda
- **Gagal mulai secara nirkabel atau dengan Root:** Periksa debugging nirkabel Android, penyandingan, akses jaringan lokal (Android 17 ke atas), atau persetujuan di pengelola Root. Jika mulai luring tidak tersedia, mulai sekali lagi melalui debugging nirkabel yang terotorisasi; apabila menggunakan komputer, salin perintah mulai terbaru dari MonetSU
- **Dialog otorisasi tidak muncul atau operasi gagal:** Periksa status otorisasi aplikasi, mode “Hanya persetujuan manual”, serta identitas layanan. Jangan menonaktifkan keamanan sistem untuk memaksakan pemberian izin. Jika kegagalan terus berulang, gunakan Log sistem → Diagnostik mulai dan pemulihan, lalu sertakan versi MonetSU, versi Android, merek perangkat, cara memulai layanan, dan kesalahan yang relevan saat melaporkan masalah

## Panduan Pengembang: Otorisasi MonetSU

Jika Anda mengembangkan utilitas ADB, pengelola aplikasi, atau aplikasi Android lainnya, Anda dapat mengintegrasikan API otorisasi independen MonetSU. **Pengguna terlebih dahulu memulai layanan ADB atau Root di MonetSU, lalu secara eksplisit menyetujui permintaan otorisasi aplikasi Anda.** Setelah itu, aplikasi Anda dapat menggunakan API yang sesuai dalam batas hak istimewa layanan tanpa memulai layanan ADB terpisah.

### 1. Impor modul kode sumber API

API klien berada di [api/](api) dan membutuhkan empat modul Android Library: `aidl`, `shared`, `api`, dan `provider`. Repositori ini belum menyediakan koordinat dependensi Maven publik yang telah diverifikasi. Kami menyarankan menetapkan tag rilis modul sumber untuk build yang dapat direproduksi serta mempertahankan atribusi [lisensi API](api/LICENSE) dan [NOTICE](NOTICE).

Sebagai contoh, jalankan perintah berikut dari direktori utama proyek Android Anda untuk menggunakan versi 46.26.1227:

```sh
git clone --depth 1 --branch v46.26.1227 https://github.com/monetcarlos2026/MonetSU.git vendor/MonetSU
```

Tambahkan konfigurasi berikut ke `settings.gradle` Groovy proyek Anda tanpa menghapus konfigurasi yang sudah ada:

```groovy
def monetApi = file('vendor/MonetSU/api')
['aidl', 'shared', 'api', 'provider'].each { name ->
    include(":$name")
    project(":$name").projectDir = new File(monetApi, name)
}
```

Di `build.gradle` utama, pastikan plugin Android Library terdaftar dan konfigurasikan SDK untuk modul sumber ini. Contoh ini menggunakan AGP 8.11.1, JDK 21, dan Android SDK 36 milik MonetSU:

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

Jika proyek Anda sudah mendeklarasikan plugin Android Library, gunakan versi AGP yang konsisten dengan modul aplikasi Anda, bukan mendeklarasikannya dua kali. Pastikan repositori dependensi menyertakan `google()` dan `mavenCentral()` serta modul aplikasi Anda mendukung Android 12 (API 31) atau lebih baru. Nama keempat modul harus cocok dengan dependensi sumber upstream seperti `project(':api')`; sesuaikan semua referensi secara konsisten jika proyek Anda telah memiliki modul dengan nama tersebut.

Tambahkan berikut ke `build.gradle` modul aplikasi Anda:

```groovy
dependencies {
    implementation project(':api')
    implementation project(':provider')
}
```

### 2. Deklarasikan izin dan Provider khusus

Gabungkan konfigurasi berikut ke dalam `AndroidManifest.xml` aplikasi Anda. Konfigurasi ini menggunakan authority Provider khusus MonetSU `.monetsu` untuk klien dengan satu proses. Jangan menyalin nama paket aplikasi lain atau menghapus perlindungan akses Provider.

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

- `moe.shizuku.manager.permission.API_V23` adalah penanda identifikasi klien untuk protokol kompatibel saat ini. Mendeklarasikannya tidak memberikan hak istimewa ADB atau Root; pengguna tetap harus memberi otorisasi aplikasi Anda di MonetSU.
- `android.permission.INTERACT_ACROSS_USERS_FULL` melindungi Provider. Jangan menghapusnya atau menggantinya dengan izin yang tersedia bagi aplikasi biasa. Pertahankan `exported="true"` dan `multiprocess="false"` agar layanan yang terotorisasi dapat mengirimkan Binder.
- Entri `queries` hanya untuk mendeteksi apakah MonetSU telah terpasang pada Android 11 atau lebih baru. Visibilitas paket yang luas tidak diperlukan.
- Jika Anda hanya ingin menggunakan MonetSU, tanpa inisialisasi otomatis Sui, panggil `MonetSUProvider.disableAutomaticSuiInitialization()` dalam inisialisasi statis kelas `Application` yang sudah ada, sebelum Provider dibuat.
- Helper permintaan Binder lintas proses bawaan saat ini masih menggunakan authority `.shizuku`, sehingga contoh integrasi native ini menggunakan satu proses. Klien API Shizuku yang sudah ada dapat mempertahankan Provider `.shizuku` yang terlindungi demi kompatibilitas; jangan menganggap otorisasi kedua pengelola dibagikan.

### 3. Minta otorisasi dan tangani hasilnya (Java)

Impor `com.monetcarlos.monetsu.MonetSU` dan daftarkan `addBinderReceivedListenerSticky`, `addBinderDeadListener`, serta `addRequestPermissionResultListener` selama siklus hidup layar. Tunggu callback penerimaan Binder sebelum mengaktifkan tombol Minta otorisasi bagi pengguna. Logika utama ketika tombol ditekan adalah:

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

`OnRequestPermissionResultListener` yang terdaftar akan menerima hasilnya. Cocokkan `requestCode` yang sama dan lanjutkan fungsi yang memerlukan otorisasi hanya jika hasilnya `PackageManager.PERMISSION_GRANTED`. Tangani penolakan, berakhirnya otorisasi satu kali, dan terputusnya Binder tanpa mengulang permintaan secara otomatis.

Contoh lengkap [MonetSUAuthorizationActivity.java](docs/developer/MonetSUAuthorizationActivity.java) menyertakan tombol permintaan, listener Binder, callback otorisasi, tampilan status, penanganan pengecualian, dan penghapusan listener saat pembersihan siklus hidup. Salin contoh ke kode sumber aplikasi Anda sendiri, perbarui paket Java dan nama Activity di manifest agar sesuai dengan proyek Anda, lalu buka Activity tersebut dari antarmuka aplikasi Anda. Untuk debugging, contoh hanya membaca UID layanan setelah otorisasi; contoh tidak menjalankan perintah Shell.

### 4. Verifikasi integrasi Anda

1. Pada Android 12 (API 31) atau lebih baru, pasang MonetSU terbaru dan mulai layanannya menggunakan ADB atau Root yang diotorisasi pengguna.
2. Pasang dan buka aplikasi yang telah diintegrasikan, tunggu koneksi Binder, lalu ketuk Minta otorisasi. Periksa nama aplikasi dan paket pada dialog otorisasi MonetSU.
3. Setelah memberikan otorisasi, contoh menampilkan UID layanan: biasanya 2000 untuk ADB/Shell dan 0 untuk Root. Pemulaian Root dengan pengurangan hak istimewa juga dapat berjalan sebagai Shell.
4. Uji penolakan, penghentian layanan, pencabutan otorisasi, dan pemulaian ulang layanan. Hentikan tindakan terkait segera setelah otorisasi tidak tersedia, dan jangan menganggap penerimaan Binder saja sebagai otorisasi.
5. Saat menggunakan API yang telah diotorisasi, evaluasi ketersediaannya berdasarkan identitas layanan, izin sistem, kebijakan perangkat, dan versi API. Jangan melewati alur otorisasi MonetSU atau mengekspos tindakan dengan hak istimewa tinggi melalui antarmuka publik yang tidak terlindungi.

Klien Shizuku yang sudah ada dapat menggunakan dukungan kompatibilitas MonetSU. Beberapa klien yang bergantung pada nama paket Shizuku asli mungkin juga memerlukan plugin kompatibilitas Shizuku opsional. Untuk klien MonetSU native baru, gunakan integrasi API independen di atas.

## Penggunaan

1. Pasang dan buka MonetSU, lalu pilih metode pemulaian. Untuk memulai melalui komputer, salin perintah perangkat saat ini dari layar pemulaian komputer, aktifkan debugging USB, lalu jalankan perintah pada komputer yang telah diotorisasi. Jalur pemasangan dapat berubah setelah pembaruan, jadi salin ulang perintah setelah meningkatkan versi.
2. Untuk memulai melalui debugging nirkabel, izinkan notifikasi dan, pada Android 17 atau lebih baru, akses jaringan lokal. Aktifkan Debugging nirkabel di Opsi pengembang Android, pilih penyandingan dengan kode, lalu masukkan kode pada notifikasi MonetSU. Setelah penyandingan, layanan dapat dimulai otomatis atau Anda dapat kembali ke beranda dan mengetuk Mulai.

   Saat pemulaian luring diaktifkan, satu pemulaian debugging nirkabel yang berhasil mempersiapkan pemulaian luring untuk sesi boot saat ini. Setelah menghentikan layanan dan memutus Wi-Fi, ketuk Mulai luring di beranda untuk memulainya kembali. Reboot atau pembaruan MonetSU dapat membatalkan persiapan tersebut; ulangi pemulaian yang sah sesuai kebutuhan perangkat. Koneksi TCP yang telah diotorisasi merupakan alternatif opsional.
3. Minta akses dari aplikasi yang memerlukan layanan, lalu periksa nama dan nama paketnya sebelum memberikan otorisasi. Otorisasi memungkinkan aplikasi menggunakan hak istimewa ADB atau Root layanan. Pencabutan otorisasi menghentikan aplikasi terkait dan layanan jarak jauhnya, jadi simpan pekerjaan Anda terlebih dahulu.
4. Atur pemulaian setelah reboot, pemulihan otomatis, dan pemantauan proses melalui Pengaturan. Persiapan nirkabel memerlukan penyandingan yang sudah ada dan Wi-Fi setelah perangkat pertama kali dibuka kuncinya. Pemulaian Root dan TCP yang sah memerlukan otorisasi terkait atau koneksi yang tersedia. Pemulihan otomatis dan pemantauan proses diaktifkan secara bawaan. Menghentikan layanan secara manual menjeda pemulihan otomatis untuk sesi boot saat ini; memulainya kembali secara manual memungkinkan pemulihan lagi. Gunakan pengecualian pengoptimalan baterai dan panduan mulai otomatis produsen untuk mengelola pembatasan latar belakang.
5. Alat super membuka aplikasi Super Monet yang sudah terpasang. Jika belum terpasang, MonetSU meminta membuka [halaman rilis Gitee](https://gitee.com/monetcarlos/super-monet-catalog/releases) di browser agar Anda dapat memilih versi untuk diunduh.
6. Alat terminal mengekspor `rish` dan `rish_monetsu.dex` ke folder pilihan tanpa menimpa berkas yang sudah ada dengan nama sama.
7. Berbagi hotspot Wi-Fi memeriksa dukungan penggunaan Wi-Fi dan hotspot secara bersamaan serta membuka pengaturan hotspot Android. Android memilih jaringan sumber. Untuk menghindari biaya data seluler, nonaktifkan data seluler pada semua kartu SIM sebelum mengaktifkan hotspot dan matikan hotspot jika Wi-Fi terputus.

## Log

Log Sistem menyediakan tampilan Langsung, Rekam, dan Tersimpan. Hanya log aplikasi MonetSU, log layanan, serta diagnostik pemulaian dan pemulihan yang ditampilkan. Cari berdasarkan kata kunci, filter berdasarkan sumber atau tingkat keparahan (informasi, peringatan, atau kesalahan), segarkan, simpan snapshot, ekspor, bagikan, atau hapus log. Pilih masa penyimpanan 1, 3, atau 7 hari. Perekaman hanya berlangsung saat halaman terlihat dan berhenti setelah maksimal 5 menit atau saat batas kapasitas tercapai. Snapshot lokal disimpan dalam direktori privat aplikasi. Log yang direkam sebelumnya tetap tersedia walaupun layanan terputus. Pengaturan log runtime langsung dapat menonaktifkan perekaman terkait, sedangkan Log crash memungkinkan Anda melihat, mengekspor, membagikan, atau menghapus laporan crash aplikasi terbaru.

<a name="compatibility"></a>

## Kompatibilitas

MonetSU mempertahankan antarmuka Binder, tipe data terserialisasi, kunci parameter, serta konvensi Provider klien yang diperlukan oleh klien Shizuku, sekaligus memelihara catatan otorisasi dan alat pengelolaannya sendiri. Nama izin asli yang dideklarasikan dalam manifest klien digunakan untuk mengidentifikasi klien, tetapi akses ke layanan tetap memerlukan otorisasi di MonetSU.

Kompatibilitas Dhizuku ditambahkan sejak **MonetSU 44.26.1224** dan versi berikutnya. Plugin kompatibilitas Dhizuku opsional dalam Pengaturan mendukung beberapa klien yang bergantung pada antarmuka Dhizuku.

Super Monet 2.2.23 dan versi berikutnya, bersama MonetSU 27.0.2 atau lebih baru, dapat terhubung ke MonetSU dan Shizuku secara bersamaan serta meminta otorisasi dari masing-masing secara terpisah. Untuk klien lain yang hanya menyediakan antarmuka Shizuku, menjalankan satu layanan saja disarankan. Klien mungkin tetap menampilkan nama layanan asli. Klien yang memberlakukan pemeriksaan tanda tangan upstream atau izin runtime sistem mungkin tetap mengalami pembatasan.

Layar beranda menampilkan versi Android, identitas eksekusi layanan, serta versi Shizuku API yang kompatibel. Bahasa antarmuka yang tersedia adalah Mandarin Sederhana, Mandarin Tradisional, Tibet (བོད་སྐད།), Inggris, Turki (Türkçe), Arab (العربية), Indonesia (Bahasa Indonesia), Rusia (Русский), Jepang (日本語), Korea (한국어), Uyghur (ئۇيغۇرچە), dan Hindi (हिन्दी). Aplikasi juga dapat mengikuti bahasa sistem.

## Build

Gunakan JDK 21, Android SDK 36 dan 37, Build Tools 36.0.0, NDK 29.0.14206865, dan CMake 3.31.6. Atur `ANDROID_HOME` atau `sdk.dir` lokal, kemudian jalankan perintah berikut dari direktori utama repositori.

```sh
./gradlew :manager:assembleRelease
```

APK tanpa tanda tangan berada di `manager/build/outputs/apk/release/`. Tandatangani secara lokal menggunakan apksigner Android SDK. Untuk build debug, jalankan `./gradlew :manager:assembleDebug` secara terpisah. Kedua jenis build berbagi jalur pembuatan rish, sehingga harus dibangun secara terpisah.

Untuk menyertakan plugin kompatibilitas Shizuku dalam rilis, sediakan variabel lingkungan `MONETSU_SIGNING_STORE`, `MONETSU_SIGNING_PASSWORD`, dan `MONETSU_SIGNING_ALIAS` (bawaan: `monetcarlos`) sebelum melakukan build. Aplikasi dan plugin harus menggunakan sertifikat penandatanganan yang sama.

## Berkontribusi

Semua orang dipersilakan [melakukan fork proyek ini](https://github.com/monetcarlos2026/MonetSU/fork) dan menambahkan fitur, menyempurnakan fungsi yang ada, memperbaiki bug, meningkatkan kompatibilitas perangkat, atau memperbaiki dokumentasi dan terjemahan di cabang masing-masing. Setelah menyelesaikan dan menguji perubahan, silakan [kirim Pull Request (PR)](https://github.com/monetcarlos2026/MonetSU/pulls) ke repositori resmi dengan penjelasan perubahan dan hasil pengujian. Mari kita buat MonetSU lebih baik bersama-sama.

## Sumber dan Lisensi

MonetSU dipelihara oleh MonetCarlos, dan kode sumbernya dipublikasikan dalam [repositori GitHub resmi MonetSU](https://github.com/monetcarlos2026/MonetSU). Ketika mendistribusikan ulang kode sumber atau APK, pertahankan atribusi dan informasi sumber dalam [NOTICE](NOTICE) yang relevan dengan materi yang didistribusikan, sesuai lisensi yang berlaku.

Proyek ini dimodifikasi secara independen dari [RikkaApps/Shizuku](https://github.com/RikkaApps/Shizuku/tree/b844bc491f1790c72328e1a8e5b2349f8978f0ea) dan mencakup versi adaptasi [Shizuku-API](https://github.com/RikkaApps/Shizuku-API/tree/a27f6e4151ba7b39965ca47edb2bf0aeed7102e5). Komponen antarmuka berasal dari Super Monet 2.2.22 dan mencakup kode [AndroidLiquidGlass](https://github.com/Kyant0/AndroidLiquidGlass) yang telah diadaptasi. Lihat [NOTICE](NOTICE), [lisensi Apache 2.0](LICENSE), dan [lisensi MIT untuk API](api/LICENSE).

### Penggunaan Nama MonetSU

Berdasarkan [Pasal 6 lisensi Apache-2.0](LICENSE), penggunaan nama proyek MonetSU sebagai merek aplikasi pihak ketiga memerlukan izin terpisah dari MonetCarlos.

- Tanpa izin, aplikasi pihak ketiga dan versi turunan tidak boleh menggunakan `MonetSU`, `MonetSU+`, `MonetSU Plus`, `MonetSU Pro`, atau nama lain yang sangat mirip sehingga dapat menimbulkan kebingungan sebagai merek, nama paket, ID aplikasi, atau bagian dari nama izin kustomnya.
- Referensi yang wajar terhadap MonetSU diizinkan untuk mengidentifikasi sumber, mempertahankan atribusi [NOTICE](NOTICE), atau menjelaskan kompatibilitas (misalnya, "Berdasarkan MonetSU" atau "Kompatibel dengan MonetSU"). Klien dapat merujuk pada izin yang didefinisikan MonetSU sesuai konvensi antarmuka yang dipublikasikan.

### Versi Turunan dan Atribusi Penulis Asli

- Fork, versi yang dimodifikasi, versi gabungan, dan build yang dikemas ulang harus mempertahankan nama penulis asli **MonetCarlos** dan [repositori asli MonetSU](https://github.com/monetcarlos2026/MonetSU). Pertahankan keduanya dalam README proyek dan kredit distribusi yang berlaku, beserta isi [NOTICE](NOTICE) yang relevan. Proyek turunan juga dapat mencantumkan pengelola dan repositorinya sendiri.
- Segmen numerik pertama versi turunan tidak boleh melampaui batas yang diterbitkan repositori resmi MonetSU. Sebagai contoh, pada `46.26.1227`, versi mayor adalah `46`, yaitu segmen sebelum titik pertama. Batas saat ini adalah **46**: `46.x.x` mematuhi aturan ini, sedangkan `47.x.x` melampauinya. Aturan ini ditegakkan oleh [pemeriksaan versi saat build](gradle/version-policy.gradle).

Saat berkontribusi pada repositori ini atau menggunakan alat AI untuk menggabungkan, memodifikasi, atau mengemas proyek, ikuti [AGENTS.md](AGENTS.md). Lihat [LICENSE](LICENSE) dan [lisensi API](api/LICENSE) untuk ketentuan lisensi kode sumber.
