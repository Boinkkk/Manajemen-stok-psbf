# Attendance System

## Actors 
- Admin
- Staf
- Manajer

## Feature 

### Login dan Acces manajemen

- FR-01: Sistem harus menyediakan fitur untuk menambahkan pengguna baru.
- FR-02: Sistem harus menyediakan fitur untuk mengubah data pengguna.
- FR-03: Sistem harus menyediakan fitur untuk menonaktifkan pengguna.
- FR-04: Sistem harus menyediakan mekanisme autentikasi (login dan logout).
- FR-05: Sistem harus menerapkan role-based access control (RBAC).
- FR-06: Sistem harus membatasi akses fitur berdasarkan peran pengguna (Administrator, Staf Gudang, Manajemen).

### Manajemen Data Produk

- FR-07: Sistem harus menyediakan fitur untuk menambahkan data produk.
- FR-08: Sistem harus menyediakan fitur untuk mengubah data produk.
- FR-09: Sistem harus menyediakan fitur untuk menghapus data produk.
- FR-10: Sistem harus menyimpan informasi produk (nama, kategori, satuan, harga).
- FR-11: Sistem harus mengelola kategori produk.
- FR-12: Sistem harus mengelola satuan produk.
- FR-13: Sistem harus mendukung pencatatan batch produk.
- FR-14: Sistem harus mendukung pencatatan tanggal kedaluwarsa.

### Manajemen Supplier atau Produsen
- FR-15: Sistem harus menyediakan fitur untuk menambahkan data supplier.
- FR-16: Sistem harus menyediakan fitur untuk mengubah data supplier.
- FR-17: Sistem harus menyediakan fitur untuk menghapus data supplier.
- FR-18: Sistem harus menyimpan informasi supplier (nama, alamat, kontak).
- FR-19: Sistem harus menampilkan riwayat transaksi stok masuk berdasarkan supplier.

### Manajemen Distributor atau Agen
- FR-20: Sistem harus menyediakan fitur untuk menambahkan data distributor.
- FR-21: Sistem harus menyediakan fitur untuk mengubah data distributor.
- FR-22: Sistem harus menyediakan fitur untuk menghapus data distributor.
- FR-23: Sistem harus menyimpan informasi distributor (nama, alamat, kontak).
- FR-24 :Sistem harus menampilkan riwayat distribusi per distributor.

### Manajemen Stok Masuk

- FR-25: Sistem harus mencatat transaksi stok masuk dari supplier.
- FR-26: Sistem harus menyimpan detail stok masuk (produk, jumlah, tanggal, batch, expired date).
- FR-27: Sistem harus memperbarui jumlah stok secara otomatis setelah transaksi stok masuk.
- FR-28: Sistem harus menyimpan riwayat transaksi stok masuk.

### Manajemen Order Distribusi

- FR-29: Sistem harus menyediakan fitur untuk mencatat order dari distributor.
- FR-30: Sistem harus menyimpan detail order (produk, jumlah, distributor, tanggal).
- FR-31: Sistem harus memvalidasi ketersediaan stok saat order dibuat.
- FR-32: Sistem harus menyediakan status order (pending, disetujui, ditolak, selesai).
- FR-33: Sistem harus mengonversi order yang disetujui menjadi transaksi stok keluar.

### Manajemen Stok Keluar

- FR-34: Sistem harus mencatat transaksi stok keluar untuk distribusi.
- FR-35: Sistem harus mengurangi jumlah stok secara otomatis.
- FR-36: Sistem harus mencegah transaksi jika stok tidak mencukupi.
- FR-37: Sistem harus menyimpan riwayat transaksi stok keluar.

### Monitoring dan Notifikasi

- FR-38: Sistem harus menampilkan jumlah stok terkini setiap produk.
- FR-39: Sistem harus memberikan notifikasi stok minimum.
- FR-40: Sistem harus menampilkan produk yang mendekati tanggal kedaluwarsa.
- FR-41: Sistem harus menampilkan notifikasi stok habis.

### Laporan dan Dashboard

- FR-42: Sistem harus menyediakan dashboard operasional.
- FR-43: Sistem harus menghasilkan laporan stok.
- FR-44: Sistem harus menghasilkan laporan distribusi.
- FR-45: Sistem harus memungkinkan ekspor laporan ke format Excel dan PDF.

### Audit dan Riwayat Aktivitas

- FR-46: Sistem harus mencatat aktivitas pengguna (audit trail).
- FR-47: Sistem harus menyimpan riwayat perubahan data.
- FR-48: Sistem harus menyediakan akses riwayat aktivitas.

### Pencarian dan Filter Data

- FR-49: Sistem harus menyediakan fitur pencarian data.
- FR-50: Sistem harus menyediakan fitur filter data berdasarkan tanggal, kategori, supplier, dan distributor.

### Validasi Data

- FR-51: Sistem harus memvalidasi input data agar tidak kosong atau tidak valid.
- FR-52: Sistem harus mencegah duplikasi data produk.
- FR-53: Sistem harus memastikan stok tidak bernilai negatif.

## Role Based Acces Matrix

#### Administrator

| Kode FR       | Deskripsi                          |
|---------------|-----------------------------------|
| FR-01 – FR-06 | Manajemen pengguna & hak akses     |
| FR-07 – FR-14 | Manajemen data produk              |
| FR-15 – FR-19 | Manajemen supplier                 |
| FR-20 – FR-24 | Manajemen distributor              |
| FR-25 – FR-28 | Stok masuk                         |
| FR-29 – FR-33 | Order distribusi                   |
| FR-34 – FR-37 | Stok keluar                        |
| FR-38 – FR-41 | Monitoring & notifikasi            |
| FR-42 – FR-45 | Laporan & dashboard                |
| FR-46 – FR-48 | Audit trail                        |
| FR-49 – FR-50 | Pencarian & filter                 |
| FR-51 – FR-53 | Validasi data                      |

#### Staf

| Kode FR       | Deskripsi                     |
|---------------|------------------------------|
| FR-07 – FR-14 | Manajemen data produk        |
| FR-15 – FR-19 | Manajemen supplier           |
| FR-20 – FR-24 | Manajemen distributor        |
| FR-25 – FR-28 | Stok masuk                   |
| FR-29 – FR-33 | Order distribusi             |
| FR-34 – FR-37 | Stok keluar                  |
| FR-38 – FR-41 | Monitoring stok              |
| FR-49 – FR-50 | Pencarian & filter           |
| FR-51 – FR-53 | Validasi data                |

#### Manajer

| Kode FR       | Deskripsi                        |
|---------------|----------------------------------|
| FR-38 – FR-41 | Monitoring stok                  |
| FR-42 – FR-45 | Dashboard & laporan              |
| FR-46 – FR-48 | Audit & riwayat aktivitas        |
| FR-49 – FR-50 | Pencarian & filter               |