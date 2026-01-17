package com.example.tapam_002

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.tapam_002.ui.theme.TAPAM_002Theme
import com.example.tapam_002.view.controlNavigasi.PetaNavigasi

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TAPAM_002Theme {
                PetaNavigasi()
            }
        }
    }
}