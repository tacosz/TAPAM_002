const db = require('../config/database');

const getDashboard = (req, res) => {
    const queryProduk = 'SELECT COUNT(*) as total FROM produk';
    const queryPengirim = 'SELECT COUNT(*) as total FROM pengirim';
    const queryPengiriman = 'SELECT COUNT(*) as total FROM pengiriman';

    Promise.all([
        new Promise((resolve, reject) => {
            db.query(queryProduk, (err, results) => {
                if (err) reject(err);
                else resolve(results[0].total);
            });
        }),
        new Promise((resolve, reject) => {
            db.query(queryPengirim, (err, results) => {
                if (err) reject(err);
                else resolve(results[0].total);
            });
        }),
        new Promise((resolve, reject) => {
            db.query(queryPengiriman, (err, results) => {
                if (err) reject(err);
                else resolve(results[0].total);
            });
        })
    ])
        .then(([totalProduk, totalPengirim, totalPengiriman]) => {
            res.json({
                success: true,
                message: 'Data dashboard berhasil dimuat',
                data: {
                    total_produk: totalProduk,
                    total_pengirim: totalPengirim,
                    total_pengiriman: totalPengiriman
                }
            });
        })
        .catch(err => {
            console.error('Error dashboard:', err);
            res.status(500).json({
                success: false,
                message: 'Terjadi kesalahan saat mengambil data dashboard'
            });
        });
};

module.exports = { getDashboard };
