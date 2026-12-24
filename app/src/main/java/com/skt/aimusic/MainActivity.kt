package com.skt.aimusic

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.MobileAds

private const val CHANNEL_URL = "https://www.youtube.com/@sktaimusic-t7j"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        MobileAds.initialize(this) {}
        setContent { SKTMusicApp() }
    }
}

private data class Track(
    val titleKm: String,
    val titleEn: String,
    val type: String
)

private val tracks = listOf(
    Track("បទចម្រៀងខ្មែរថ្មីៗ", "Latest Khmer Songs", "Khmer"),
    Track("ចម្រៀងមនោសញ្ចេតនា", "Khmer Romantic Songs", "Khmer"),
    Track("ចម្រៀងសោកសៅ", "Khmer Sad Songs", "Khmer"),
    Track("ចម្រៀង Nonstop", "Khmer Nonstop Mix", "Khmer"),
    Track("បទចម្រៀងភាសាអង់គ្លេស", "English Songs", "English"),
    Track("បទចម្រៀង Romantic Pop", "English Romantic Pop", "English")
)

@Composable
fun SKTMusicApp() {
    val context = LocalContext.current
    var isKhmer by remember { mutableStateOf(true) }
    var selected by remember { mutableStateOf("All") }
    val favorites = remember { mutableStateListOf<String>() }

    val bg = Color(0xFF0B1020)
    val panel = Color(0xFF171F35)
    val accent = Color(0xFF8B7CFF)
    val shown = tracks.filter {
        selected == "All" ||
        selected == it.type ||
        (selected == "Favorites" && favorites.contains(it.titleEn))
    }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = accent,
            background = bg,
            surface = panel,
            onBackground = Color.White,
            onSurface = Color.White
        )
    ) {
        Scaffold(
            containerColor = bg,
            bottomBar = { BannerAdView(Modifier.fillMaxWidth()) }
        ) { padding ->
            Column(Modifier.fillMaxSize().padding(padding)) {
                Row(
                    Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 18.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            "SKT AI MUSIC",
                            color = Color.White,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Black
                        )
                        Text(
                            if (isKhmer) "តន្ត្រីខ្មែរ និងអន្តរជាតិ" else "Khmer & International Music",
                            color = Color.LightGray,
                            fontSize = 12.sp
                        )
                    }
                    OutlinedButton(onClick = { isKhmer = !isKhmer }) {
                        Icon(Icons.Default.Language, contentDescription = null)
                        Spacer(Modifier.width(5.dp))
                        Text(if (isKhmer) "ខ្មែរ" else "English")
                    }
                }

                Column(Modifier.padding(horizontal = 16.dp)) {
                    Text(
                        if (isKhmer) "សូមស្វាគមន៍មកកាន់ SKT AI Music" else "Welcome to SKT AI Music",
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.height(6.dp))
                    Text(
                        if (isKhmer) "ស្តាប់បទចម្រៀងដែលអ្នកចូលចិត្ត" else "Discover music you love",
                        color = Color(0xFFB8C1D9),
                        fontSize = 13.sp
                    )
                    Spacer(Modifier.height(16.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        FilterChip(
                            selected == "All",
                            { selected = "All" },
                            { Text(if (isKhmer) "ទាំងអស់" else "All") }
                        )
                        FilterChip(
                            selected == "Khmer",
                            { selected = "Khmer" },
                            { Text(if (isKhmer) "ខ្មែរ" else "Khmer") }
                        )
                        FilterChip(
                            selected == "English",
                            { selected = "English" },
                            { Text("English") }
                        )
                        FilterChip(
                            selected == "Favorites",
                            { selected = "Favorites" },
                            { Text("♥") }
                        )
                    }
                }

                LazyColumn(
                    modifier = Modifier.weight(1f).padding(horizontal = 16.dp),
                    contentPadding = PaddingValues(top = 12.dp, bottom = 18.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    item {
                        Card(
                            colors = CardDefaults.cardColors(containerColor = Color(0xFF29264F)),
                            shape = RoundedCornerShape(20.dp),
                            modifier = Modifier.fillMaxWidth().clickable {
                                context.startActivity(
                                    Intent(Intent.ACTION_VIEW, Uri.parse(CHANNEL_URL))
                                )
                            }
                        ) {
                            Row(
                                Modifier.padding(18.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    Icons.Default.MusicNote,
                                    contentDescription = null,
                                    tint = Color(0xFFC7BEFF),
                                    modifier = Modifier.size(38.dp)
                                )
                                Spacer(Modifier.width(12.dp))
                                Column(Modifier.weight(1f)) {
                                    Text(
                                        if (isKhmer) "ស្តាប់នៅលើ YouTube" else "Listen on YouTube",
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        "SKT AI Music • Open official channel",
                                        color = Color(0xFFD0CBEF),
                                        fontSize = 11.sp
                                    )
                                }
                                Icon(
                                    Icons.Default.PlayArrow,
                                    contentDescription = null,
                                    tint = Color.White
                                )
                            }
                        }
                    }

                    items(shown) { track ->
                        val liked = favorites.contains(track.titleEn)
                        Card(
                            colors = CardDefaults.cardColors(containerColor = panel),
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                Modifier.fillMaxWidth().padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    Modifier.size(46.dp).background(
                                        Color(0xFF29264F),
                                        RoundedCornerShape(12.dp)
                                    ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        Icons.Default.MusicNote,
                                        contentDescription = null,
                                        tint = accent
                                    )
                                }
                                Spacer(Modifier.width(12.dp))
                                Column(Modifier.weight(1f)) {
                                    Text(
                                        if (isKhmer) track.titleKm else track.titleEn,
                                        color = Color.White,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                    Text(
                                        track.type,
                                        color = Color(0xFF9DA9C5),
                                        fontSize = 11.sp
                                    )
                                }
                                IconButton(onClick = {
                                    if (liked) favorites.remove(track.titleEn)
                                    else favorites.add(track.titleEn)
                                }) {
                                    Icon(
                                        if (liked) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                        contentDescription = "Favorite",
                                        tint = if (liked) Color(0xFFFF6B91) else Color.LightGray
                                    )
                                }
                                IconButton(onClick = {
                                    context.startActivity(
                                        Intent(Intent.ACTION_VIEW, Uri.parse(CHANNEL_URL))
                                    )
                                }) {
                                    Icon(
                                        Icons.Default.PlayArrow,
                                        contentDescription = "Open music",
                                        tint = accent
                                    )
                                }
                            }
                        }
                    }

                    item {
                        Text(
                            if (isKhmer)
                                "ចំណាំ៖ ចុចលើបទចម្រៀង ដើម្បីបើក Channel ផ្លូវការរបស់យើង។"
                            else
                                "Note: Open our official channel to play the selected music.",
                            color = Color(0xFF8E9AB5),
                            fontSize = 11.sp,
                            modifier = Modifier.padding(vertical = 8.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun BannerAdView(modifier: Modifier = Modifier) {
    AndroidView(
        modifier = modifier,
        factory = { context ->
            AdView(context).apply {
                adUnitId = BuildConfig.BANNER_AD_UNIT_ID
                setAdSize(AdSize.BANNER)
                loadAd(AdRequest.Builder().build())
            }
        }
    )
}
