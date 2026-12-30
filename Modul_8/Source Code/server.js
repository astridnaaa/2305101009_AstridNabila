
const express = require('express');
const fs = require('fs');
const path = require('path');

const app = express();
const port = 3000;

app.use(express.json());

// Lokasi penyimpanan data
const dataFile = path.join(__dirname, 'data.json');

// Membaca data dari JSON
function readData() {
    if (!fs.existsSync(dataFile)) {
        fs.writeFileSync(dataFile, JSON.stringify([]));
    }

    return JSON.parse(fs.readFileSync(dataFile, 'utf8'));
}

// Menyimpan data ke JSON
function saveData(data) {
    fs.writeFileSync(dataFile, JSON.stringify(data, null, 2));
}

// GET: Mengambil semua data
app.get('/api/data', (req, res) => {
    const data = readData();

    res.json({
        message: 'Data berhasil diambil',
        data: data
    });
});

// POST: Menambahkan data
app.post('/api/data', (req, res) => {
    const { name } = req.body;

    if (!name || !name.trim()) {
        return res.status(400).json({
            message: 'Nama tidak boleh kosong'
        });
    }

    const data = readData();

    data.push({
        id: Date.now(),
        name: name.trim()
    });

    saveData(data);

    res.json({
        message: `Data berhasil ditambahkan: ${name}`,
        data: data
    });
});

// PUT: Mengubah data
app.put('/api/data/:id', (req, res) => {
    const data = readData();
    const id = Number(req.params.id);
    const { name } = req.body;

    const index = data.findIndex(item => item.id === id);

    if (index === -1) {
        return res.status(404).json({
            message: 'Data tidak ditemukan'
        });
    }

    if (!name || !name.trim()) {
        return res.status(400).json({
            message: 'Nama tidak boleh kosong'
        });
    }

    data[index].name = name.trim();
    saveData(data);

    res.json({
        message: 'Data berhasil diubah',
        data: data[index]
    });
});

// DELETE: Menghapus data
app.delete('/api/data/:id', (req, res) => {
    const data = readData();
    const id = Number(req.params.id);

    const newData = data.filter(item => item.id !== id);

    if (newData.length === data.length) {
        return res.status(404).json({
            message: 'Data tidak ditemukan'
        });
    }

    saveData(newData);

    res.json({
        message: 'Data berhasil dihapus'
    });
});

// Menjalankan server
app.listen(port, '0.0.0.0', () => {
    console.log(`Server running at http://localhost:${port}`);
});
