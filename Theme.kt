package com.example.bencanasiaga.ui

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

// Palet warna: 墨绿色 / 凤凰花红 / 雾光灰 / 古木褐
val Hijau = Color(0xFF335749)   // Hijau tinta  (#335749)
val Merah = Color(0xFFC9432D)   // Merah bunga flamboyan (#C9432D)
val Kabut = Color(0xFFD6D0C4)   // Abu kabut (#D6D0C4)
val Kayu = Color(0xFF4B4038)    // Cokelat kayu tua (#4B4038)
val Krem = Color(0xFFE8E4DB)    // turunan abu kabut yang lebih terang, untuk kartu

private val SiagaColors = lightColorScheme(
    primary = Hijau, onPrimary = Kabut,
    secondary = Merah, onSecondary = Color.White,
    tertiary = Kayu, onTertiary = Kabut,
    background = Kabut, onBackground = Kayu,
    surface = Kabut, onSurface = Kayu,
    surfaceVariant = Krem, onSurfaceVariant = Kayu,
    error = Merah, onError = Color.White,
    outline = Kayu
)

@Composable
fun SiagaTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = SiagaColors, content = content)
}

@Composable
fun AppCard(modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) {
    Card(modifier = modifier, colors = CardDefaults.cardColors(containerColor = Krem, contentColor = Kayu), content = content)
}
