const express = require('express');
const router = express.Router();
const {
    getAllPengirim,
    getPengirimById,
    createPengirim,
    updatePengirim,
    deletePengirim
} = require('../controllers/pengirimController');

router.get('/pengirim', getAllPengirim);
router.get('/pengirim/:id', getPengirimById);
router.post('/pengirim', createPengirim);
router.put('/pengirim/:id', updatePengirim);
router.delete('/pengirim/:id', deletePengirim);

module.exports = router;
