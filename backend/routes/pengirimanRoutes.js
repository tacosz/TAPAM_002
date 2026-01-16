const express = require('express');
const router = express.Router();
const {
    getAllPengiriman,
    getPengirimanById,
    createPengiriman,
    updatePengiriman,
    deletePengiriman
} = require('../controllers/pengirimanController');

router.get('/pengiriman', getAllPengiriman);
router.get('/pengiriman/:id', getPengirimanById);
router.post('/pengiriman', createPengiriman);
router.put('/pengiriman/:id', updatePengiriman);
router.delete('/pengiriman/:id', deletePengiriman);

module.exports = router;
