# TECHFIX - Sistem Manajemen Order Servis Laptop & PC

**TECHFIX** adalah aplikasi berbasis Java untuk membantu pengelola tempat servis komputer dan laptop dalam mencatat order masuk, mengelola layanan tambahan, memantau status pengerjaan, hingga mencetak nota pembayaran pelanggan secara otomatis berdasarkan kategori perangkat.

Proyek ini dikembangkan untuk memenuhi tugas **Ujian Tengah Semester (UTS) Mata Kuliah Pemrograman II (CS20-2302)** — Program Studi Ilmu Komputer, Universitas Nahdlatul Ulama Blitar.

---

## Fitur Utama Aplikasi

1. **Tambah Order Baru:** Mencatat data pelanggan (nama, nomor HP tervalidasi 8–15 digit angka), merk/tipe perangkat, kategori perangkat (`Laptop Standar`, `Laptop Gaming`, `PC Built-Up`, atau `PC Rakitan`), keluhan awal, serta layanan awal opsional.
2. **Tambah Layanan Servis:** Menambahkan satu atau lebih rincian tindakan servis beserta biayanya pada order yang sudah terdaftar.
3. **Lihat Daftar Order:** Menampilkan ringkasan seluruh order beserta status pengerjaan dan total biaya (jika pengerjaan telah selesai).
4. **Ubah Status Order:** Memperbarui progres servis (`Menunggu Pengecekan`, `Sedang Dikerjakan`, `Selesai (Siap Diambil)`, dan `Sudah Diambil Pelanggan`).
5. **Cetak Nota Servis:** Menampilkan nota lengkap berisi identitas pelanggan, kategori unit, biaya penanganan dasar, daftar layanan tambahan, dan total tagihan.
6. **Dua Antarmuka Pengguna:** Mendukung mode **Console/Terminal** (`ConsoleMain.java`) maupun tampilan **GUI Java Swing** (`MainGUI.java` / `Dashboard.java`).

---

## Struktur Proyek & Class Diagram (UML)

Diagram hubungan antarkelas tersedia pada file `UML.jpg` di repository ini. Berikut susunan paket dan file program:

```text
├── ConsoleMain.java         # Entry point aplikasi versi Console/Terminal
├── Main.java                # Entry point aplikasi versi GUI (Java Swing)
├── UML.jpg                  # Class Diagram (UML) aplikasi TECHFIX
├── README.md                # Dokumentasi proyek
├── model/
│   ├── CetakNota.java       # Interface untuk komponen rincian biaya nota
│   ├── Perangkat.java       # Abstract superclass untuk unit perangkat
│   ├── Laptop.java          # Subclass dari Perangkat (Laptop Standar / Gaming)
│   ├── KomputerPC.java      # Subclass dari Perangkat (PC Built-Up / Rakitan)
│   ├── LayananServis.java   # Representasi layanan tambahan & biayanya
│   └── OrderServis.java     # Kelas transaksi yang menghubungkan Perangkat & LayananServis
└── view/
    └── Dashboard.java       # Antarmuka grafis berbasis Java Swing
```

---

## Penerapan Konsep Pemrograman Berorientasi Objek (PBO)

Seluruh konsep PBO diimplementasikan secara langsung pada kode sumber proyek:

### 1. Class dan Object
* Aplikasi terdiri dari beberapa kelas yang saling berinteraksi: `Perangkat`, `Laptop`, `KomputerPC`, `LayananServis`, `OrderServis`, `ConsoleMain`, dan `Dashboard`.
* Instansiasi objek dilakukan saat order dan layanan dibuat, misalnya `new Laptop(...)`, `new KomputerPC(...)`, `new LayananServis(...)`, dan `new OrderServis(...)`.

### 2. Attribute dan Method
* Setiap kelas memiliki atribut untuk menyimpan karakteristik data (seperti `kodeOrder`, `namaPelanggan`, `noHp`, `merkTipe`, `keluhanAwal`, `statusOrder`, `namaLayanan`, dan `biaya`).
* Menggunakan method tanpa parameter maupun berparameter sesuai kebutuhan proses, seperti `tambahLayanan(LayananServis layanan)`, `setStatusOrder(String statusOrder)`, dan `bacaYaTidak(String pertanyaan)`.

### 3. Encapsulation
* Seluruh atribut penting pada kelas `Perangkat`, `Laptop`, `KomputerPC`, `LayananServis`, dan `OrderServis` menggunakan access modifier `private`.
* Akses dan perubahan data dilakukan melalui method *getter* dan *setter* yang dilengkapi validasi (seperti memastikan string tidak kosong, biaya tidak bernilai negatif, dan nomor HP terdiri dari 8–15 karakter angka).

### 4. Inheritance
* Kelas `Perangkat` bertindak sebagai *superclass* yang mewariskan atribut dan perilaku umum perangkat servis.
* Kelas `Laptop` dan `KomputerPC` mewarisi kelas `Perangkat` menggunakan kata kunci `extends` serta menambahkan atribut spesifik (`laptopGaming` pada `Laptop` dan `pcRakitan` pada `KomputerPC`).

### 5. Abstraction
* `Perangkat` dideklarasikan sebagai `abstract class` karena merupakan konsep umum perangkat dan tidak diinstansiasi secara langsung.
* Memiliki dua *abstract method*, yaitu `getKategoriUnit()` dan `hitungBiayaPenanganan()`, yang wajib diimplementasikan oleh kelas turunannya (`Laptop` dan `KomputerPC`).

### 6. Interface
* `CetakNota` adalah `interface` yang mendefinisikan kontrak method `getSubtotal()` dan `formatBarisNota()`.
* Diimplementasikan menggunakan kata kunci `implements` oleh `Perangkat` dan `LayananServis` sehingga keduanya dapat diperlakukan secara seragam saat menyusun rincian nota.

### 7. Polymorphism
* **Method Overriding:** `Laptop` dan `KomputerPC` melakukan `@Override` pada `getKategoriUnit()` dan `hitungBiayaPenanganan()` dengan tarif penanganan berbeda (`Rp 75.000` untuk Laptop Gaming, `Rp 50.000` untuk Laptop Standar, `Rp 65.000` untuk PC Rakitan, dan `Rp 40.000` untuk PC Built-Up).
* **Runtime Polymorphism:** Pada `ConsoleMain.tambahOrder()`, `Dashboard.tambahOrder()`, serta atribut `private Perangkat unit` di dalam `OrderServis`, variabel bertipe referensi superclass `Perangkat` menunjuk ke objek subclass (`Laptop` atau `KomputerPC`), sehingga pemanggilan `unit.getKategoriUnit()` dan `unit.hitungBiayaPenanganan()` menghasilkan perilaku berbeda saat *runtime*.

---

## Cara Menjalankan Program

Pastikan **Java Development Kit (JDK)** sudah terpasang di komputer Anda. Buka terminal/Command Prompt pada direktori utama proyek, lalu jalankan perintah berikut:

### 1. Kompilasi Seluruh File Java
```bash
javac model/*.java view/*.java ConsoleMain.java Main.java
```

### 2. Menjalankan Versi Console / Terminal (Utama)
```bash
java ConsoleMain
```

### 3. Menjalankan Versi GUI (Java Swing)
```bash
java MainGUI
```
