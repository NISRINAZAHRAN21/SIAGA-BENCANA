package com.example.bencanasiaga.ui

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bencanasiaga.data.daftarKontak

@Composable
fun DaruratScreen() {
    val ctx = LocalContext.current
    val grup = daftarKontak.groupBy { it.kategori }
    LazyColumn(contentPadding = PaddingValues(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        item {
            Text("Kontak Darurat & Petugas Bencana", fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Text("Tekan Telepon untuk membuka layar panggil. Nomor BPBD dan Damkar setempat bisa berbeda tiap daerah; cek situs pemerintah daerah Anda.", fontSize = 12.sp)
        }
        grup.forEach { (kat, list) ->
            item { Text(kat, fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(top = 8.dp)) }
            items(list) { k ->
                AppCard(Modifier.fillMaxWidth()) {
                    Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text(k.nama, fontWeight = FontWeight.SemiBold)
                            Text(k.nomor, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.secondary)
                            Text(k.ket, fontSize = 12.sp)
                        }
                        Button(
                            { runCatching { ctx.startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + k.nomor))) } },
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
                        ) { Text("📞 Telepon") }
                    }
                }
            }
        }
        item {
            AppCard(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(14.dp)) {
                    Text("Saat menelepon, sebutkan:", fontWeight = FontWeight.Bold)
                    Text("1. Lokasi persis (alamat, patokan)\n2. Jenis kejadian\n3. Jumlah dan kondisi korban\n4. Nama dan nomor telepon Anda\nJangan menutup telepon sebelum petugas mengizinkan.", fontSize = 14.sp)
                }
            }
        }
        item {
            Text("Isi tas siaga: air minum, makanan tahan lama, senter, baterai, P3K, obat pribadi, peluit, salinan dokumen, uang tunai, power bank.", fontSize = 13.sp)
        }
    }
}
