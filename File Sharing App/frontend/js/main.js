async function fetchFiles() {
  const res = await fetch('http://localhost:5000/api/files');
  const files = await res.json();

  const list = document.getElementById('file-list');
  files.forEach(file => {
    const div = document.createElement('div');
    div.innerHTML = `<a href="http://localhost:5000/api/files/${file._id}/download">${file.originalname}</a>`;
    list.appendChild(div);
  });
}

fetchFiles();
