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
        TemplateComponent(viewModel)
      }
    }
  }

  @Composable
  fun TemplateComponent(viewModel: TemplateViewModel) {
    val data by viewModel.data.collectAsStateWithLifecycle()
    Text(data)
    Button(onClick = {
      viewModel.update("Updated!")
    }) {
      Text("Update!")
    }
  }
}
