package com.virasat.namma.ui

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.ComponentActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.virasat.namma.databinding.ActivitySplashBinding
import com.virasat.namma.ui.discovery.DiscoveryActivity
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
@SuppressLint("CustomSplashScreen")
class SplashActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        val binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Delay for 2 seconds then navigate to Discovery
        Handler(Looper.getMainLooper()).postDelayed({
            startActivity(Intent(this, DiscoveryActivity::class.java))
            finish()
        }, 2000)
    }
}
