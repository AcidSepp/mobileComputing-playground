package com.example.mobilecomputingplayground.clock

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.mobilecomputingplayground.VeryBasicLayout

class ClockActivity : ComponentActivity() {

  val clockViewModel by viewModels<ClockViewModel>()

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    setContent {
      VeryBasicLayout {
        ClockComposable(clockViewModel)
      }
    }
  }
}

@Composable
fun ClockComposable(vm: ClockViewModel) {
  val time by vm.time.collectAsStateWithLifecycle()
  Text("Current time: $time")
}
