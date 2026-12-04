package com.example.mobilecomputingplayground.clock

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.runtime.Composable
import com.example.mobilecomputingplayground.SuperBasicBoringLayout

class ClockActivity : ComponentActivity() {

  val clockViewModel by viewModels<ClockViewModel>()

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    setContent {
      SuperBasicBoringLayout {
        ClockComposable(clockViewModel)
      }
    }
  }
}

@Composable
fun ClockComposable(vm: ClockViewModel) {

}
