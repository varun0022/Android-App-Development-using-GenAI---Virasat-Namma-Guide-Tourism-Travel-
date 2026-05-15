package com.virasat.namma.ui.detail

import android.content.Intent
import android.media.AudioAttributes
import android.media.MediaPlayer
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.IntentCompat
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import com.virasat.namma.R
import com.virasat.namma.data.model.HeritageSite
import com.virasat.namma.databinding.ActivitySiteDetailBinding
import com.virasat.namma.ui.scanner.QRScannerActivity
import com.virasat.namma.viewmodel.HeritageViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import java.util.Locale

@AndroidEntryPoint
class SiteDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySiteDetailBinding
    private val viewModel: HeritageViewModel by viewModels()
    private var currentSite: HeritageSite? = null
    
    private var mediaPlayer: MediaPlayer? = null
    private var isPlaying = false

    private val qrScannerLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == RESULT_OK) {
            val scannedId = result.data?.getStringExtra("SCANNED_ID")
            if (scannedId == currentSite?.id) {
                unlockHiddenFact()
            } else {
                Toast.makeText(this, "This QR code doesn't belong to this site!", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySiteDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val initialSite = IntentCompat.getParcelableExtra(intent, "EXTRA_SITE", HeritageSite::class.java)
        initialSite?.let { site ->
            observeSite(site.id)
        }

        binding.toolbar.setNavigationOnClickListener { finish() }

        binding.btnAudio.setOnClickListener { toggleAudio() }
        
        binding.btnScan.setOnClickListener {
            val intent = Intent(this, QRScannerActivity::class.java)
            qrScannerLauncher.launch(intent)
        }

        binding.btnCheckIn.setOnClickListener {
            currentSite?.let {
                viewModel.markAsVisited(it.id)
                Toast.makeText(this, "Successfully checked in to ${it.nameEn}!", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun observeSite(siteId: String) {
        lifecycleScope.launch {
            viewModel.getSiteById(siteId).collectLatest { site ->
                site?.let {
                    currentSite = it
                    displaySiteDetails(it)
                }
            }
        }
    }

    private fun displaySiteDetails(site: HeritageSite) {
        val isKannada = Locale.getDefault().language == "kn"
        
        binding.detailName.text = if (isKannada) site.nameKn else site.nameEn
        binding.detailDescription.text = if (isKannada) site.descriptionKn else site.descriptionEn
        binding.detailHistory.text = if (isKannada) site.historicalSignificanceKn else site.historicalSignificanceEn
        binding.detailArchitecture.text = if (isKannada) site.architecturalSignificanceKn else site.architecturalSignificanceEn
        
        Glide.with(this).load(site.imageUrl).into(binding.detailImage)

        if (site.isVisited) {
            binding.btnCheckIn.text = getString(R.string.checked_in)
            binding.btnCheckIn.isEnabled = false
        } else {
            binding.btnCheckIn.text = getString(R.string.check_in)
            binding.btnCheckIn.isEnabled = true
        }

        if (site.isFactUnlocked) {
            showFact(site)
        } else {
            binding.factCard.visibility = View.GONE
        }
    }

    private fun toggleAudio() {
        if (isPlaying) {
            pauseAudio()
        } else {
            playAudio()
        }
    }

    private fun playAudio() {
        if (mediaPlayer == null) {
            try {
                mediaPlayer = MediaPlayer().apply {
                    setAudioAttributes(
                        AudioAttributes.Builder()
                            .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                            .setUsage(AudioAttributes.USAGE_MEDIA)
                            .build()
                    )
                    setDataSource(currentSite?.audioUrl)
                    prepareAsync()
                    setOnPreparedListener { 
                        start()
                        updateAudioUI(true)
                    }
                    setOnCompletionListener {
                        updateAudioUI(false)
                    }
                    setOnErrorListener { _, _, _ ->
                        Toast.makeText(this@SiteDetailActivity, "Error playing audio", Toast.LENGTH_SHORT).show()
                        false
                    }
                }
            } catch (e: Exception) {
                Toast.makeText(this, "Error initializing audio", Toast.LENGTH_SHORT).show()
            }
        } else {
            mediaPlayer?.start()
            updateAudioUI(true)
        }
    }

    private fun pauseAudio() {
        mediaPlayer?.pause()
        updateAudioUI(false)
    }

    private fun updateAudioUI(playing: Boolean) {
        isPlaying = playing
        binding.btnAudio.setIconResource(if (playing) R.drawable.ic_pause else R.drawable.ic_play)
    }

    private fun unlockHiddenFact() {
        currentSite?.let {
            viewModel.unlockFact(it.id)
            Toast.makeText(this, getString(R.string.hidden_fact), Toast.LENGTH_LONG).show()
        }
    }

    private fun showFact(site: HeritageSite) {
        val isKannada = Locale.getDefault().language == "kn"
        binding.tvHiddenFact.text = if (isKannada) site.qrHiddenFactKn else site.qrHiddenFactEn
        binding.factCard.visibility = View.VISIBLE
    }

    override fun onDestroy() {
        super.onDestroy()
        mediaPlayer?.release()
        mediaPlayer = null
    }
}
