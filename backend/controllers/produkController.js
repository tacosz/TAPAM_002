const db = require('../config/database');

const getAllProduk = (req, res) => {
    const query = 'SELECT * FROM produk ORDER BY id_produk DESC';
    db.query(query, (err, results) => {
        if (err) {
            console.error('Error get produk:', err);
            return res.status(500).json({
                success: false,
                message: 'Gagal mengambil data produk'
            });
        }
        res.json({
            success: true,
            message: 'Data produk berhasil dimuat',
            data: results
        });
    });
};

const getProdukById = (req, res) => {
    const { id } = req.params;
    const query = 'SELECT * FROM produk WHERE id_produk = ?';

    db.query(query, [id], (err, results) => {
        if (err) {
            console.error('Error get produk detail:', err);
            return res.status(500).json({
                success: false,
                message: 'Gagal mengambil detail produk'
            });
        }
        if (results.length === 0) {
            return res.status(404).json({
                success: false,
                message: 'Produk tidak ditemukan'
            });
        }
        res.json({
            success: true,
            message: 'Detail produk berhasil dimuat',
            data: results[0]
        });
    });
};

const createProduk = (req, res) => {
    const { nama_produk, jumlah_produk } = req.body;

    if (!nama_produk || jumlah_produk === undefined) {
        return res.status(400).json({
            success: false,
            message: 'Nama produk dan jumlah produk harus diisi'
        });
    }

    const query = 'INSERT INTO produk (nama_produk, jumlah_produk) VALUES (?, ?)';

    db.query(query, [nama_produk, jumlah_produk], (err, result) => {
        if (err) {
            console.error('Error insert produk:', err);
            return res.status(500).json({
                success: false,
                message: 'Gagal menambah produk'
            });
        }
        res.status(201).json({
            success: true,
            message: 'Produk berhasil ditambahkan',
            data: {
                id_produk: result.insertId,
                nama_produk,
                jumlah_produk
            }
        });
    });
};

const updateProduk = (req, res) => {
    const { id } = req.params;
    const { nama_produk, jumlah_produk } = req.body;

    if (!nama_produk || jumlah_produk === undefined) {
        return res.status(400).json({
            success: false,
            message: 'Nama produk dan jumlah produk harus diisi'
        });
    }

    const query = 'UPDATE produk SET nama_produk = ?, jumlah_produk = ? WHERE id_produk = ?';

    db.query(query, [nama_produk, jumlah_produk, id], (err, result) => {
        if (err) {
            console.error('Error update produk:', err);
            return res.status(500).json({
                success: false,
                message: 'Gagal mengupdate produk'
            });
        }
        if (result.affectedRows === 0) {
            return res.status(404).json({
                success: false,
                message: 'Produk tidak ditemukan'
            });
        }
        res.json({
            success: true,
            message: 'Produk berhasil diupdate'
        });
    });
};

const deleteProduk = (req, res) => {
    const { id } = req.params;
    const query = 'DELETE FROM produk WHERE id_produk = ?';

    db.query(query, [id], (err, result) => {
        if (err) {
            console.error('Error delete produk:', err);
            return res.status(500).json({
                success: false,
                message: 'Gagal menghapus produk'
            });
        }
        if (result.affectedRows === 0) {
            return res.status(404).json({
                success: false,
                message: 'Produk tidak ditemukan'
            });
        }
        res.json({
            success: true,
            message: 'Produk berhasil dihapus'
        });
    });
};

module.exports = {
    getAllProduk,
    getProdukById,
    createProduk,
    updateProduk,
    deleteProduk
};
