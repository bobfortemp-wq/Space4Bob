package com.bob.space4bob

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.bob.space4bob.ui.navigation.AppNavGraph
import com.bob.space4bob.ui.screens.splash.SplashScreen
import com.bob.space4bob.ui.theme.Space4BobTheme
import com.bob.space4bob.ui.screens.splash.SplashViewModel

class MainActivity : ComponentActivity() {

    private val viewModel by viewModels<SplashViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {

        // Install SplashScreen API
        val splashScreen = installSplashScreen()

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Keep splash until app is initialized
        splashScreen.setKeepOnScreenCondition {
            !viewModel.isAppReady
        }
        setContent {
            Space4BobTheme {
                AppNavGraph(viewModel)
            }
        }
    }
}