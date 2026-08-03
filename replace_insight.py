with open('app/src/main/java/com/example/MainActivity.kt', 'r') as f:
    content = f.read()

target = """        // Aktivitas & Insight
        item {
            Row(modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Max), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                // Aktivitas
                CyberBox(modifier = Modifier.weight(1f).fillMaxHeight(), borderColor = BorderCyan) {
                    Column(modifier = Modifier.padding(16.dp).fillMaxHeight(), verticalArrangement = Arrangement.Center) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("AKTIVITAS", color = PlasmaViolet, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                            Text("📈", fontSize = 10.sp)
                        }
                        Spacer(Modifier.height(16.dp))
                        ActivityRow("Tabungan Harian", "Via Dompet Utama", "+ Rp 1000.000", EmeraldNeon, true)
                        Spacer(Modifier.height(12.dp))
                        ActivityRow("Jajan Siang", "Via Dompet Utama", "- Rp 25.000", CrimsonRed, false)
                        Spacer(Modifier.height(12.dp))
                        ActivityRow("Gaji Bulanan", "Via Bank BCA", "+ Rp 5.000.000", EmeraldNeon, true)
                        Spacer(Modifier.height(16.dp))
                        Text("LIHAT SEMUA >", color = CyberCyan, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    }
                }
                
                // Insight
                CyberBox(modifier = Modifier.weight(1f).fillMaxHeight(), borderColor = PlasmaViolet) {
                    val insight by viewModel.aiInsight.collectAsState()
                    Column(modifier = Modifier.padding(16.dp).fillMaxHeight(), verticalArrangement = Arrangement.Center) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("AI INSIGHT", color = PlasmaViolet, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                            Text("🤖", fontSize = 10.sp)
                        }
                        Spacer(Modifier.height(16.dp))
                        Text("Disiplin menabungmu meningkat 12% dibanding bulan lalu.", color = Color.White, fontSize = 10.sp, lineHeight = 14.sp)
                        Spacer(Modifier.height(12.dp))
                        Text("Target Laptop Gaming dapat selesai 18 hari lebih cepat jika kamu menabung Rp 60.000/hari.", color = TextGray, fontSize = 10.sp, lineHeight = 14.sp)
                        Spacer(Modifier.height(16.dp))
                        Text("Update terakhir 05:44 WIB", color = CyberCyan, fontSize = 8.sp)
                    }
                }
            }
        }"""

replacement = """        // Insight
        item {
            CyberBox(modifier = Modifier.fillMaxWidth(), borderColor = PlasmaViolet) {
                val insight by viewModel.aiInsight.collectAsState()
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("AI INSIGHT", color = PlasmaViolet, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        Text("🤖", fontSize = 12.sp)
                    }
                    Spacer(Modifier.height(16.dp))
                    Text(if(insight.isNotEmpty()) insight else "Disiplin menabungmu meningkat 12% dibanding bulan lalu.\\n\\nTarget Laptop Gaming dapat selesai 18 hari lebih cepat jika kamu menabung Rp 60.000/hari.", color = Color.White, fontSize = 11.sp, lineHeight = 16.sp)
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
        }"""

if target in content:
    with open('app/src/main/java/com/example/MainActivity.kt', 'w') as f:
        f.write(content.replace(target, replacement))
    print("Replaced successfully")
else:
    print("Could not find target block")
