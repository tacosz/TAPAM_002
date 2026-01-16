const db = require('../config/database');

const getAllPengiriman = (req, res) => {
    const query = `
        SELECT 
            pg.id_pengiriman,
            pg.id_produk,
            p.nama_produk,
            pg.id_pengirim,
            pen.nama_pengirim,
            pg.jumlah_dikirim,
            pg.tanggal_pengiriman
        FROM pengiriman pg
        INNER JOIN produk p ON pg.id_produk = p.id_produk
        INNER JOIN pengirim pen ON pg.id_pengirim = pen.id_pengirim
        ORDER BY pg.tanggal_pengiriman DESC
    `;

    db.query(query, (err, results) => {
        if (err) {
            console.error('Error get pengiriman:', err);
            return res.status(500).json({
                success: false,
                message: 'Gagal mengambil data pengiriman'
            });
        }
        res.json({
            success: true,
            message: 'Data pengiriman berhasil dimuat',
            data: results
        });
    });
};

const getPengirimanById = (req, res) => {
    const { id } = req.params;
    const query = `
        SELECT 
            pg.id_pengiriman,
            pg.id_produk,
            p.nama_produk,
            pg.id_pengirim,
            pen.nama_pengirim,
            pg.jumlah_dikirim,
            pg.tanggal_pengiriman
        FROM pengiriman pg
        INNER JOIN produk p ON pg.id_produk = p.id_produk
        INNER JOIN pengirim pen ON pg.id_pengirim = pen.id_pengirim
        WHERE pg.id_pengiriman = ?
    `;

    db.query(query, [id], (err, results) => {
        if (err) {
            console.error('Error get pengiriman detail:', err);
            return res.status(500).json({
                success: false,
                message: 'Gagal mengambil detail pengiriman'
            });
        }
        if (results.length === 0) {
            return res.status(404).json({
                success: false,
                message: 'Data pengiriman tidak ditemukan'
            });
        }
        res.json({
            success: true,
            message: 'Detail pengiriman berhasil dimuat',
            data: results[0]
        });
    });
};

const createPengiriman = (req, res) => {
    const { id_produk, id_pengirim, jumlah_dikirim } = req.body;

    if (!id_produk || !id_pengirim || !jumlah_dikirim) {
        return res.status(400).json({
            success: false,
            message: 'ID produk, ID pengirim, dan jumlah dikirim harus diisi'
        });
    }

    if (jumlah_dikirim <= 0) {
        return res.status(400).json({
            success: false,
            message: 'Jumlah dikirim harus lebih dari 0'
        });
    }

    db.beginTransaction((err) => {
        if (err) {
            console.error('Error begin transaction:', err);
            return res.status(500).json({
                success: false,
                message: 'Gagal memulai transaksi'
            });
        }

        const checkStockQuery = 'SELECT jumlah_produk, nama_produk FROM produk WHERE id_produk = ?';
        db.query(checkStockQuery, [id_produk], (err, results) => {
            if (err) {
                return db.rollback(() => {
                    console.error('Error check stock:', err);
                    res.status(500).json({
                        success: false,
                        message: 'Gagal mengecek stok produk'
                    });
                });
            }

            if (results.length === 0) {
                return db.rollback(() => {
                    res.status(404).json({
                        success: false,
                        message: 'Produk tidak ditemukan'
                    });
                });
            }

            const currentStock = results[0].jumlah_produk;
            const productName = results[0].nama_produk;

            if (currentStock < jumlah_dikirim) {
                return db.rollback(() => {
                    res.status(400).json({
                        success: false,
                        message: `Stok tidak cukup. Stok tersedia: ${currentStock}, Diminta: ${jumlah_dikirim}`
                    });
                });
            }

            const updateStockQuery = 'UPDATE produk SET jumlah_produk = jumlah_produk - ? WHERE id_produk = ?';
            db.query(updateStockQuery, [jumlah_dikirim, id_produk], (err) => {
                if (err) {
                    return db.rollback(() => {
                        console.error('Error update stock:', err);
                        res.status(500).json({
                            success: false,
                            message: 'Gagal mengurangi stok produk'
                        });
                    });
                }

                const insertQuery = 'INSERT INTO pengiriman (id_produk, id_pengirim, jumlah_dikirim, tanggal_pengiriman) VALUES (?, ?, ?, NOW())';
                db.query(insertQuery, [id_produk, id_pengirim, jumlah_dikirim], (err, result) => {
                    if (err) {
                        return db.rollback(() => {
                            console.error('Error insert pengiriman:', err);
                            res.status(500).json({
                                success: false,
                                message: 'Gagal menambah data pengiriman'
                            });
                        });
                    }

                    db.commit((err) => {
                        if (err) {
                            return db.rollback(() => {
                                console.error('Error commit:', err);
                                res.status(500).json({
                                    success: false,
                                    message: 'Gagal menyimpan transaksi'
                                });
                            });
                        }

                        res.status(201).json({
                            success: true,
                            message: 'Pengiriman berhasil ditambahkan dan stok telah dikurangi',
                            data: {
                                id_pengiriman: result.insertId,
                                id_produk,
                                nama_produk: productName,
                                jumlah_dikirim,
                                stok_sebelum: currentStock,
                                stok_sesudah: currentStock - jumlah_dikirim
                            }
                        });
                    });
                });
            });
        });
    });
};

const updatePengiriman = (req, res) => {
    const { id } = req.params;
    const { id_produk, id_pengirim, jumlah_dikirim } = req.body;

    if (!id_produk || !id_pengirim || !jumlah_dikirim) {
        return res.status(400).json({
            success: false,
            message: 'ID produk, ID pengirim, dan jumlah dikirim harus diisi'
        });
    }

    if (jumlah_dikirim <= 0) {
        return res.status(400).json({
            success: false,
            message: 'Jumlah dikirim harus lebih dari 0'
        });
    }

    db.beginTransaction((err) => {
        if (err) {
            console.error('Error begin transaction:', err);
            return res.status(500).json({
                success: false,
                message: 'Gagal memulai transaksi'
            });
        }

        const getOldQuery = 'SELECT id_produk, jumlah_dikirim FROM pengiriman WHERE id_pengiriman = ?';
        db.query(getOldQuery, [id], (err, results) => {
            if (err) {
                return db.rollback(() => {
                    console.error('Error get old data:', err);
                    res.status(500).json({
                        success: false,
                        message: 'Gagal mengambil data lama'
                    });
                });
            }

            if (results.length === 0) {
                return db.rollback(() => {
                    res.status(404).json({
                        success: false,
                        message: 'Data pengiriman tidak ditemukan'
                    });
                });
            }

            const oldIdProduk = results[0].id_produk;
            const oldJumlah = results[0].jumlah_dikirim;

            const returnStockQuery = 'UPDATE produk SET jumlah_produk = jumlah_produk + ? WHERE id_produk = ?';
            db.query(returnStockQuery, [oldJumlah, oldIdProduk], (err) => {
                if (err) {
                    return db.rollback(() => {
                        console.error('Error return stock:', err);
                        res.status(500).json({
                            success: false,
                            message: 'Gagal mengembalikan stok lama'
                        });
                    });
                }

                const checkStockQuery = 'SELECT jumlah_produk FROM produk WHERE id_produk = ?';
                db.query(checkStockQuery, [id_produk], (err, results) => {
                    if (err) {
                        return db.rollback(() => {
                            console.error('Error check stock:', err);
                            res.status(500).json({
                                success: false,
                                message: 'Gagal mengecek stok baru'
                            });
                        });
                    }

                    if (results.length === 0) {
                        return db.rollback(() => {
                            res.status(404).json({
                                success: false,
                                message: 'Produk tidak ditemukan'
                            });
                        });
                    }

                    const currentStock = results[0].jumlah_produk;

                    if (currentStock < jumlah_dikirim) {
                        return db.rollback(() => {
                            res.status(400).json({
                                success: false,
                                message: `Stok tidak cukup. Stok tersedia: ${currentStock}, Diminta: ${jumlah_dikirim}`
                            });
                        });
                    }

                    const deductQuery = 'UPDATE produk SET jumlah_produk = jumlah_produk - ? WHERE id_produk = ?';
                    db.query(deductQuery, [jumlah_dikirim, id_produk], (err) => {
                        if (err) {
                            return db.rollback(() => {
                                console.error('Error deduct stock:', err);
                                res.status(500).json({
                                    success: false,
                                    message: 'Gagal mengurangi stok'
                                });
                            });
                        }

                        const updateQuery = 'UPDATE pengiriman SET id_produk = ?, id_pengirim = ?, jumlah_dikirim = ? WHERE id_pengiriman = ?';
                        db.query(updateQuery, [id_produk, id_pengirim, jumlah_dikirim, id], (err) => {
                            if (err) {
                                return db.rollback(() => {
                                    console.error('Error update pengiriman:', err);
                                    res.status(500).json({
                                        success: false,
                                        message: 'Gagal mengupdate pengiriman'
                                    });
                                });
                            }

                            db.commit((err) => {
                                if (err) {
                                    return db.rollback(() => {
                                        console.error('Error commit:', err);
                                        res.status(500).json({
                                            success: false,
                                            message: 'Gagal menyimpan transaksi'
                                        });
                                    });
                                }

                                res.json({
                                    success: true,
                                    message: 'Data pengiriman berhasil diupdate'
                                });
                            });
                        });
                    });
                });
            });
        });
    });
};

const deletePengiriman = (req, res) => {
    const { id } = req.params;

    db.beginTransaction((err) => {
        if (err) {
            console.error('Error begin transaction:', err);
            return res.status(500).json({
                success: false,
                message: 'Gagal memulai transaksi'
            });
        }

        const getDataQuery = 'SELECT id_produk, jumlah_dikirim FROM pengiriman WHERE id_pengiriman = ?';
        db.query(getDataQuery, [id], (err, results) => {
            if (err) {
                return db.rollback(() => {
                    console.error('Error get data:', err);
                    res.status(500).json({
                        success: false,
                        message: 'Gagal mengambil data pengiriman'
                    });
                });
            }

            if (results.length === 0) {
                return db.rollback(() => {
                    res.status(404).json({
                        success: false,
                        message: 'Data pengiriman tidak ditemukan'
                    });
                });
            }

            const idProduk = results[0].id_produk;
            const jumlahDikirim = results[0].jumlah_dikirim;

            const returnStockQuery = 'UPDATE produk SET jumlah_produk = jumlah_produk + ? WHERE id_produk = ?';
            db.query(returnStockQuery, [jumlahDikirim, idProduk], (err) => {
                if (err) {
                    return db.rollback(() => {
                        console.error('Error return stock:', err);
                        res.status(500).json({
                            success: false,
                            message: 'Gagal mengembalikan stok'
                        });
                    });
                }

                const deleteQuery = 'DELETE FROM pengiriman WHERE id_pengiriman = ?';
                db.query(deleteQuery, [id], (err) => {
                    if (err) {
                        return db.rollback(() => {
                            console.error('Error delete:', err);
                            res.status(500).json({
                                success: false,
                                message: 'Gagal menghapus pengiriman'
                            });
                        });
                    }

                    db.commit((err) => {
                        if (err) {
                            return db.rollback(() => {
                                console.error('Error commit:', err);
                                res.status(500).json({
                                    success: false,
                                    message: 'Gagal menyimpan transaksi'
                                });
                            });
                        }

                        res.json({
                            success: true,
                            message: 'Pengiriman berhasil dihapus dan stok telah dikembalikan'
                        });
                    });
                });
            });
        });
    });
};

module.exports = {
    getAllPengiriman,
    getPengirimanById,
    createPengiriman,
    updatePengiriman,
    deletePengiriman
};
