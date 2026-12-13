package com.example.mobilecomputingplayground.template

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.mobilecomputingplayground.VeryBasicLayout
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class TemplateActivity : ComponentActivity() {

  val viewModel by viewModels<TemplateViewModel>()

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      VeryBasicLayout {
        CookieClickerComponent(viewModel)
      }
    }
  }
}

@Composable
fun CookieClickerComponent(clickViewModel: TemplateViewModel) {
  val data by clickViewModel.data.collectAsStateWithLifecycle()
  VeryBasicLayout {
    Text(data)
    Button(onClick = {
      clickViewModel.update("Updated!")
    }) {
      Text("Update!")
    }
  }
}
