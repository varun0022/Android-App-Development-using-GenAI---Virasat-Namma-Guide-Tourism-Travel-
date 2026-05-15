package com.virasat.namma.ui.detail

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.virasat.namma.R
import com.virasat.namma.data.model.HeritageSite
import com.virasat.namma.util.AudioPlayerManager
import com.virasat.namma.viewmodel.HeritageViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SiteDetailScreen(
    siteId: String,
    viewModel: HeritageViewModel,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val site by viewModel.getSiteById(siteId).collectAsState(initial = null)
    
    // Language State: true for Kannada, false for English
    var isKannada by remember { mutableStateOf(false) }
    
    val audioManager = remember { AudioPlayerManager(context) }
    val isPlaying by audioManager.isPlaying.collectAsState()
    val currentPos by audioManager.currentPosition.collectAsState()
    val duration by audioManager.duration.collectAsState()

    DisposableEffect(Unit) {
        onDispose { audioManager.release() }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.site_details)) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    // Language Toggle
                    TextButton(onClick = { isKannada = !isKannada }) {
                        Text(
                            text = if (isKannada) "English" else "ಕನ್ನಡ",
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            )
        }
    ) { padding ->
        site?.let { currentSite ->
            Column(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
            ) {
                // Header Image
                AsyncImage(
                    model = currentSite.imageUrl,
                    contentDescription = currentSite.nameEn,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(250.dp),
                    contentScale = ContentScale.Crop
                )

                Column(modifier = Modifier.padding(16.dp)) {
                    // Name
                    Text(
                        text = if (isKannada) currentSite.nameKn else currentSite.nameEn,
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Audio Player Section
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant
                        )
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = stringResource(R.string.audio_guide),
                                style = MaterialTheme.typography.titleMedium
                            )
                            
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                IconButton(onClick = { audioManager.play(currentSite.audioUrl) }) {
                                    Icon(
                                        if (isPlaying) Icons.Default.Refresh else Icons.Default.PlayArrow,
                                        contentDescription = "Play"
                                    )
                                }
                                IconButton(onClick = { audioManager.pause() }) {
                                    Icon(Icons.Default.Close, contentDescription = "Pause") // Using close as pause icon here for brevity
                                }
                                IconButton(onClick = { audioManager.stop() }) {
                                    Icon(Icons.Default.Clear, contentDescription = "Stop")
                                }
                            }

                            Slider(
                                value = if (duration > 0) currentPos.toFloat() / duration else 0f,
                                onValueChange = { audioManager.seekTo((it * duration).toInt()) },
                                modifier = Modifier.padding(horizontal = 16.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // Description
                    SectionTitle(stringResource(R.string.site_description))
                    Text(
                        text = if (isKannada) currentSite.descriptionKn else currentSite.descriptionEn,
                        style = MaterialTheme.typography.bodyLarge
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Hidden Fact Section (Conditional)
                    if (currentSite.isFactUnlocked) {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.primaryContainer
                            )
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                SectionTitle(stringResource(R.string.hidden_fact))
                                Text(
                                    text = if (isKannada) currentSite.qrHiddenFactKn else currentSite.qrHiddenFactEn,
                                    style = MaterialTheme.typography.bodyLarge,
                                    fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Significance
                    SectionTitle(stringResource(R.string.historical_significance))
                    Text(
                        text = if (isKannada) currentSite.historicalSignificanceKn else currentSite.historicalSignificanceEn,
                        style = MaterialTheme.typography.bodyMedium
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    SectionTitle(stringResource(R.string.architectural_significance))
                    Text(
                        text = if (isKannada) currentSite.architecturalSignificanceKn else currentSite.architecturalSignificanceEn,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        } ?: Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
    }
}

@Composable
fun SectionTitle(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(vertical = 8.dp)
    )
}
