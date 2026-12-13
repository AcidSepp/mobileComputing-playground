package com.example.mobilecomputingplayground.bluetooth.beacon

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
class BeaconActivity : ComponentActivity() {

  val viewModel by viewModels<BeaconViewModel>()

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      VeryBasicLayout {
        CookieClickerComponent(viewModel)
      }
    }
  }

  override fun onStop() {
    super.onStop()
    viewModel.stop()
  }
}

@Composable
fun CookieClickerComponent(viewModel: BeaconViewModel) {
  val data by viewModel.data.collectAsStateWithLifecycle()
  VeryBasicLayout {
    Text("Discovered Beacons:")
    data.forEach {
      Text(it)
    }

    Button(onClick = {
      viewModel.start()
    }) {
      Text("Start Discovery!")
    }

    Button(onClick = {
      viewModel.stop()
    }) {
      Text("Stop Discovery!")
    }
  }
}
