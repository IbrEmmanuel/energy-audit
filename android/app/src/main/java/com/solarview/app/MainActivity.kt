package com.solarview.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.solarview.app.ui.navigation.SolarNavGraph
import com.solarview.app.ui.theme.OffWhite
import com.solarview.app.ui.theme.SolarViewTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SolarViewTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = OffWhite
                ) {
                    SolarNavGraph()
                }
            }
        }
    }
}
