# 🔐 Environment Variables Configuration

File ini menjelaskan penggunaan environment variables untuk konfigurasi backend StockNGo.

## 📋 File yang Dibuat

### 1. `.env` (PRIVATE - Jangan Commit!)
File ini berisi konfigurasi aktual yang digunakan di aplikasi Anda. **JANGAN** commit file ini ke git!

### 2. `.env.example` (PUBLIC - Boleh Commit)
Template/contoh untuk file `.env`. File ini aman di-commit ke git sebagai dokumentasi.

### 3. `.gitignore`
Mencegah file `.env` masuk ke git repository.

---

## 🔧 Cara Menggunakan

### Setup Pertama Kali

File `.env` sudah dibuat otomatis dengan konfigurasi default. Jika perlu mengubah konfigurasi:

1. **Edit file `.env`:**
   ```bash
   nano .env
   # atau
   code .env
   ```

2. **Sesuaikan nilai-nilainya:**
   ```env
   PORT=3000
   DB_HOST=localhost
   DB_USER=root
   DB_PASSWORD=       # Isi jika MySQL punya password
   DB_NAME=TAPAM
   ```

3. **Save dan restart server**

---

## 📝 Variabel yang Tersedia

| Variable | Default | Description |
|----------|---------|-------------|
| `PORT` | 3000 | Port server backend |
| `NODE_ENV` | development | Environment mode |
| `DB_HOST` | localhost | Host database MySQL |
| `DB_USER` | root | Username database |
| `DB_PASSWORD` | *(kosong)* | Password database |
| `DB_NAME` | TAPAM | Nama database |

---

## 🎯 Keuntungan Menggunakan .env

### 1. **Security** 🔒
- Password dan kredensial tidak di-hardcode di kode
- File `.env` tidak masuk ke git repository
- Setiap developer bisa punya konfigurasi sendiri

### 2. **Flexibility** 🔄
- Ganti konfigurasi tanpa edit kode
- Berbeda konfigurasi untuk development dan production
- Easy deployment ke server

### 3. **Best Practice** ✅
- Industry standard
- Professional approach
- Portfolio-ready

---

## 🔍 Cara Kerjanya

### Di `config/database.js`:

**Before (Hardcoded):**
```javascript
const db = mysql.createConnection({
  host: 'localhost',
  user: 'root',
  password: '',
  database: 'TAPAM'
});
```

**After (Using .env):**
```javascript
require('dotenv').config();

const db = mysql.createConnection({
  host: process.env.DB_HOST || 'localhost',
  user: process.env.DB_USER || 'root',
  password: process.env.DB_PASSWORD || '',
  database: process.env.DB_NAME || 'TAPAM'
});
```

**Benefits:**
- ✅ Nilai dibaca dari file `.env`
- ✅ Ada fallback default jika `.env` tidak ada
- ✅ Mudah ganti konfigurasi

---

## 🚀 Deployment Tips

### Development (Laptop)
```env
PORT=3000
NODE_ENV=development
DB_HOST=localhost
DB_USER=root
DB_PASSWORD=
DB_NAME=TAPAM
```

### Production (Server)
```env
PORT=5000
NODE_ENV=production
DB_HOST=production-db-server.com
DB_USER=prod_user
DB_PASSWORD=super_secure_password_123
DB_NAME=TAPAM_PRODUCTION
```

Cukup ganti file `.env`, **tidak perlu edit kode**! 🎉

---

## ⚠️ Important Notes

> [!CAUTION]
> **JANGAN** commit file `.env` ke git repository!
> File `.env` berisi kredensial sensitif seperti password database.

> [!TIP]
> Gunakan `.env.example` sebagai template untuk developer lain
> yang akan setup project ini.

> [!NOTE]
> File `.gitignore` sudah dikonfigurasi untuk mengabaikan `.env`

---

## 🛠️ Troubleshooting

### Error: Cannot find module 'dotenv'

**Solution:**
```bash
npm install dotenv
```

### Environment variables tidak terbaca

**Check:**
1. File `.env` ada di folder `backend/` (bukan di root)
2. Format di `.env` benar (tidak ada spasi di sekitar `=`)
3. Server sudah di-restart setelah edit `.env`

**Correct format:**
```env
DB_HOST=localhost          # ✅ Correct
DB_HOST = localhost        # ❌ Wrong (ada spasi)
DB_HOST= "localhost"       # ❌ Wrong (tidak perlu quotes)
```

---

## 📚 Referensi

- [dotenv documentation](https://www.npmjs.com/package/dotenv)
- [Environment Variables Best Practices](https://12factor.net/config)

---

**Backend StockNGo sekarang menggunakan environment variables untuk konfigurasi yang lebih aman dan professional!** 🔐
