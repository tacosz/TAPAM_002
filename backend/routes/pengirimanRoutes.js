const express = require('express');
const router = express.Router();
const {
    getAllPengiriman,
    createPengiriman,
    updatePengiriman,
    deletePengiriman
} = require('../controllers/pengirimanController');

router.get('/pengiriman', getAllPengiriman);
router.post('/pengiriman', createPengiriman);
router.put('/pengiriman/:id', updatePengiriman);
router.delete('/pengiriman/:id', deletePengiriman);

module.exports = router;
