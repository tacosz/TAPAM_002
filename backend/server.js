const express = require('express');
const bodyParser = require('body-parser');
const cors = require('cors');

require('./config/database');

const authRoutes = require('./routes/authRoutes');
const dashboardRoutes = require('./routes/dashboardRoutes');
const produkRoutes = require('./routes/produkRoutes');
const pengirimRoutes = require('./routes/pengirimRoutes');
const pengirimanRoutes = require('./routes/pengirimanRoutes');

const app = express();
const PORT = 3000;

app.use(cors());
app.use(bodyParser.json());
app.use(bodyParser.urlencoded({ extended: true }));

app.use('/api', authRoutes);
app.use('/api', dashboardRoutes);
app.use('/api', produkRoutes);
app.use('/api', pengirimRoutes);
app.use('/api', pengirimanRoutes);

app.get('/', (req, res) => {
    res.json({
        success: true,
        message: 'StockNGo Backend API',
        version: '2.0.0',
        endpoints: {
            auth: 'POST /api/login',
            dashboard: 'GET /api/dashboard',
            produk: 'GET|POST|PUT|DELETE /api/produk',
            pengirim: 'GET|POST|PUT|DELETE /api/pengirim',
            pengiriman: 'GET|POST|PUT|DELETE /api/pengiriman'
        }
    });
});

app.listen(PORT, () => {
    console.log('========================================');
    console.log('🚀 StockNGo Backend Server Running!');
    console.log(`📡 Server: http://localhost:${PORT}`);
    console.log(`📊 Database: TAPAM (MySQL)`);
    console.log('========================================');
    console.log('Available Endpoints:');
    console.log('  POST   /api/login');
    console.log('  GET    /api/dashboard');
    console.log('  CRUD   /api/produk');
    console.log('  CRUD   /api/pengirim');
    console.log('  CRUD   /api/pengiriman');
    console.log('========================================');
});

process.on('SIGINT', () => {
    console.log('\n⏹️  Shutting down server...');
    const db = require('./config/database');
    db.end((err) => {
        if (err) {
            console.error('Error closing database:', err);
        } else {
            console.log('✅ Database connection closed');
        }
        process.exit(0);
    });
});
