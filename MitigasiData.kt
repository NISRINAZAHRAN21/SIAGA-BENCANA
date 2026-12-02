package com.example.bencanasiaga.data

data class Mitigasi(
    val judul: String, val ikon: String, val ringkasan: String,
    val sebelum: List<String>, val saat: List<String>, val sesudah: List<String>
)

data class Kontak(val kategori: String, val nama: String, val nomor: String, val ket: String)

val daftarKontak = listOf(
    Kontak("Darurat Umum", "Layanan Darurat Terpadu", "112", "Gratis, 24 jam, terhubung ke polisi, damkar, dan ambulans"),
    Kontak("Penyelamatan & Bencana", "Basarnas (SAR Nasional)", "115", "Pencarian & pertolongan: tertimbun, orang hanyut, kecelakaan laut/udara"),
    Kontak("Penyelamatan & Bencana", "Pemadam Kebakaran (Damkar)", "113", "Kebakaran bangunan/lahan dan penyelamatan (di beberapa daerah juga 1131)"),
    Kontak("Penyelamatan & Bencana", "BNPB", "117", "Pengaduan & koordinasi penanggulangan bencana"),
    Kontak("Penyelamatan & Bencana", "Posko Bencana Alam", "129", "Informasi posko bencana alam"),
    Kontak("Penyelamatan & Bencana", "Posko Kewaspadaan Nasional", "122", "Informasi dan koordinasi kewaspadaan nasional"),
    Kontak("Medis", "Ambulans (Kemenkes)", "118", "Pertolongan medis dan pasien kritis"),
    Kontak("Medis", "Ambulans (Kemenkes)", "119", "Pertolongan medis dan pasien kritis"),
    Kontak("Keamanan", "Polisi", "110", "Kejahatan, ketertiban, kecelakaan lalu lintas"),
    Kontak("Lainnya", "PLN (gangguan listrik)", "123", "Kabel putus atau listrik membahayakan saat bencana"),
)

val daftarMitigasi = listOf(
    Mitigasi("Gempa Bumi", "🌋", "Getaran akibat pelepasan energi di dalam bumi.",
        listOf("Kenali jalur dan titik kumpul evakuasi", "Amankan lemari/rak tinggi ke dinding", "Siapkan tas siaga bencana (air, senter, P3K, dokumen)"),
        listOf("Lindungi kepala: berlindung di bawah meja kokoh", "Jauhi kaca, lemari, dan benda yang bisa jatuh", "Jika di luar, menjauh dari gedung, tiang, dan pohon", "Jangan gunakan lift"),
        listOf("Waspada gempa susulan", "Periksa cedera dan kerusakan bangunan", "Matikan listrik dan gas jika ada kebocoran", "Pantau informasi resmi BMKG/BNPB")),
    Mitigasi("Tsunami", "🌊", "Gelombang laut besar akibat gempa dasar laut, longsor, atau letusan.",
        listOf("Kenali jalur dan tempat evakuasi tsunami", "Pahami tanda alam: gempa kuat/lama, air laut surut tiba-tiba"),
        listOf("Segera menuju tempat tinggi tanpa menunggu peringatan", "Jauhi pantai dan muara sungai", "Jangan kembali sebelum ada pernyataan aman dari pihak berwenang"),
        listOf("Tetap di tempat aman, gelombang bisa datang berulang", "Hindari air banjir yang mungkin tercemar", "Ikuti arahan petugas")),
    Mitigasi("Banjir", "🌧️", "Meluapnya air akibat hujan deras, sungai meluap, atau drainase buruk.",
        listOf("Jangan buang sampah ke sungai/saluran", "Pantau prakiraan cuaca dan peringatan dini", "Simpan dokumen penting di wadah kedap air"),
        listOf("Matikan listrik dan gas", "Mengungsi ke tempat tinggi", "Jangan berjalan/berkendara menembus arus banjir"),
        listOf("Bersihkan rumah dengan sarung tangan dan sepatu", "Waspadai penyakit (diare, leptospirosis)", "Periksa instalasi listrik sebelum dinyalakan")),
    Mitigasi("Tanah Longsor", "⛰️", "Pergerakan tanah/batuan menuruni lereng, sering dipicu hujan lebat.",
        listOf("Hindari membangun di bawah/atas lereng curam", "Tanam vegetasi berakar kuat", "Waspadai retakan tanah dan mata air keruh"),
        listOf("Segera menjauh dari jalur longsor, ke arah tegak lurus", "Peringatkan warga sekitar", "Jangan menyeberangi area longsoran"),
        listOf("Tetap waspada longsor susulan", "Laporkan ke BPBD/BNPB", "Jangan kembali ke zona rawan sebelum dinyatakan aman")),
    Mitigasi("Gunung Meletus", "🌋", "Erupsi material vulkanik: abu, lava, awan panas, lahar.",
        listOf("Kenali status aktivitas gunung (Normal–Awas)", "Siapkan masker, kacamata pelindung, dan jalur evakuasi"),
        listOf("Patuhi radius aman dan rekomendasi PVMBG", "Gunakan masker dan pelindung mata", "Hindari lembah/aliran sungai (risiko lahar)"),
        listOf("Bersihkan abu dari atap agar tidak roboh", "Jangan kembali sebelum status diturunkan", "Waspadai lahar saat hujan")),
    Mitigasi("Kebakaran Hutan & Lahan", "🔥", "Terbakarnya hutan/lahan, menimbulkan kabut asap.",
        listOf("Jangan membuka lahan dengan membakar", "Laporkan titik api ke petugas"),
        listOf("Gunakan masker N95, kurangi aktivitas luar ruang", "Tutup ventilasi rumah", "Evakuasi bagi kelompok rentan bila ISPU tidak sehat"),
        listOf("Periksa kesehatan pernapasan", "Bantu pemadaman bersama petugas, bukan sendirian")),
)
