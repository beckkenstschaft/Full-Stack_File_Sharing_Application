const File = require('../models/File');

exports.uploadFile = async (req, res) => {
  const file = new File(req.file);
  await file.save();
  res.status(200).json({ message: 'File uploaded successfully', file });
};

exports.getFiles = async (req, res) => {
  const files = await File.find();
  res.status(200).json(files);
};

exports.downloadFile = async (req, res) => {
  const file = await File.findById(req.params.id);
  if (!file) return res.status(404).json({ message: 'File not found' });
  res.download(file.path, file.originalname);
};
