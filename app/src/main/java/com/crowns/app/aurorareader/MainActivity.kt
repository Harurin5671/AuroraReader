package com.crowns.app.aurorareader

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.crowns.app.aurorareader.core.common.AppLogger
import com.crowns.app.aurorareader.core.navigation.AuroraNavHost
import com.crowns.app.aurorareader.ui.theme.AuroraReaderTheme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var logger: AppLogger

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        logger.log("Aurora Reader iniciada")
        
        enableEdgeToEdge()
        setContent {
            AuroraReaderTheme {
                AuroraNavHost()
            }
        }
    }
}

