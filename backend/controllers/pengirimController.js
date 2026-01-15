const db = require('../config/database');

const getAllPengirim = (req, res) => {
    const query = 'SELECT * FROM pengirim ORDER BY id_pengirim DESC';
    db.query(query, (err, results) => {
        if (err) {
            console.error('Error get pengirim:', err);
            return res.status(500).json({
                success: false,
                message: 'Gagal mengambil data pengirim'
            });
        }
        res.json({
            success: true,
            message: 'Data pengirim berhasil dimuat',
            data: results
        });
    });
};

const getPengirimById = (req, res) => {
    const { id } = req.params;
    const query = 'SELECT * FROM pengirim WHERE id_pengirim = ?';

    db.query(query, [id], (err, results) => {
        if (err) {
            console.error('Error get pengirim detail:', err);
            return res.status(500).json({
                success: false,
                message: 'Gagal mengambil detail pengirim'
            });
        }
        if (results.length === 0) {
            return res.status(404).json({
                success: false,
                message: 'Pengirim tidak ditemukan'
            });
        }
        res.json({
            success: true,
            message: 'Detail pengirim berhasil dimuat',
            data: results[0]
        });
    });
};

const createPengirim = (req, res) => {
    const { nama_pengirim, no_telp } = req.body;

    if (!nama_pengirim || !no_telp) {
        return res.status(400).json({
            success: false,
            message: 'Nama pengirim dan nomor telepon harus diisi'
        });
    }

    const query = 'INSERT INTO pengirim (nama_pengirim, no_telp) VALUES (?, ?)';

    db.query(query, [nama_pengirim, no_telp], (err, result) => {
        if (err) {
            console.error('Error insert pengirim:', err);
            return res.status(500).json({
                success: false,
                message: 'Gagal menambah pengirim'
            });
        }
        res.status(201).json({
            success: true,
            message: 'Pengirim berhasil ditambahkan',
            data: {
                id_pengirim: result.insertId,
                nama_pengirim,
                no_telp
            }
        });
    });
};

const updatePengirim = (req, res) => {
    const { id } = req.params;
    const { nama_pengirim, no_telp } = req.body;

    if (!nama_pengirim || !no_telp) {
        return res.status(400).json({
            success: false,
            message: 'Nama pengirim dan nomor telepon harus diisi'
        });
    }

    const query = 'UPDATE pengirim SET nama_pengirim = ?, no_telp = ? WHERE id_pengirim = ?';

    db.query(query, [nama_pengirim, no_telp, id], (err, result) => {
        if (err) {
            console.error('Error update pengirim:', err);
            return res.status(500).json({
                success: false,
                message: 'Gagal mengupdate pengirim'
            });
        }
        if (result.affectedRows === 0) {
            return res.status(404).json({
                success: false,
                message: 'Pengirim tidak ditemukan'
            });
        }
        res.json({
            success: true,
            message: 'Pengirim berhasil diupdate'
        });
    });
};

const deletePengirim = (req, res) => {
    const { id } = req.params;
    const query = 'DELETE FROM pengirim WHERE id_pengirim = ?';

    db.query(query, [id], (err, result) => {
        if (err) {
            console.error('Error delete pengirim:', err);
            return res.status(500).json({
                success: false,
                message: 'Gagal menghapus pengirim'
            });
        }
        if (result.affectedRows === 0) {
            return res.status(404).json({
                success: false,
                message: 'Pengirim tidak ditemukan'
            });
        }
        res.json({
            success: true,
            message: 'Pengirim berhasil dihapus'
        });
    });
};

module.exports = {
    getAllPengirim,
    getPengirimById,
    createPengirim,
    updatePengirim,
    deletePengirim
};
