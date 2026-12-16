# QRious — Aplikasi Android Katalog Produk (UAS Pemrograman Mobile)

Aplikasi Android berbasis Kotlin & Material 3 yang dibuat untuk memenuhi **Ujian Akhir Semester (UAS) Mata Kuliah Pemrograman Mobile**. Aplikasi ini memuat data katalog produk seminar dan lokakarya secara langsung dari REST API QRious (`/api/seminars`), menampilkannya dalam bentuk kartu (`MaterialCardView`) menggunakan `RecyclerView`, dilengkapi modal detail produk, animasi transisi, serta halaman Profil Developer yang dihubungkan melalui `BottomNavigationView`.

## Identitas Mahasiswa

| Keterangan | Detail |
| --- | --- |
| **Nama** | Wan Nur Habibi |
| **NIM** | 6304240078 |
| **Program Studi** | D4 Rekayasa Perangkat Lunak (RPL) |
| **Jurusan** | Teknik Informatika |
| **Perguruan Tinggi** | Politeknik Negeri Bengkalis |
| **Email** | wnhabibi.business@gmail.com |
| **No. HP** | 0895395870011 |

## Fitur Utama

1. **Katalog Produk (`RecyclerView` + `MaterialCardView`)**
   - Mengambil data secara real-time dari REST API `GET /api/seminars` menggunakan **Retrofit 2**, **OkHttp 3**, dan **Kotlin Coroutines**.
   - Memuat gambar banner acara dari server secara asinkron menggunakan **Coil** dengan `OkHttpClient` bersama (menyertakan header `X-API-Key` dan `ngrok-skip-browser-warning`).
   - Menampilkan kategori, status pendaftaran (*Terbuka* / *Terjadwal*), kode acara, penyelenggara, judul, deskripsi singkat, pemateri, jadwal, lokasi, dan indikator progres sisa kuota.
   - Mendukung *pull-to-refresh* (`SwipeRefreshLayout`), tampilan loading skeleton beranimasi, serta penanganan state error dengan tombol **Coba Lagi**.
2. **Modal Detail Produk (`BottomSheetDialogFragment`)**
   - Menekan salah satu kartu produk akan membuka modal `BottomSheet` yang menampilkan banner penuh, detail lengkap acara, grafik ketersediaan kuota, dan deskripsi lengkap.
3. **Navigasi Menu (`BottomNavigationView`)**
   - Navigasi antara halaman **Produk** dan **Profil** menggunakan `BottomNavigationView` dengan animasi transisi geser horizontal + fade (*directional slide & fade*) serta mendukung preferensi *reduced motion* sistem Android.
4. **Halaman Profil Developer**
   - Menampilkan foto profil, Nama, NIM, Email, No. HP, Program Studi, Jurusan, dan Perguruan Tinggi.
   - Baris Email dan No. HP bersifat interaktif (`mailto:` dan `tel:`).

## Screenshot Aplikasi

| Katalog Produk | Detail Produk (BottomSheet) | Profil Developer |
| :---: | :---: | :---: |
| ![Katalog Produk](screenshots/01_katalog_produk.png) | ![Detail Produk](screenshots/02_detail_produk.png) | ![Profil Developer](screenshots/04_profil_developer.png) |

## Teknologi yang Digunakan

- **Bahasa**: Kotlin
- **UI**: XML Views, ViewBinding, Material Components 3 (`MaterialCardView`, `BottomNavigationView`, `BottomSheetDialogFragment`, `LinearProgressIndicator`)
- **Networking**: Retrofit 2, Gson Converter, OkHttp 3, Kotlin Coroutines
- **Image Loading**: Coil
- **Minimum SDK**: Android 7.0 (API 24)

## Cara Menjalankan Project

1. Clone repository ini:
   ```bash
   git clone https://github.com/SuygetsuVAL/6304240078_UAS_Mobile.git
   ```
2. Buka folder project di **Android Studio**.
3. Lakukan **Gradle Sync** hingga selesai.
4. Jalankan aplikasi pada Emulator Android atau perangkat fisik (`Run > app`).
