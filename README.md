# 🍲 RESEP MAKANAN - Aplikasi Kuliner Nusantara & Mancanegara

[![Android](https://img.shields.io/badge/Platform-Android-green.svg?logo=android)](https://www.android.com)
[![Kotlin](https://img.shields.io/badge/Language-Kotlin-purple.svg?logo=kotlin)](https://kotlinlang.org)
[![Jetpack Compose](https://img.shields.io/badge/UI-Jetpack%20Compose-4285F4.svg?logo=jetpackcompose)](https://developer.android.com/jetpack/compose)
[![Material 3](https://img.shields.io/badge/Design-Material%203-757575.svg)](https://m3.material.io)
[![Min SDK](https://img.shields.io/badge/Min%20SDK-24-orange.svg)](https://developer.android.com)

**RESEP MAKANAN** adalah aplikasi Android modern berbasis **Jetpack Compose** dan **Material 3** yang dirancang untuk memberikan pengalaman menjelajahi, memilih, serta memasak berbagai resep kuliner pilihan (Nusantara & Mancanegara) secara interaktif dan menyenangkan.

---

## 🌟 Fitur Utama

- 🔍 **Pencarian Pintar & Filter Cepat:** Cari resep berdasarkan judul, bahan masakan, atau nama chef. Filter resep berdasarkan kategori seperti *Tradisional*, *Sehat*, *Cepat & Praktis*, *Dessert*, dan *Minuman*.
- ⭐ **Banner Resep Unggulan:** Carousel interaktif yang menampilkan resep-resep populer pilihan chef.
- 👥 **Penyesuaian Porsi Dinamis:** Tombol penyesuai porsi (`+` dan `-`) yang secara otomatis menghitung porsi, takaran bahan, dan total kalori secara akurat.
- ❤️ **Resep Favorit:** Simpan resep idaman dalam satu sentuhan untuk diakses kapan saja.
- 🛒 **Daftar Belanja Bahan Otomatis:** Menghimpun seluruh bahan makanan dari resep favorit menjadi daftar belanja yang siap dicentang saat berbelanja di pasar atau supermarket.
- 🌙 **Dukungan Mode Terang & Gelap (Light & Dark Theme):** Desain responsif bertema kuliner hangat yang nyaman di mata pada mode terang maupun mode gelap tanpa ada kendala kontras.
- 📤 **Berbagi Resep (Share):** Bagikan tautan resep lezat ke teman dan keluarga.

---

## 🛠️ Teknologi & Library

- **Bahasa Pemrograman:** [Kotlin](https://kotlinlang.org/)
- **UI Framework:** [Jetpack Compose](https://developer.android.com/jetpack/compose) & [Material 3](https://m3.material.io/)
- **Arsitektur Aplikasi:** MVVM (Model-View-ViewModel)
- **Image Loading:** [Coil Compose](https://coil-kt.github.io/coil/compose/) (`2.7.0`)
- **Icons:** Material Icons Extended
- **State Management:** Compose State (`mutableStateOf`) & Lifecycle ViewModel

---

## 📂 Struktur Direktori Proyek

```text
app/src/main/java/com/example/tugass/
├── data/
│   └── RecipeRepository.kt      # Sumber data resep, kategori, & bahan
├── model/
│   └── Recipe.kt                # Model data Resep, Bahan, Langkah, & Nutrisi
├── ui/
│   ├── navigation/
│   │   └── RecipeApp.kt         # Navigasi utama & Bottom Navigation Bar
│   ├── screens/
│   │   ├── HomeScreen.kt        # Tampilan Beranda & Pencarian
│   │   ├── DetailScreen.kt      # Tampilan Detail Resep & Penyesuaian Porsi
│   │   ├── CategoriesScreen.kt  # Tampilan Grid Kategori Kuliner
│   │   ├── FavoritesScreen.kt   # Tampilan Daftar Resep Favorit
│   │   └── ShoppingListScreen.kt# Tampilan Daftar Belanja Bahan
│   └── theme/
│       ├── Color.kt             # Palet warna hangat tema kuliner
│       ├── Theme.kt             # Pengaturan Tema Terang & Gelap M3
│       └── Type.kt              # Tipografi teks
└── MainActivity.kt              # Entry point aplikasi
```

---

## 🚀 Cara Menjalankan Proyek

1. **Clone Repository:**
   ```bash
   git clone https://github.com/kristianosetiawan6-hash/resep-makanan.git
   ```
2. **Buka di Android Studio:**
   - Jalankan **Android Studio** (disarankan versi Ladybug/2024.2+).
   - Pilih **Open** dan arahkan ke folder hasil clone proyek.
3. **Build & Sync:**
   - Biarkan Gradle menyelesaikan proses *Sync & Dependencies Download*.
4. **Jalankan Aplikasi:**
   - Sambungkan HP fisik (USB Debugging) atau gunakan Android Emulator (Min SDK 24 / Android 7.0 Nougat atau lebih tinggi).
   - Klik tombol **Run** (`Shift + F10`).

---

## 📸 Tampilan Layar (Screenshots)

| Beranda & Pencarian | Detail & Atur Porsi | Daftar Belanja |
| :---: | :---: | :---: |
| ![Beranda](https://via.placeholder.com/250x500.png?text=Beranda+Resep) | ![Detail](https://via.placeholder.com/250x500.png?text=Detail+Resep) | ![Belanja](https://via.placeholder.com/250x500.png?text=Daftar+Belanja) |

---

## 📄 Lisensi

Proyek ini dibuat untuk tujuan pembelajaran dan pengembangan aplikasi Android dengan Jetpack Compose.
