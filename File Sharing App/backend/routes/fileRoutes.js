const express = require('express');
const router = express.Router();
const { uploadFile, getFiles, downloadFile } = require('../controllers/fileController');
const upload = require('../middleware/upload');

router.post('/upload', upload.single('file'), uploadFile);
router.get('/', getFiles);
router.get('/:id/download', downloadFile);

module.exports = router;
