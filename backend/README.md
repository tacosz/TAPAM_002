# StockNGo Backend API v2.0

Backend server untuk aplikasi **StockNGo** - Sistem Manajemen Stok dan Pengiriman dengan **Multi-File Architecture**

## 📁 Struktur Project

```
backend/
├── server.js                    # Main entry point
├── config/
│   └── database.js             # Database connection & configuration
├── controllers/
│   ├── authController.js       # Authentication business logic
│   ├── dashboardController.js  # Dashboard statistics logic
│   ├── produkController.js     # CRUD Produk business logic
│   ├── pengirimController.js   # CRUD Pengirim business logic
│   └── pengirimanController.js # Transaction-safe shipping logic
├── routes/
│   ├── authRoutes.js           # Auth endpoint definitions
│   ├── dashboardRoutes.js      # Dashboard endpoint definitions
│   ├── produkRoutes.js         # Produk endpoint definitions
│   ├── pengirimRoutes.js       # Pengirim endpoint definitions
│   └── pengirimanRoutes.js     # Pengiriman endpoint definitions
├── package.json
└── README.md
```

## ✨ Keuntungan Multi-File Architecture

### 1. **Separation of Concerns**
- **Config**: Database setup terpisah
- **Controllers**: Business logic di satu tempat
- **Routes**: API endpoint definitions
- **Server**: Application bootstrap

### 2. **Maintainability**
- ✅ Mudah menemukan dan memperbaiki bug
- ✅ Setiap file punya tanggung jawab spesifik
- ✅ Perubahan terisolasi di file tertentu

### 3. **Scalability**
- ✅ Mudah menambah fitur baru
- ✅ Bisa tambah middleware per route
- ✅ Team collaboration friendly

### 4. **Professional Structure**
- ✅ Industry-standard MVC-like pattern
- ✅ Mudah dipahami developer lain
- ✅ Bagus untuk portfolio/internship

---

## 📋 Persyaratan Sistem

- **Node.js** (v14 atau lebih baru)
- **MySQL** (via XAMPP/phpMyAdmin)
- Database **TAPAM** sudah dibuat dengan tabel:
  - `produk` (id_produk, nama_produk, jumlah_produk, created_at, updated_at)
  - `pengirim` (id_pengirim, nama_pengirim, no_telp, created_at, updated_at)
  - `pengiriman` (id_pengiriman, id_produk, id_pengirim, jumlah_dikirim, tanggal_pengiriman)

---

## 🚀 Cara Setup dan Menjalankan

### 1. Masuk ke Folder Backend

```bash
cd backend
```

### 2. Install Dependencies

```bash
npm install
```

Perintah ini akan menginstall semua library yang dibutuhkan:
- `express` - Framework web
- `mysql2` - Driver MySQL
- `body-parser` - Parser JSON request
- `cors` - Enable cross-origin requests

### 3. Konfigurasi Database

Pastikan database **TAPAM** sudah dibuat di phpMyAdmin dengan struktur tabel yang sesuai.

Jika perlu ubah konfigurasi database, edit file `config/database.js`:

```javascript
const db = mysql.createConnection({
  host: 'localhost',
  user: 'root',           // Ganti jika berbeda
  password: '',           // Isi jika ada password
  database: 'TAPAM'
});
```

### 4. Jalankan Server

```bash
npm start
```

atau

```bash
node server.js
```

Jika berhasil, akan muncul:

```
✅ Berhasil terhubung ke database TAPAM
🚀 StockNGo Backend Server v2.0
✅ Server berjalan di port 3000
📍 Local: http://localhost:3000
```

---

## 📱 Cara Akses dari Android

### 1. Cari IP Address Laptop

**Windows:**
```bash
ipconfig
```
Cari bagian **IPv4 Address**, contoh: `192.168.1.5`

**Mac/Linux:**
```bash
ifconfig | grep "inet " | grep -v 127.0.0.1
```
Cari IP yang formatnya `192.168.x.x`

### 2. Pastikan Laptop dan HP di WiFi yang Sama

Laptop dan HP Android harus terhubung ke jaringan WiFi yang sama.

### 3. Gunakan IP Address di Aplikasi Android

Ganti `localhost` dengan IP Address laptop Anda:

```
http://192.168.1.5:3000/api/login
```

**Contoh di Android (Retrofit):**
```java
String BASE_URL = "http://192.168.1.5:3000/api/";
```

---

## 📚 Dokumentasi API

### Authentication

#### Login
```http
POST /api/login
Content-Type: application/json

{
  "username": "admin",
  "password": "admin123"
}
```

**Response:**
```json
{
  "success": true,
  "message": "Login berhasil",
  "data": {
    "username": "admin",
    "role": "administrator"
  }
}
```

---

### Dashboard

#### Get Statistics
```http
GET /api/dashboard
```

**Response:**
```json
{
  "success": true,
  "data": {
    "total_produk": 10,
    "total_pengirim": 5,
    "total_pengiriman": 15
  }
}
```

---

### CRUD Produk

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/produk` | Get all products |
| GET | `/api/produk/:id` | Get product by ID |
| POST | `/api/produk` | Create new product |
| PUT | `/api/produk/:id` | Update product |
| DELETE | `/api/produk/:id` | Delete product |

#### Create Produk
```http
POST /api/produk
Content-Type: application/json

{
  "nama_produk": "Laptop Asus",
  "jumlah_produk": 10
}
```

---

### CRUD Pengirim

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/pengirim` | Get all senders |
| GET | `/api/pengirim/:id` | Get sender by ID |
| POST | `/api/pengirim` | Create new sender |
| PUT | `/api/pengirim/:id` | Update sender |
| DELETE | `/api/pengirim/:id` | Delete sender |

#### Create Pengirim
```http
POST /api/pengirim
Content-Type: application/json

{
  "nama_pengirim": "JNE Express",
  "no_telp": "08123456789"
}
```

---

### Transaksi Pengiriman

#### Get All Pengiriman (dengan JOIN)
```http
GET /api/pengiriman
```

**Response:**
```json
{
  "success": true,
  "data": [
    {
      "id_pengiriman": 1,
      "id_produk": 1,
      "nama_produk": "Laptop Asus",
      "id_pengirim": 1,
      "nama_pengirim": "JNE Express",
      "jumlah_dikirim": 5,
      "tanggal_pengiriman": "2026-01-15T04:30:00.000Z"
    }
  ]
}
```

#### Create Pengiriman (Transaction-Safe)
```http
POST /api/pengiriman
Content-Type: application/json

{
  "id_produk": 1,
  "id_pengirim": 1,
  "jumlah_dikirim": 5
}
```

**Response (Sukses):**
```json
{
  "success": true,
  "message": "Pengiriman berhasil ditambahkan dan stok telah dikurangi",
  "data": {
    "id_pengiriman": 1,
    "id_produk": 1,
    "nama_produk": "Laptop Asus",
    "jumlah_dikirim": 5,
    "stok_sebelum": 10,
    "stok_sesudah": 5
  }
}
```

**Response (Stok Tidak Cukup):**
```json
{
  "success": false,
  "message": "Stok tidak cukup. Stok tersedia: 3, Diminta: 5"
}
```

---

## 🔐 Keamanan Transaksi

Endpoint `/api/pengiriman` menggunakan **MySQL Transaction** untuk memastikan:

1. ✅ Stok dicek terlebih dahulu
2. ✅ Stok dikurangi hanya jika cukup
3. ✅ Data pengiriman tersimpan atomik
4. ✅ Rollback otomatis jika ada error
5. ✅ Tidak mungkin stok negatif

---

## 🎓 Penjelasan Struktur File

### config/database.js
Konfigurasi koneksi database yang digunakan oleh semua controller. Database connection di-export dan di-import di controller yang membutuhkan.

### controllers/
Folder ini berisi business logic untuk setiap fitur:
- **authController.js**: Logic login dengan hardcoded credentials
- **dashboardController.js**: Logic untuk menghitung statistik
- **produkController.js**: Logic CRUD untuk tabel produk
- **pengirimController.js**: Logic CRUD untuk tabel pengirim
- **pengirimanController.js**: Logic transaksi pengiriman dengan MySQL transaction

### routes/
Folder ini berisi definisi endpoint API:
- **authRoutes.js**: Route untuk login
- **dashboardRoutes.js**: Route untuk dashboard
- **produkRoutes.js**: Route CRUD produk
- **pengirimRoutes.js**: Route CRUD pengirim
- **pengirimanRoutes.js**: Route transaksi pengiriman

### server.js
File utama yang:
1. Setup Express dan middleware (CORS, body-parser)
2. Import semua route modules
3. Mount routes dengan prefix `/api`
4. Start server di port 3000

---

## 🛠️ Troubleshooting

### Error: Cannot connect to database
- Pastikan MySQL (XAMPP/MAMP) sudah running
- Pastikan database `TAPAM` sudah dibuat
- Cek username/password di `config/database.js`

### Error: Cannot GET /api/produk
- Pastikan server sudah berjalan
- Cek URL endpoint yang benar
- Gunakan method HTTP yang sesuai (GET/POST/PUT/DELETE)

### Tidak bisa akses dari Android
- Pastikan laptop dan HP di WiFi yang sama
- Matikan firewall laptop sementara
- Gunakan IP Address yang benar (bukan localhost)
- Pastikan port 3000 tidak diblokir

---

## 📞 Kontak

Mahasiswa Semester 5 - TAPAM Project

---
**Built with ❤️ using Node.js & Express (Multi-File Architecture)**
