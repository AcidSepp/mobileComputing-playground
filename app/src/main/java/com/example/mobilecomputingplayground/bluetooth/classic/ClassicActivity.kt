package com.example.mobilecomputingplayground.bluetooth.classic

import android.Manifest.permission.ACCESS_FINE_LOCATION
import android.Manifest.permission.BLUETOOTH_CONNECT
import android.Manifest.permission.BLUETOOTH_SCAN
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.annotation.RequiresApi
import androidx.annotation.RequiresPermission
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.core.app.ActivityCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.mobilecomputingplayground.VeryBasicLayout
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ClassicActivity : ComponentActivity() {

  val viewModel by viewModels<ClassicViewModel>()

  @RequiresApi(Build.VERSION_CODES.TIRAMISU)
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    if (ActivityCompat.checkSelfPermission(
        this,
        BLUETOOTH_CONNECT
      ) != PackageManager.PERMISSION_GRANTED || ActivityCompat.checkSelfPermission(
        this,
        BLUETOOTH_SCAN
      ) != PackageManager.PERMISSION_GRANTED || ActivityCompat.checkSelfPermission(
        this,
        ACCESS_FINE_LOCATION
      ) != PackageManager.PERMISSION_GRANTED
    ) {
      requestPermissions(
        arrayOf(
          BLUETOOTH_CONNECT,
          BLUETOOTH_SCAN,
          ACCESS_FINE_LOCATION,
        ),
        123
      )
    }
    setContent {
      VeryBasicLayout {
        ClassicComponent(viewModel)
      }
    }
  }

  @RequiresApi(Build.VERSION_CODES.TIRAMISU)
  @RequiresPermission(allOf = [BLUETOOTH_CONNECT, BLUETOOTH_SCAN, ACCESS_FINE_LOCATION])
  override fun onStop() {
    super.onStop()
    viewModel.stop()
  }

  @Composable
  @RequiresApi(Build.VERSION_CODES.TIRAMISU)
  @RequiresPermission(allOf = [BLUETOOTH_CONNECT, BLUETOOTH_SCAN, ACCESS_FINE_LOCATION])
  fun ClassicComponent(viewModel: ClassicViewModel) {
    val discoveredDevices by viewModel.discoveredDevices.collectAsStateWithLifecycle()
    val buttonText by viewModel.buttonText.collectAsStateWithLifecycle()
    Text("Discovered Bluetooth Classic Devices:")
    discoveredDevices.forEach {
      Text(it)
    }
    Button(
      onClick = {
        viewModel.toggle()
      },
    ) {
      Text(buttonText)
    }
  }
}
