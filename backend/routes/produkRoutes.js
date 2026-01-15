const express = require('express');
const router = express.Router();
const {
    getAllProduk,
    getProdukById,
    createProduk,
    updateProduk,
    deleteProduk
} = require('../controllers/produkController');

router.get('/produk', getAllProduk);
router.get('/produk/:id', getProdukById);
router.post('/produk', createProduk);
router.put('/produk/:id', updateProduk);
router.delete('/produk/:id', deleteProduk);

module.exports = router;
