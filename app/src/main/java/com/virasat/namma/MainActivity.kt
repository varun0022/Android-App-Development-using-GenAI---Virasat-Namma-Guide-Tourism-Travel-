package com.virasat.namma

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.virasat.namma.ui.navigation.VirasatNavGraph
import com.virasat.namma.ui.theme.VirasatNammaTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        // Install modern Splash Screen API (Android 12+)
        installSplashScreen()
        
        super.onCreate(savedInstanceState)
        setContent {
            VirasatNammaTheme {
                VirasatNavGraph()
            }
        }
    }
}
