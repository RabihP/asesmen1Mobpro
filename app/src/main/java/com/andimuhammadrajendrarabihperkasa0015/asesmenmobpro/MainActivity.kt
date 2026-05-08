package com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.navigation.SetupNavGraph
import com.andimuhammadrajendrarabihperkasa0015.asesmenmobpro.ui.theme.AsesmenMobproTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AsesmenMobproTheme {
                SetupNavGraph()
            }
        }
    }
}

