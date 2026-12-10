# 🍲 RESEP MAKANAN - Aplikasi Kuliner Nusantara & Mancanegara

[![Android](https://img.shields.io/badge/Platform-Android-green.svg?logo=android)](https://www.android.com)
[![Kotlin](https://img.shields.io/badge/Bahasa-Kotlin-purple.svg?logo=kotlin)](https://kotlinlang.org)
[![Jetpack Compose](https://img.shields.io/badge/Tampilan-Jetpack%20Compose-4285F4.svg?logo=jetpackcompose)](https://developer.android.com/jetpack/compose)
[![Material 3](https://img.shields.io/badge/Desain-Material%203-757575.svg)](https://m3.material.io)
[![Min SDK](https://img.shields.io/badge/Min%20SDK-24%20(Android%207.0)-orange.svg)](https://developer.android.com)

**RESEP MAKANAN** adalah aplikasi Android modern berbasis **Jetpack Compose** dan **Material 3** yang dirancang untuk memberikan pengalaman menjelajahi, memilih, serta memasak berbagai resep kuliner pilihan (Nusantara & Mancanegara) secara interaktif, cepat, dan mudah digunakan.

---

## 📱 Tampilan Antarmuka Aplikasi

<div align="center">

```text
  +-----------------------------------+   +-----------------------------------+   +-----------------------------------+
  | Selamat Datang! 👋               |   | < Nasi Goreng Spesial   ❤️  📤 |   | Daftar Belanja Bahan 🛒 [Batal]   |
  | Mau Masak Apa Hari Ini?     [📖]  |   | +-------------------------------+ |   | --------------------------------- |
  |                                   |   | |                               | |   | Bahan dari Resep Favorit Anda:    |
  | [🔍 Cari resep, bahan, chef...  ] |   | |  [ Gambar Resep Kualitas Tinggi]| |   |                                   |
  |                                   |   | |                               | |   | [x] Bawang Merah (5 siung)        |
  | (Semua) (Tradisional) (Sehat)     |   | +-------------------------------+ |   | [x] Daging Sapi (500 gram)        |
  |                                   |   | Sesuaikan Porsi: [-] 2 Porsi [+]  |   | [ ] Santan Kelapa (500 ml)        |
  | 🌟 Resep Unggulan Pilihan         |   | --------------------------------- |   | [ ] Garam & Gula (secukupnya)     |
  | +---------------+ +---------------+ |   | [ Bahan-Bahan (6) ] [ Langkah ]   |   |                                   |
  | | Nasi Goreng   | | Rendang Daging| |   | [x] Daging Sapi ....... 500 gram  |   | [ Buka Resep Favorit ]            |
  | | ⏱️ 35 mnt ⭐4.9| | ⏱️ 210m ⭐5.0 | |   | [ ] Santan Kental ...... 500 ml   |   |                                   |
  | +---------------+ +---------------+ |   | [ ] Cabai Merah ........ 100 gram |   | [Beranda] [Kategori] [Fav] [Bel]  |
  +-----------------------------------+   +-----------------------------------+   +-----------------------------------+
             Beranda Utama                          Detail & Atur Porsi                     Daftar Belanja
```

</div>

---

## 🌟 Fitur-Fitur Utama

- 🔍 **Pencarian Pintar & Penyaring Kategori:** Memudahkan pencarian resep berdasarkan nama masakan, bahan baku, atau nama pembuat resep (chef). Menyediakan penyaring cepat seperti *Tradisional*, *Sehat*, *Cepat & Praktis*, *Dessert*, dan *Minuman*.
- ⭐ **Spanduk Resep Unggulan:** Tampilan komedi putar (carousel) interaktif untuk resep favorit pilihan utama.
- 👥 **Pengatur Porsi Dinamis:** Tombol penambah dan pengurang porsi (`+` dan `-`) yang secara otomatis menghitung ulang jumlah bahan, takaran bumbu, dan total kalori.
- ❤️ **Resep Favorit:** Simpan resep pilihan Anda hanya dengan satu ketukan ikon hati.
- 🛒 **Daftar Belanja Otomatis:** Mengumpulkan seluruh bahan makanan dari resep favorit Anda menjadi daftar belanja siap pakai yang dapat dicentang saat berbelanja.
- 🌙 **Dukungan Mode Terang & Gelap:** Tampilan bertema kuliner hangat yang otomatis menyesuaikan tema HP Anda (Mode Terang/Gelap) dengan kontras yang jelas dan nyaman di mata.
- 📤 **Bagikan Resep:** Kirim dan bagikan tautan resep favorit kepada keluarga atau teman.

---

## 🔌 Sumber Data & Layanan API

Aplikasi ini menggunakan integrasi layanan API dan pemrosesan data berikut:

1. **Layanan Antarmuka Pemrograman Aplikasi Gambar Coil (`io.coil-kt:coil-compose:2.7.0`)**
   - Menggunakan klien jaringan **OkHttp** untuk mengambil, mengunduh, dan menyimpan gambar resep beresolusi tinggi secara otomatis dari server gambar jaringan (CDN).
2. **Layanan Gambar Kuliner Unsplash API**
   - Mengubungkan tautan data gambar ke layanan jaringan gambar kuliner kualitas tinggi Unsplash untuk visualisasi sajian yang menarik.
3. **Pola Repositori Data (`RecipeRepository`)**
   - Mengelola data resep, kategori, takaran bahan, tahapan memasak, hingga informasi nutrisi (kalori, protein, karbohidrat, dan lemak) secara lokal dan terstruktur.
4. **Komponen Antarmuka Android Material 3 API (`androidx.compose.material3`)**
   - Menggunakan komponen antarmuka modern seperti `Scaffold`, `TopAppBar`, `NavigationBar`, `FilterChip`, `Card`, `FilledTonalIconButton`, `AlertDialog`, dan `Snackbar`.

---

## 🛠️ Pustaka & Teknologi

- **Bahasa Pemrograman:** [Kotlin](https://kotlinlang.org/)
- **Kerangka Kerja Tampilan:** [Jetpack Compose](https://developer.android.com/jetpack/compose) & [Material 3](https://m3.material.io/)
- **Arsitektur Aplikasi:** Model-View-ViewModel (MVVM)
- **Pengunduh Gambar Jaringan:** [Coil Compose](https://coil-kt.github.io/coil/compose/) (`2.7.0`)
- **Ikon Antarmuka:** Material Icons Extended
- **Pengelola Status Tampilan:** Compose State (`mutableStateOf`) & Lifecycle ViewModel
- **Izin Jaringan:** Izin Akses Internet (`android.permission.INTERNET`)

---

## 📂 Struktur Berkas & Folder Proyek

```text
app/src/main/java/com/example/tugass/
├── data/
│   └── RecipeRepository.kt      # Sumber data resep, kategori, & bahan
├── model/
│   └── Recipe.kt                # Model data Resep, Bahan, Langkah, & Nutrisi
├── ui/
│   ├── navigation/
│   │   └── RecipeApp.kt         # Navigasi utama & Bilah Navigasi Bawah
│   ├── screens/
│   │   ├── HomeScreen.kt        # Halaman Beranda & Pencarian
│   │   ├── DetailScreen.kt      # Halaman Detail Resep & Penyesuaian Porsi
│   │   ├── CategoriesScreen.kt  # Halaman Kategori Kuliner
│   │   ├── FavoritesScreen.kt   # Halaman Daftar Resep Favorit
│   │   └── ShoppingListScreen.kt# Halaman Daftar Belanja Bahan
│   └── theme/
│       ├── Color.kt             # Palet warna hangat tema kuliner
│       ├── Theme.kt             # Pengaturan Tema Terang & Gelap M3
│       └── Type.kt              # Gaya tipografi teks
└── MainActivity.kt              # Berkas utama aktivitas aplikasi
```

---

## 🚀 Panduan Menjalankan Proyek

1. **Unduh Kode Sumber (Clone Repository):**
   ```bash
   git clone https://github.com/kristianosetiawan6-hash/resep-makanan.git
   ```
2. **Buka pada Android Studio:**
   - Jalankan **Android Studio**.
   - Pilih **Buka Proyek (Open Project)** dan pilih folder hasil unduhan.
3. **Penyelarasan (Sync):**
   - Tunggu hingga proses *Gradle Sync* selesai.
4. **Jalankan Aplikasi:**
   - Sambungkan perangkat HP Android atau gunakan Emulator Android (Minimal Android 7.0 / SDK 24).
   - Klik tombol **Jalankan (Run)** atau tekan `Shift + F10`.

---

## 📄 Lisensi & Hak Cipta

Proyek ini dibuat untuk tujuan pembelajaran, portofolio, dan pengembangan aplikasi Android berbasis Jetpack Compose.
