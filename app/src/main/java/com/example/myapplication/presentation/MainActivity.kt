package com.example.myapplication.presentation

import android.os.Bundle
import android.util.Log
import android.view.KeyEvent
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.wear.compose.ui.tooling.preview.WearPreviewDevices
import androidx.wear.compose.ui.tooling.preview.WearPreviewFontScales
import com.example.myapplication.presentation.model.GameConfig
import com.example.myapplication.presentation.model.PadelMatch
import com.example.myapplication.presentation.screens.ConfigScreen
import com.example.myapplication.presentation.screens.ScoreScreen
import com.example.myapplication.presentation.theme.MyApplicationTheme
import com.example.myapplication.presentation.viewmodel.PadelViewModel

class MainActivity : ComponentActivity() {
    private lateinit var viewModel: PadelViewModel
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            viewModel = viewModel()
            PadelApp(viewModel)
        }
    }
    
    override fun onKeyDown(keyCode: Int, event: KeyEvent?): Boolean {
        // Log para debug - ver qué teclas se están presionando
        Log.d("PadelApp", "Key pressed: $keyCode")
        
        if (!viewModel.showConfig) {
            // Intentar múltiples códigos de tecla que Samsung Watch puede usar
            when (keyCode) {
                // Botón superior
                KeyEvent.KEYCODE_STEM_PRIMARY,
                KeyEvent.KEYCODE_STEM_1,
                KeyEvent.KEYCODE_NAVIGATE_NEXT,
                KeyEvent.KEYCODE_PAGE_UP -> {
                    viewModel.scorePointForUs()
                    return true
                }
                // Botón inferior
                KeyEvent.KEYCODE_STEM_2,
                KeyEvent.KEYCODE_STEM_3,
                KeyEvent.KEYCODE_NAVIGATE_PREVIOUS,
                KeyEvent.KEYCODE_PAGE_DOWN -> {
                    viewModel.scorePointForThem()
                    return true
                }
            }
        }
        return super.onKeyDown(keyCode, event)
    }
}

@Composable
fun PadelApp(viewModel: PadelViewModel = viewModel()) {
    MyApplicationTheme {
        if (viewModel.showConfig) {
            ConfigScreen(onStartMatch = { config ->
                viewModel.startMatch(config)
            })
        } else {
            ScoreScreen(
                match = viewModel.match,
                onReset = { viewModel.resetMatch() },
                onScoreUs = { viewModel.scorePointForUs() },
                onScoreThem = { viewModel.scorePointForThem() }
            )
        }
    }
}

@WearPreviewDevices
@WearPreviewFontScales
@Composable
fun DefaultPreview() {
    MyApplicationTheme {
        ScoreScreen(
            match = PadelMatch(),
            onReset = {},
            onScoreUs = {},
            onScoreThem = {}
        )
    }
}