# Repository Praktikum Mobile Programming

## Identitas Mahasiswa

- Nama: Astrid Nabila
- NIM: 2305101009
- Kelas: 7B
- Program Studi: Teknik Informatika
- Mata Kuliah: Mobile Programming
- Tahun Akademik: 2026/2027

## Deskripsi

Repository ini berisi kumpulan source code, dokumentasi, dan screenshot hasil praktikum Mobile Programming. Praktikum dikerjakan menggunakan Android Studio dengan bahasa pemrograman Kotlin serta teknologi pendukung lainnya.

Repository ini dibuat sebagai dokumentasi pengerjaan praktikum selama satu semester, mulai dari pengenalan layout Android hingga pengembangan aplikasi yang terhubung dengan Web Service dan penyimpanan data.

## Daftar Praktikum

| Pertemuan | Topik | Source Code dan Screenshot |
|:---:|---|---|
| 01 | Pengenalan Android Studio dan Dasar Pemrograman Android | [Modul_1](./Modul_1/) |
| 02 | Layout Android (LinearLayout, RelativeLayout, GridView) | [Modul_2](./Modul_2/) |
| 03 | Styling dan Tema Aplikasi Android | [Modul_3](./Modul_3/) |
| 04 | Activity Lifecycle dan Menu | [Modul_4](./Modul_4/) |
| 05 | Intent dan Perhitungan Luas Lingkaran | [Modul_5](./Modul_5/) |
| 06 | Fragment Android | [Modul_6](./Modul_6/) |
| 07 | Database SQLite dan CRUD | [Modul_7](./Modul_7/) |
| 08 | Web Service Android menggunakan Retrofit dan Node.js | [Modul_8](./Modul_8/) |

## Struktur Repository

```text
Repository-2305101009_AstridNabila/
│
├── README.md
│
├── Modul_1/
│   ├── 1.png
│   ├── 2.png
│   └── 3.png
│
├── Modul_2/
│   ├── Praktikum/
│   ├── Screenshots/
│   └── Source Code/
│
├── Modul_3/
│   ├── Screenshots/
│   └── Source Code/
│
├── Modul_4/
│   ├── Screenshots/
│   └── Source Code/
│
├── Modul_5/
│   ├── Screenshots/
│   └── Source Code/
│
├── Modul_6/
│   ├── Screenshots/
│   └── Source Code/
│
├── Modul_7/
│   ├── Screenshots/
│   └── Source Code/
│
└── Modul_8/
    ├── Screenshots/
    ├── Source Code/
    └── Node API/
```

## Teknologi yang Digunakan

- Android Studio
- Kotlin
- XML Layout
- SQLite
- Node.js
- Express.js
- Retrofit
- JSON
- Visual Studio Code

## Cara Menjalankan Aplikasi

### A. Aplikasi Android

1. Buka Android Studio.
2. Pilih **Open** dan arahkan ke folder project praktikum yang ingin dijalankan.
3. Tunggu proses Gradle Sync selesai.
4. Hubungkan perangkat Android melalui USB atau gunakan emulator.
5. Klik tombol **Run** untuk menjalankan aplikasi.

### B. Web Service (Pertemuan 08)

1. Pastikan Node.js sudah terinstal.
2. Buka folder `myapi` melalui terminal.
3. Jalankan perintah berikut untuk menginstal dependency:

   ```bash
   npm install
   ```

4. Jalankan server menggunakan perintah:

   ```bash
   node server.js
   ```

5. Server berjalan pada port `3000`.
6. Untuk mengakses API, gunakan alamat:

   ```text
   http://localhost:3000/api/data
   ```

7. Untuk menghubungkan aplikasi Android melalui HP, sesuaikan alamat IP server dengan IPv4 laptop dan pastikan keduanya terhubung ke jaringan Wi-Fi yang sama.

## Referensi

Referensi yang digunakan dalam praktikum berasal dari modul pembelajaran dan materi yang diberikan selama perkuliahan.
