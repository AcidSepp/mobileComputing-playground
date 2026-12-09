package com.example.mobilecomputingplayground.settings

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.material3.Slider
import androidx.compose.runtime.Composable
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.mobilecomputingplayground.SuperBasicBoringLayout
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class SettingsActivity : ComponentActivity() {

  val viewModel: SettingsViewModel by viewModels<SettingsViewModel>()

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    setContent {
      SliderComposable(viewModel)
    }
  }
}

@Composable
fun SliderComposable(viewModel: SettingsViewModel) {
  val silderValue = viewModel.value.collectAsStateWithLifecycle()
  SuperBasicBoringLayout {
    Slider(
      silderValue.value,
      onValueChange = {
        viewModel.changeValue(it)
      })
  }
}
