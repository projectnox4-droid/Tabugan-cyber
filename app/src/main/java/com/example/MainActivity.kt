package com.example

import android.content.Context
import android.graphics.BitmapFactory
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush

import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ui.theme.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NoxTabunganTheme {
                NoxApp()
            }
        }
    }
}

// ----------------------------------------------------
// Asset Image Loader
// ----------------------------------------------------
@Composable
fun rememberAssetImage(path: String): ImageBitmap? {
    val context = LocalContext.current
    return remember(path) {
        try {
            context.assets.open(path).use { inputStream ->
                BitmapFactory.decodeStream(inputStream).asImageBitmap()
            }
        } catch (e: Exception) {
            null
        }
    }
}

@Composable
fun AssetImage(
    path: String,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop
) {
    val bitmap = rememberAssetImage(path)
    if (bitmap != null) {
        Image(
            bitmap = bitmap,
            contentDescription = contentDescription,
            modifier = modifier,
            contentScale = contentScale
        )
    } else {
        Box(modifier = modifier.background(Color.DarkGray))
    }
}

// ----------------------------------------------------
// UI State & ViewModel
// ----------------------------------------------------
class NoxViewModel : ViewModel() {
    private val _isMenuOpen = MutableStateFlow(false)
    val isMenuOpen: StateFlow<Boolean> = _isMenuOpen
    
    private val _aiInsight = MutableStateFlow("Menghubungkan ke sistem analisis AI...")
    val aiInsight: StateFlow<String> = _aiInsight

    fun toggleMenu() {
        _isMenuOpen.value = !_isMenuOpen.value
    }
    
    fun fetchInsight() {
        viewModelScope.launch {
            _aiInsight.value = "Menganalisis data finansial tahun 2999..."
            val prompt = "Beri saya satu kalimat cyberpunk singkat tentang kebiasaan menabung pengguna. Jangan gunakan markdown."
            val result = getAiInsight(prompt)
            _aiInsight.value = result
        }
    }
}

// ----------------------------------------------------
// Main App Shell
// ----------------------------------------------------
@Composable
fun NoxApp(viewModel: NoxViewModel = viewModel()) {
    val isMenuOpen by viewModel.isMenuOpen.collectAsState()
    
    LaunchedEffect(Unit) {
        viewModel.fetchInsight()
    }

    // Cyber background
    Box(modifier = Modifier.fillMaxSize().background(DeepSpaceBlack)) {
        AssetImage("background_cyber.png", null, Modifier.fillMaxSize())
        
        // Scanlines and Particles
        CyberEffectsOverlay()

        // Main Content (Blurred and Zoomed if menu open)
        val scale by animateFloatAsState(if (isMenuOpen) 0.9f else 1f, tween(300))
        val blurRadius by animateFloatAsState(if (isMenuOpen) 16f else 0f, tween(300))
        val overlayAlpha by animateFloatAsState(if (isMenuOpen) 0.6f else 0f, tween(300))

        Scaffold(
            containerColor = Color.Transparent,
            modifier = Modifier
                .fillMaxSize()
                .scale(scale)
                .blur(blurRadius.dp),
            topBar = { TopSystemBar(onMenuClick = { viewModel.toggleMenu() }) }
        ) { paddingValues ->
            Box(Modifier.padding(paddingValues)) {
                HomeScreen(viewModel)
            }
        }

        if (overlayAlpha > 0f) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = overlayAlpha))
                    .clickable { viewModel.toggleMenu() }
            )
        }

        // Hologram Burger Menu
        HologramMenu(
            isOpen = isMenuOpen,
            onClose = { viewModel.toggleMenu() }
        )
    }
}

// ----------------------------------------------------
// Custom Effects
// ----------------------------------------------------
@Composable
fun CyberEffectsOverlay() {
    val infiniteTransition = rememberInfiniteTransition()
    val offset by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1000f,
        animationSpec = infiniteRepeatable(tween(2000, easing = LinearEasing), RepeatMode.Restart)
    )
    // Red, Green, Blue scanline gradient simulation
    val scanlineBrush = Brush.verticalGradient(
        colors = listOf(
            Color.Transparent,
            Color.Red.copy(alpha = 0.05f),
            Color.Green.copy(alpha = 0.02f),
            Color.Blue.copy(alpha = 0.05f),
            Color.Transparent
        )
    )

    Canvas(modifier = Modifier.fillMaxSize()) {
        // Overlay gradient
        drawRect(brush = scanlineBrush, blendMode = BlendMode.Overlay)
        
        // Scanline
        drawLine(
            color = CyberCyan.copy(alpha = 0.1f),
            start = Offset(0f, offset % size.height),
            end = Offset(size.width, offset % size.height),
            strokeWidth = 2f
        )
    }
}

// ----------------------------------------------------
// Layout Components
// ----------------------------------------------------
@Composable
fun TopSystemBar(onMenuClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(DarkNavy.copy(alpha = 0.9f))
            .border(1.dp, CyberCyan.copy(alpha = 0.3f))
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .statusBarsPadding(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onMenuClick) {
            Icon(Icons.Default.Menu, contentDescription = "Menu", tint = CyberCyan)
        }
        
        Column(horizontalAlignment = Alignment.End) {
            val gradientBrush = Brush.linearGradient(listOf(CyberCyan, PlasmaViolet, PlasmaMagenta))
            Text(
                text = "NOX TABUNGAN",
                fontSize = 12.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = 2.sp,
                style = TextStyle(brush = gradientBrush)
            )
            Row(horizontalArrangement = Arrangement.spacedBy(4.dp), modifier = Modifier.padding(top = 2.dp)) {
                Box(modifier = Modifier.size(4.dp).clip(CircleShape).background(EmeraldNeon))
                Box(modifier = Modifier.size(4.dp).clip(CircleShape).background(EmeraldNeon))
                Box(modifier = Modifier.size(4.dp).clip(CircleShape).background(EmeraldNeon.copy(alpha = 0.3f)))
            }
        }
    }
}



// ----------------------------------------------------
// Screens
// ----------------------------------------------------

val BorderPurple = Color(0xFF6E00FF)
val BorderCyan = Color(0xFF00E5FF)
val BorderBlue = Color(0xFF007BFF)
val TextGray = Color(0xFFA0A0A0)


@Composable
fun HomeScreen(viewModel: NoxViewModel) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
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
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                // Profile
                CyberBox(modifier = Modifier.weight(1.3f), borderColor = BorderBlue) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.Center) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            // Avatar
                            Box(
                                modifier = Modifier
                                    .size(48.dp)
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
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text("LEVEL 87", color = TextGray, fontSize = 10.sp)
                                    Spacer(Modifier.width(8.dp))
                                    Text("RANK", color = TextGray, fontSize = 8.sp)
                                    Spacer(Modifier.width(4.dp))
                                    Text("CELESTIAL", color = PlasmaViolet, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                        Spacer(Modifier.height(12.dp))
                        // XP Bar
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("XP 72.450 / 88.000", color = TextGray, fontSize = 8.sp)
                            Text("82%", color = Color.White, fontSize = 8.sp)
                        }
                        Spacer(Modifier.height(4.dp))
                        Box(modifier = Modifier.fillMaxWidth().height(4.dp).background(DarkPurple)) {
                            Box(modifier = Modifier.fillMaxHeight().fillMaxWidth(0.82f).background(PlasmaViolet))
                        }
                        Spacer(Modifier.height(8.dp))
                        // Badges
                        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            repeat(4) {
                                Box(modifier = Modifier.size(20.dp).border(1.dp, BorderCyan, CircleShape))
                            }
                            Box(modifier = Modifier.size(20.dp).background(DarkNavy), contentAlignment = Alignment.Center) {
                                Text("+12", color = CyberCyan, fontSize = 8.sp)
                            }
                        }
                    }
                }
                
                // System Status
                CyberBox(modifier = Modifier.weight(1f), borderColor = BorderCyan) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.Center) {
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

        // Reactor Saldo (Full Width)
        item {
            CyberBox(modifier = Modifier.fillMaxWidth(), borderColor = PlasmaViolet) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(modifier = Modifier.size(12.dp).border(1.dp, PlasmaViolet))
                        Spacer(Modifier.width(8.dp))
                        Text("REACTOR SALDO", color = TextGray, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                    Spacer(Modifier.height(16.dp))
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("TOTAL TABUNGAN", color = CyberCyan, fontSize = 10.sp)
                            Row(verticalAlignment = Alignment.Bottom) {
                                Text("Rp ", color = EmeraldNeon, fontSize = 16.sp)
                                Text("124.850.000", color = EmeraldNeon, fontSize = 32.sp, fontWeight = FontWeight.Black)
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
                                drawCircle(EmeraldNeon, radius = size.minDimension / 6f, blendMode = BlendMode.Plus)
                            }
                        }
                    }
                }
            }
        }

        // Action Buttons (2x2 Grid)
        item {
            Column(verticalArrangement = Arrangement.spacedBy(16.dp), modifier = Modifier.fillMaxWidth()) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    ActionBtn(Modifier.weight(1f), "TAMBAH TABUNGAN", "icon_tabungan.png", EmeraldNeon)
                    ActionBtn(Modifier.weight(1f), "TARIK DANA", "icon_transfer.png", QuantumOrange)
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    ActionBtn(Modifier.weight(1f), "TRANSFER", "icon_transfer.png", CyberCyan)
                    ActionBtn(Modifier.weight(1f), "TARGET", "icon_target.png", PlasmaViolet)
                }
            }
        }

        // Target Aktif
        item {
            CyberBox(modifier = Modifier.fillMaxWidth(), borderColor = EmeraldNeon) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(modifier = Modifier.size(12.dp).border(1.dp, EmeraldNeon))
                        Spacer(Modifier.width(8.dp))
                        Text("TARGET AKTIF", color = TextGray, fontSize = 12.sp, fontWeight = FontWeight.Bold)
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
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                                Text("LAPTOP GAMING", color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                                Box(modifier = Modifier.border(1.dp, QuantumOrange, RoundedCornerShape(4.dp)).padding(horizontal = 4.dp, vertical = 2.dp)) {
                                    Text("PRIORITAS", color = QuantumOrange, fontSize = 8.sp)
                                }
                            }
                            Spacer(Modifier.height(4.dp))
                            Row(verticalAlignment = Alignment.Bottom) {
                                Text("Rp 8.500.000", color = EmeraldNeon, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                Text(" / Rp 12.000.000", color = TextGray, fontSize = 10.sp)
                            }
                            Spacer(Modifier.height(8.dp))
                            Box(modifier = Modifier.fillMaxWidth().height(4.dp).background(DarkPurple)) {
                                Box(modifier = Modifier.fillMaxHeight().fillMaxWidth(0.71f).background(EmeraldNeon))
                            }
                            Spacer(Modifier.height(8.dp))
                            Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                                Text("📅 ESTIMASI SELESAI", color = CyberCyan, fontSize = 9.sp)
                                Text("🗓️ 3 BULAN LAGI", color = CyberCyan, fontSize = 9.sp)
                            }
                        }
                    }
                }
            }
        }

        // Stabilitas & Skor Finansial
        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                // Stabilitas
                CyberBox(modifier = Modifier.weight(1f), borderColor = CyberCyan) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.Center) {
                        Text("STABILITAS FINANSIAL", color = TextGray, fontSize = 10.sp)
                        Spacer(Modifier.height(4.dp))
                        Text("94%", color = CyberCyan, fontSize = 32.sp, fontWeight = FontWeight.Black)
                        Spacer(Modifier.height(8.dp))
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
                
                // Skor Finansial
                CyberBox(modifier = Modifier.weight(1f), borderColor = PlasmaViolet) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.Center) {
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
                        Spacer(Modifier.height(12.dp))
                        Text("PERFORMA KEUANGAN", color = TextGray, fontSize = 8.sp)
                        Text("SANGAT BAIK", color = EmeraldNeon, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        // Statistik Bulan Ini
        item {
            CyberBox(modifier = Modifier.fillMaxWidth(), borderColor = BorderCyan) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("STATISTIK BULAN INI", color = PlasmaViolet, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        Text("📊", fontSize = 12.sp)
                    }
                    Spacer(Modifier.height(16.dp))
                    StatRow("PEMASUKAN", "Rp 15.450.000", EmeraldNeon, true)
                    Spacer(Modifier.height(12.dp))
                    StatRow("PENGELUARAN", "Rp 4.250.000", CrimsonRed, false)
                    Spacer(Modifier.height(12.dp))
                    StatRow("TABUNGAN BERSIH", "Rp 11.200.000", CyberCyan, true)
                }
            }
        }

        // Insight
        item {
            CyberBox(modifier = Modifier.fillMaxWidth(), borderColor = PlasmaViolet) {
                val insight by viewModel.aiInsight.collectAsState()
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("AI INSIGHT", color = PlasmaViolet, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        Text("🤖", fontSize = 12.sp)
                    }
                    Spacer(Modifier.height(16.dp))
                    Text(if(insight.isNotEmpty()) insight else "Disiplin menabungmu meningkat 12% dibanding bulan lalu.\n\nTarget Laptop Gaming dapat selesai 18 hari lebih cepat jika kamu menabung Rp 60.000/hari.", color = Color.White, fontSize = 11.sp, lineHeight = 16.sp)
                    Spacer(Modifier.height(16.dp))
                    Text("Update terakhir 05:44 WIB", color = CyberCyan, fontSize = 9.sp)
                }
            }
        }

        // Aktivitas Terbaru
        item {
            CyberBox(modifier = Modifier.fillMaxWidth(), borderColor = BorderCyan) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("AKTIVITAS TERBARU", color = PlasmaViolet, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        Text("📈", fontSize = 12.sp)
                    }
                    Spacer(Modifier.height(16.dp))
                    ActivityRow("Tabungan Harian", "Via Dompet Utama", "+ Rp 1000.000", EmeraldNeon, true)
                    Spacer(Modifier.height(12.dp))
                    ActivityRow("Jajan Siang", "Via Dompet Utama", "- Rp 25.000", CrimsonRed, false)
                    Spacer(Modifier.height(12.dp))
                    ActivityRow("Gaji Bulanan", "Via Bank BCA", "+ Rp 5.000.000", EmeraldNeon, true)
                    Spacer(Modifier.height(16.dp))
                    Text("LIHAT SEMUA >", color = CyberCyan, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
        
        // Footer Logo
        item {
            Box(modifier = Modifier.fillMaxWidth().padding(vertical = 32.dp), contentAlignment = Alignment.Center) {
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
    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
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
            .heightIn(min = 96.dp)
            .border(1.dp, color, RoundedCornerShape(8.dp))
            .background(Color(0xFF0A0A14))
            .clickable { }
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
            Box(modifier = Modifier.size(32.dp), contentAlignment = Alignment.Center) {
                Text(title.take(1), color = color, fontSize = 24.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.height(12.dp))
            Text(title, color = Color.White, fontSize = 9.sp, fontWeight = FontWeight.Bold, maxLines = 1, textAlign = TextAlign.Center)
        }
    }
}

@Composable
fun StatRow(label: String, value: String, color: Color, up: Boolean) {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Text(if (up) "➡️" else "⬅️", fontSize = 12.sp)
        Spacer(Modifier.width(8.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(label, color = TextGray, fontSize = 10.sp)
            Text(value, color = color, fontSize = 14.sp, fontWeight = FontWeight.Bold)
        }
        // Mini graph
        Canvas(modifier = Modifier.width(40.dp).height(16.dp)) {
            val path = Path()
            path.moveTo(0f, size.height/2)
            path.lineTo(size.width/3, size.height/4)
            path.lineTo(size.width*0.66f, size.height*0.75f)
            path.lineTo(size.width, if (up) 0f else size.height)
            drawPath(path, color, style = Stroke(2.dp.toPx()))
        }
    }
}

@Composable
fun ScoreRow(label: String, value: String, color: Color) {
    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, color = TextGray, fontSize = 9.sp)
        Text(value, color = color, fontSize = 9.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun ActivityRow(title: String, subtitle: String, amount: String, color: Color, up: Boolean) {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Box(modifier = Modifier.size(24.dp).border(1.dp, color, CircleShape), contentAlignment = Alignment.Center) {
            Text(if(up) "↓" else "↑", color = color, fontSize = 12.sp)
        }
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(title, color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            Text(subtitle, color = TextGray, fontSize = 9.sp)
        }
        Text(amount, color = color, fontSize = 11.sp, fontWeight = FontWeight.Bold)
    }
}


@Composable
fun HologramMenu(isOpen: Boolean, onClose: () -> Unit) {
    AnimatedVisibility(
        visible = isOpen,
        enter = slideInHorizontally(initialOffsetX = { -it }, animationSpec = tween(400, easing = FastOutSlowInEasing)) + fadeIn(),
        exit = slideOutHorizontally(targetOffsetX = { -it }, animationSpec = tween(400, easing = FastOutSlowInEasing)) + fadeOut(),
        modifier = Modifier.fillMaxHeight().fillMaxWidth(0.6f)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clip(CutCornerShape(topEnd = 24.dp, bottomEnd = 24.dp))
                .background(Color.Black.copy(alpha = 0.5f))
                .border(width = 2.dp, brush = Brush.verticalGradient(listOf(CyberCyan, PlasmaViolet, PlasmaMagenta)), shape = CutCornerShape(topEnd = 24.dp, bottomEnd = 24.dp))
                .padding(24.dp)
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.Start
            ) {
                item {
                    Spacer(Modifier.height(32.dp))
                    Text("SYSTEM ACCESS", color = CyberCyan, fontSize = 24.sp, fontWeight = FontWeight.Black, letterSpacing = 2.sp)
                    Spacer(Modifier.height(8.dp))
                    Box(modifier = Modifier.fillMaxWidth().height(2.dp).background(Brush.horizontalGradient(listOf(CyberCyan, Color.Transparent))))
                    Spacer(Modifier.height(32.dp))
                }
                
                item {
                    DrawerMenuButton("Kartu Profil", "👤", PlasmaViolet) { }
                    Spacer(Modifier.height(16.dp))
                }
                item {
                    DrawerMenuButton("Kartu Statistik", "📊", CyberCyan) { }
                    Spacer(Modifier.height(16.dp))
                }
                item {
                    DrawerMenuButton("Tema Visual", "🎨", QuantumOrange) { }
                    Spacer(Modifier.height(16.dp))
                }
                item {
                    DrawerMenuButton("Keamanan", "🔒", EmeraldNeon) { }
                    Spacer(Modifier.height(16.dp))
                }
                item {
                    DrawerMenuButton("Backup Data", "💾", CyberCyan) { }
                    Spacer(Modifier.height(16.dp))
                }
                item {
                    DrawerMenuButton("Restore Data", "🔄", PlasmaViolet) { }
                    Spacer(Modifier.height(16.dp))
                }
                item {
                    DrawerMenuButton("Manajemen Aset", "📁", QuantumGold) { }
                    Spacer(Modifier.height(16.dp))
                }
                item {
                    DrawerMenuButton("Tentang Aplikasi", "ℹ️", CyberCyan) { }
                    Spacer(Modifier.height(32.dp))
                }
            }
        }
    }
}

@Composable
fun DrawerMenuButton(title: String, icon: String, color: Color, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(CutCornerShape(8.dp))
            .clickable { onClick() }
            .background(Color.White.copy(alpha = 0.05f))
            .border(1.dp, color.copy(alpha = 0.5f), CutCornerShape(8.dp))
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(icon, fontSize = 18.sp, modifier = Modifier.width(32.dp))
        Text(title, color = color, fontSize = 16.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
    }
}
