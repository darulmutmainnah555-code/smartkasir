### 👤 Developer

Nama: Syfa Aulia Darul Mutmainnah
NIM: 230104040206
Mata Kuliah: Pemrograman Mobile
Lokal : TI 23 A

### 📱 Smart Kasir Android App
🧾 Deskripsi

Smart Kasir adalah aplikasi kasir sederhana berbasis Android (Kotlin) yang dirancang untuk membantu proses transaksi penjualan secara dasar.
Aplikasi ini dibuat untuk keperluan tugas/UAS dengan fokus pada fungsi inti kasir tanpa menggunakan database agar stabil dan mudah dipahami.

🎯 Fitur Utama
Aplikasi memiliki 1 akun (Admin) dan 5 menu utama yang seluruhnya berfungsi dengan baik:

### 🔐 Login
![Login](screenshots/login.jpeg)
Login menggunakan akun admin
Username: admin
Password: admin123

### 🏠 Dashboard
![Dashboard](screenshots/dashboard.jpeg)
Menampilkan menu utama di tengah layar:
Kasir
Produk
Riwayat
Transaksi (Pemasukan)
Logout

### 🧮 Kasir

Memilih produk
![Dashboard](screenshots/pilihproduk.jpeg)

Menginput jumlah barang
![Dashboard](screenshots/jumlahproduk.jpeg)

Menginput uang bayar
![Dashboard](screenshots/uangdibayar.jpeg)

Menghitung total belanja
![Dashboard](screenshots/total.jpeg)

Menghitung kembalian
![Dashboard](screenshots/kembalian.jpeg)

Menambahkan total pemasukan
![Dashboard](screenshots/pemasukan.jpeg)
Menyimpan transaksi ke riwayat

### 📦 Produk
Menampilkan daftar produk dan harga
![Dashboard](screenshots/daftarproduk.jpeg)

### 🕘 Riwayat
Menampilkan daftar transaksi yang telah dilakukan
![Dashboard](screenshots/riwayat%20transaksi.jpeg)

### 💰 Pemasukan
Menampilkan total pemasukan dari seluruh transaksi
![Dashboard](screenshots/pemasukan.jpeg)

🚪 Logout
Kembali ke halaman login
Mengakhiri sesi pengguna

🧱 Teknologi yang Digunakan
Bahasa: Kotlin
IDE: Android Studio
Minimum SDK: 24
UI: XML Layout
Arsitektur: Activity-based
Penyimpanan Data: In-memory (object DataStore)

📂 Struktur Project
com.example.smartkasir
│
├── data
│   └── DataStore.kt
│
├── ui
│   ├── login
│   │   └── LoginActivity.kt
│   ├── dashboard
│   │   └── DashboardActivity.kt
│   ├── cashier
│   │   └── CashierActivity.kt
│   ├── product
│   │   └── ProductActivity.kt
│   ├── history
│   │   └── HistoryActivity.kt
│   └── income
│       └── IncomeActivity.kt

▶️ Cara Menjalankan Aplikasi
Buka project di Android Studio
Pastikan Gradle berhasil sync
Jalankan aplikasi menggunakan emulator atau HP Android
Login menggunakan akun admin
Gunakan menu pada dashboard

📌 Pengembangan Selanjutnya (Opsional)
Menambahkan database (Room)
CRUD produk
Manajemen stok
Multi-user (Admin & Kasir)
Tampilan UI lebih menarik


