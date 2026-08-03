package com.example.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.AssetImage
import com.example.NoxViewModel
import com.example.ui.theme.*

// Colors based on the image
val BorderPurple = Color(0xFF6E00FF)
val BorderCyan = Color(0xFF00E5FF)
val BorderBlue = Color(0xFF007BFF)
val TextGray = Color(0xFFA0A0A0)

@Composable
fun HomeScreen(viewModel: NoxViewModel) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(bottom = 80.dp)
    ) {
        // Banner (Top)
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(2.5f)
                    .clip(RoundedCornerShape(12.dp))
                    .border(1.dp, BorderPurple, RoundedCornerShape(12.dp))
            ) {
                AssetImage("banner_home.png", "Banner", Modifier.fillMaxSize())
            }
        }

        // Profile & System Status
        item {
            Row(modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Max), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                // Profile
                CyberBox(modifier = Modifier.weight(1.3f).fillMaxHeight(), borderColor = BorderBlue) {
                    Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                        // Avatar
                        Box(
                            modifier = Modifier
                                .size(64.dp)
                                .clip(CyberShape())
                                .border(2.dp, BorderCyan, CyberShape())
                        ) {
                            AssetImage("icon_profil.png", "Avatar", Modifier.fillMaxSize())
                        }
                        Spacer(Modifier.width(12.dp))
                        Column {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text("REXXA VANDAL", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                Spacer(Modifier.width(4.dp))
                                Box(modifier = Modifier.size(12.dp).clip(CyberShape()).background(PlasmaViolet))
                            }
                            Text("LEVEL 87", color = TextGray, fontSize = 10.sp)
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text("RANK", color = TextGray, fontSize = 10.sp)
                                Spacer(Modifier.width(8.dp))
                                Text("CELESTIAL", color = PlasmaViolet, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            }
                            Spacer(Modifier.height(8.dp))
                            // XP Bar
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("XP 72.450 / 88.000", color = TextGray, fontSize = 8.sp)
                                Text("82%", color = Color.White, fontSize = 8.sp)
                            }
                            Box(modifier = Modifier.fillMaxWidth().height(4.dp).background(DarkPurple)) {
                                Box(modifier = Modifier.fillMaxHeight().fillMaxWidth(0.82f).background(PlasmaViolet))
                            }
                            Spacer(Modifier.height(8.dp))
                            // Badges
                            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                repeat(5) {
                                    Box(modifier = Modifier.size(20.dp).border(1.dp, BorderCyan, CircleShape))
                                }
                                Box(modifier = Modifier.size(20.dp).background(DarkNavy), contentAlignment = Alignment.Center) {
                                    Text("+12", color = CyberCyan, fontSize = 8.sp)
                                }
                            }
                        }
                    }
                }
                
                // System Status
                CyberBox(modifier = Modifier.weight(1f).fillMaxHeight(), borderColor = BorderCyan) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text("STATUS SISTEM", color = PlasmaViolet, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(8.dp))
                        StatusItem("SISTEM", "ONLINE", CyberCyan)
                        StatusItem("KEAMANAN", "AMAN", EmeraldNeon)
                        StatusItem("SINKRONISASI", "AKTIF", CyberCyan)
                        StatusItem("SERVER", "STABIL", QuantumOrange)
                    }
                }
            }
        }

        // Reactor Saldo & Stabilitas
        item {
            Row(modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Max), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                // Reactor
                CyberBox(modifier = Modifier.weight(1.5f).fillMaxHeight(), borderColor = PlasmaViolet) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(modifier = Modifier.size(12.dp).border(1.dp, PlasmaViolet))
                            Spacer(Modifier.width(8.dp))
                            Text("REACTOR SALDO", color = TextGray, fontSize = 10.sp)
                        }
                        Spacer(Modifier.height(16.dp))
                        Row {
                            Column(modifier = Modifier.weight(1f)) {
                                Text("TOTAL TABUNGAN", color = CyberCyan, fontSize = 10.sp)
                                Row(verticalAlignment = Alignment.Bottom) {
                                    Text("Rp ", color = EmeraldNeon, fontSize = 14.sp)
                                    Text("124.850.000", color = EmeraldNeon, fontSize = 24.sp, fontWeight = FontWeight.Black)
                                }
                                Spacer(Modifier.height(16.dp))
                                Text("AKSELERASI DANA AKTIF", color = CyberCyan, fontSize = 9.sp)
                                Text("BONUS +2.4% XP", color = QuantumOrange, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            }
                            // Reactor Graphic
                            Box(modifier = Modifier.size(80.dp), contentAlignment = Alignment.Center) {
                                Canvas(modifier = Modifier.fillMaxSize()) {
                                    drawCircle(EmeraldNeon.copy(alpha=0.2f), radius = size.minDimension / 2)
                                    drawCircle(EmeraldNeon, style = Stroke(width = 2.dp.toPx()), radius = size.minDimension / 2.5f)
                                    drawCircle(EmeraldNeon, style = Stroke(width = 4.dp.toPx(), pathEffect = androidx.compose.ui.graphics.PathEffect.dashPathEffect(floatArrayOf(10f, 10f))), radius = size.minDimension / 3f)
                                    drawCircle(Color.White, radius = size.minDimension / 8f)
                                    drawCircle(EmeraldNeon, radius = size.minDimension / 6f, blendMode = androidx.compose.ui.graphics.BlendMode.Plus)
                                }
                            }
                        }
                    }
                }
                
                // Stabilitas
                CyberBox(modifier = Modifier.weight(1f).fillMaxHeight(), borderColor = CyberCyan) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text("STABILITAS FINANSIAL", color = TextGray, fontSize = 10.sp)
                        Text("94%", color = CyberCyan, fontSize = 32.sp, fontWeight = FontWeight.Black)
                        // Graphs
                        Canvas(modifier = Modifier.fillMaxWidth().height(24.dp).padding(vertical = 4.dp)) {
                            val path = Path()
                            path.moveTo(0f, size.height/2)
                            path.lineTo(size.width * 0.2f, size.height/2)
                            path.lineTo(size.width * 0.3f, 0f)
                            path.lineTo(size.width * 0.4f, size.height)
                            path.lineTo(size.width * 0.5f, size.height/2)
                            path.lineTo(size.width, size.height/2)
                            drawPath(path, EmeraldNeon, style = Stroke(width = 2f))
                        }
                        Spacer(Modifier.height(8.dp))
                        Row(modifier = Modifier.fillMaxWidth().height(24.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.Bottom) {
                            val heights = listOf(0.4f, 0.6f, 0.5f, 0.8f, 0.9f, 0.7f, 1f, 0.8f)
                            heights.forEach { h ->
                                Box(modifier = Modifier.width(6.dp).fillMaxHeight(h).background(Brush.verticalGradient(listOf(CyberCyan, BorderBlue))))
                            }
                        }
                    }
                }
            }
        }

        // Action Buttons
        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                ActionBtn(Modifier.weight(1f), "TAMBAH\nTABUNGAN", "icon_tabungan.png", EmeraldNeon)
                ActionBtn(Modifier.weight(1f), "TARIK\nDANA", "icon_transfer.png", QuantumOrange)
                ActionBtn(Modifier.weight(1f), "TRANSFER", "icon_transfer.png", CyberCyan)
                ActionBtn(Modifier.weight(1f), "TARGET", "icon_target.png", PlasmaViolet)
            }
        }

        // Target Aktif
        item {
            CyberBox(modifier = Modifier.fillMaxWidth(), borderColor = EmeraldNeon) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(modifier = Modifier.size(12.dp).border(1.dp, EmeraldNeon))
                        Spacer(Modifier.width(8.dp))
                        Text("TARGET AKTIF", color = TextGray, fontSize = 10.sp)
                    }
                    Spacer(Modifier.height(16.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        // Circular Progress
                        Box(modifier = Modifier.size(80.dp), contentAlignment = Alignment.Center) {
                            Canvas(modifier = Modifier.fillMaxSize()) {
                                drawArc(Color.DarkGray, 0f, 360f, false, style = Stroke(8.dp.toPx()))
                                drawArc(Brush.sweepGradient(listOf(PlasmaViolet, EmeraldNeon, CyberCyan, PlasmaViolet)), -90f, 360f * 0.71f, false, style = Stroke(8.dp.toPx(), cap = StrokeCap.Round))
                            }
                            Text("71%", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        }
                        Spacer(Modifier.width(16.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text("LAPTOP GAMING", color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                                Spacer(Modifier.width(8.dp))
                                Box(modifier = Modifier.border(1.dp, QuantumOrange, RoundedCornerShape(4.dp)).padding(horizontal = 4.dp, vertical = 2.dp)) {
                                    Text("PRIORITAS", color = QuantumOrange, fontSize = 8.sp)
                                }
                            }
                            Spacer(Modifier.height(4.dp))
                            Row {
                                Text("Rp 8.500.000", color = EmeraldNeon, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                Text(" / Rp 12.000.000", color = TextGray, fontSize = 12.sp)
                            }
                            Spacer(Modifier.height(8.dp))
                            Box(modifier = Modifier.fillMaxWidth().height(4.dp).background(DarkPurple)) {
                                Box(modifier = Modifier.fillMaxHeight().fillMaxWidth(0.71f).background(EmeraldNeon))
                            }
                            Spacer(Modifier.height(8.dp))
                            Row {
                                Text("📅 ESTIMASI SELESAI", color = CyberCyan, fontSize = 9.sp)
                                Spacer(Modifier.width(16.dp))
                                Text("🗓️ 3 BULAN LAGI", color = CyberCyan, fontSize = 9.sp)
                            }
                        }
                        // Laptop Image placeholder
                        Box(modifier = Modifier.size(80.dp).background(Color.Transparent), contentAlignment = Alignment.Center) {
                            // Using a simple canvas representation of a laptop for now
                            Canvas(modifier = Modifier.fillMaxSize()) {
                                // Screen
                                drawRect(CyberCyan.copy(alpha=0.2f), topLeft = Offset(10f, 20f), size = Size(60f, 40f))
                                drawRect(CyberCyan, topLeft = Offset(10f, 20f), size = Size(60f, 40f), style = Stroke(2f))
                                // Base
                                val path = Path()
                                path.moveTo(5f, 60f)
                                path.lineTo(75f, 60f)
                                path.lineTo(80f, 65f)
                                path.lineTo(0f, 65f)
                                path.close()
                                drawPath(path, CyberCyan)
                            }
                        }
                    }
                }
            }
        }

        // Statistik & Skor
        item {
            Row(modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Max), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                // Statistik
                CyberBox(modifier = Modifier.weight(1f).fillMaxHeight(), borderColor = BorderCyan) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("STATISTIK BULAN INI", color = PlasmaViolet, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                            Text("📊", fontSize = 10.sp)
                        }
                        Spacer(Modifier.height(16.dp))
                        StatRow("PEMASUKAN", "Rp 15.450.000", EmeraldNeon, true)
                        Spacer(Modifier.height(8.dp))
                        StatRow("PENGELUARAN", "Rp 4.250.000", CrimsonRed, false)
                        Spacer(Modifier.height(8.dp))
                        StatRow("TABUNGAN BERSIH", "Rp 11.200.000", CyberCyan, true)
                    }
                }
                
                // Skor Finansial
                CyberBox(modifier = Modifier.weight(1f).fillMaxHeight(), borderColor = PlasmaViolet) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("SKOR FINANSIAL", color = TextGray, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                            Text("🛡️", fontSize = 10.sp)
                        }
                        Spacer(Modifier.height(12.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(modifier = Modifier.size(60.dp), contentAlignment = Alignment.Center) {
                                Canvas(modifier = Modifier.fillMaxSize()) {
                                    drawArc(Color.DarkGray, 0f, 360f, false, style = Stroke(6.dp.toPx()))
                                    drawArc(EmeraldNeon, -180f, 180f * 0.96f, false, style = Stroke(6.dp.toPx(), cap = StrokeCap.Round))
                                }
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text("96", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                                    Text("/100", color = TextGray, fontSize = 8.sp)
                                }
                            }
                            Spacer(Modifier.width(16.dp))
                            Column {
                                ScoreRow("DISIPLIN", "98", EmeraldNeon)
                                ScoreRow("KEBIASAAN", "94", EmeraldNeon)
                                ScoreRow("STABILITAS", "95", EmeraldNeon)
                                ScoreRow("EFISIENSI", "97", EmeraldNeon)
                            }
                        }
                        Spacer(Modifier.height(8.dp))
                        Text("PERFORMA KEUANGAN", color = TextGray, fontSize = 8.sp)
                        Text("SANGAT BAIK", color = EmeraldNeon, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        // Aktivitas & Insight
        item {
            Row(modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Max), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                // Aktivitas
                CyberBox(modifier = Modifier.weight(1f).fillMaxHeight(), borderColor = BorderCyan) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("AKTIVITAS TERBARU", color = PlasmaViolet, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                            Text("📈", fontSize = 10.sp)
                        }
                        Spacer(Modifier.height(12.dp))
                        ActivityRow("Tabungan Harian", "Via Dompet Utama", "+ Rp 1000.000", EmeraldNeon, true)
                        Spacer(Modifier.height(8.dp))
                        ActivityRow("Jajan Siang", "Via Dompet Utama", "- Rp 25.000", CrimsonRed, false)
                        Spacer(Modifier.height(8.dp))
                        ActivityRow("Gaji Bulanan", "Via Bank BCA", "+ Rp 5.000.000", EmeraldNeon, true)
                        Spacer(Modifier.height(16.dp))
                        Text("LIHAT SEMUA AKTIVITAS >", color = CyberCyan, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                    }
                }
                
                // Insight
                CyberBox(modifier = Modifier.weight(1f).fillMaxHeight(), borderColor = PlasmaViolet) {
                    val insight by viewModel.aiInsight.collectAsState()
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("AI INSIGHT", color = PlasmaViolet, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                            Text("🤖", fontSize = 10.sp)
                        }
                        Spacer(Modifier.height(12.dp))
                        Text("Disiplin menabungmu meningkat 12% dibanding bulan lalu.", color = Color.White, fontSize = 10.sp)
                        Spacer(Modifier.height(8.dp))
                        Text("Target Laptop Gaming dapat selesai 18 hari lebih cepat jika kamu menabung Rp 60.000/hari.", color = TextGray, fontSize = 10.sp)
                        Spacer(Modifier.height(16.dp))
                        Text("Update terakhir 05:44 WIB", color = CyberCyan, fontSize = 8.sp)
                    }
                }
            }
        }
        
        // Footer Logo
        item {
            Box(modifier = Modifier.fillMaxWidth().padding(vertical = 24.dp), contentAlignment = Alignment.Center) {
                Box(modifier = Modifier.size(60.dp), contentAlignment = Alignment.Center) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val path = Path()
                        val w = size.width
                        val h = size.height
                        path.moveTo(w/2, 0f)
                        path.lineTo(w, h * 0.25f)
                        path.lineTo(w, h * 0.75f)
                        path.lineTo(w/2, h)
                        path.lineTo(0f, h * 0.75f)
                        path.lineTo(0f, h * 0.25f)
                        path.close()
                        drawPath(path, Color.Transparent)
                        drawPath(path, BorderCyan, style = Stroke(2.dp.toPx()))
                        drawPath(path, PlasmaViolet, style = Stroke(1.dp.toPx()))
                    }
                    Text("N", color = EmeraldNeon, fontSize = 24.sp, fontWeight = FontWeight.Black)
                }
            }
        }
    }
}

@Composable
fun CyberBox(modifier: Modifier = Modifier, borderColor: Color, content: @Composable () -> Unit) {
    Box(
        modifier = modifier
            .drawBehind {
                val strokeW = 1.dp.toPx()
                val corner = 16.dp.toPx()
                val w = size.width
                val h = size.height
                val path = Path()
                
                // Top Left
                path.moveTo(0f, corner)
                path.lineTo(corner, 0f)
                // Top Right
                path.lineTo(w, 0f)
                // Bottom Right
                path.lineTo(w, h - corner)
                path.lineTo(w - corner, h)
                // Bottom Left
                path.lineTo(0f, h)
                path.close()

                drawPath(
                    path = path,
                    color = Color(0xFF0F0F1A).copy(alpha=0.6f),
                    style = androidx.compose.ui.graphics.drawscope.Fill
                )
                
                drawPath(
                    path = path,
                    color = borderColor,
                    style = Stroke(width = strokeW)
                )
            }
    ) {
        content()
    }
}

fun CyberShape() = androidx.compose.foundation.shape.GenericShape { size, _ ->
    val corner = 8.dp.value * 2.5f // rough dp to px
    moveTo(0f, corner)
    lineTo(corner, 0f)
    lineTo(size.width, 0f)
    lineTo(size.width, size.height - corner)
    lineTo(size.width - corner, size.height)
    lineTo(0f, size.height)
    close()
}

@Composable
fun StatusItem(label: String, value: String, color: Color) {
    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(modifier = Modifier.size(6.dp).clip(CircleShape).background(color))
        Spacer(Modifier.width(8.dp))
        Text(label, color = TextGray, fontSize = 9.sp, modifier = Modifier.weight(1f))
        Text(value, color = color, fontSize = 9.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun ActionBtn(modifier: Modifier = Modifier, title: String, iconStr: String, color: Color) {
    Box(
        modifier = modifier
            .height(64.dp)
            .border(1.dp, color, RoundedCornerShape(8.dp))
            .background(Color(0xFF0A0A14))
            .clickable { }
            .padding(8.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center) {
            // Placeholder for icon
            Box(modifier = Modifier.size(24.dp), contentAlignment = Alignment.Center) {
                Text(title.take(1), color = color, fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.width(4.dp))
            Text(title, color = Color.White, fontSize = 9.sp, fontWeight = FontWeight.Bold, lineHeight = 10.sp)
        }
    }
}

@Composable
fun StatRow(label: String, value: String, color: Color, up: Boolean) {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Text(if (up) "➡️" else "⬅️", fontSize = 10.sp)
        Spacer(Modifier.width(4.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(label, color = TextGray, fontSize = 8.sp)
            Text(value, color = color, fontSize = 12.sp, fontWeight = FontWeight.Bold)
        }
        // Mini graph
        Canvas(modifier = Modifier.width(40.dp).height(16.dp)) {
            val path = Path()
            path.moveTo(0f, size.height/2)
            path.lineTo(size.width/3, size.height/4)
            path.lineTo(size.width*0.66f, size.height*0.75f)
            path.lineTo(size.width, if (up) 0f else size.height)
            drawPath(path, color, style = Stroke(1.dp.toPx()))
        }
    }
}

@Composable
fun ScoreRow(label: String, value: String, color: Color) {
    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 1.dp), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, color = TextGray, fontSize = 8.sp)
        Text(value, color = color, fontSize = 8.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun ActivityRow(title: String, subtitle: String, amount: String, color: Color, up: Boolean) {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Box(modifier = Modifier.size(20.dp).border(1.dp, color, CircleShape), contentAlignment = Alignment.Center) {
            Text(if(up) "↓" else "↑", color = color, fontSize = 10.sp)
        }
        Spacer(Modifier.width(8.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(title, color = Color.White, fontSize = 10.sp)
            Text(subtitle, color = TextGray, fontSize = 8.sp)
        }
        Text(amount, color = color, fontSize = 10.sp, fontWeight = FontWeight.Bold)
    }
}
