package com.example.mobilecomputingplayground.bluetooth.classic

import android.Manifest.permission.ACCESS_FINE_LOCATION
import android.Manifest.permission.BLUETOOTH_CONNECT
import android.Manifest.permission.BLUETOOTH_SCAN
import android.content.pm.PackageManager.PERMISSION_GRANTED
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.annotation.RequiresPermission
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.core.app.ActivityCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.mobilecomputingplayground.SuperBasicBoringLayout
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ClassicActivity : ComponentActivity() {

  val viewModel by viewModels<ClassicViewModel>()

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    showBluetoothContent()
  }

  override fun onRequestPermissionsResult(
    requestCode: Int,
    permissions: Array<out String?>,
    grantResults: IntArray,
    deviceId: Int,
  ) {
    super.onRequestPermissionsResult(
      requestCode,
      permissions,
      grantResults,
      deviceId
    )
    if (requestCode == 123) {
      showBluetoothContent()
    }
  }

  fun showBluetoothContent() {
    if (ActivityCompat.checkSelfPermission(
        this,
        BLUETOOTH_CONNECT
      ) != PERMISSION_GRANTED || ActivityCompat.checkSelfPermission(
        this,
        BLUETOOTH_SCAN
      ) != PERMISSION_GRANTED || ActivityCompat.checkSelfPermission(
        this,
        ACCESS_FINE_LOCATION
      ) != PERMISSION_GRANTED
    ) {
      setContent {
        SuperBasicBoringLayout {
          MissingPermissionsComponent()
        }
      }
    } else {
      setContent {
        SuperBasicBoringLayout {
          ClassicComponent(viewModel)
        }
      }
    }
  }

  @RequiresPermission(allOf = [BLUETOOTH_CONNECT, BLUETOOTH_SCAN, ACCESS_FINE_LOCATION])
  override fun onStop() {
    super.onStop()
    viewModel.stop()
  }

  @Composable
  fun MissingPermissionsComponent() {
    Text("Missing Permissions :(")
    Button(onClick = {
      requestPermissions(
        arrayOf(
          BLUETOOTH_CONNECT,
          BLUETOOTH_SCAN,
          ACCESS_FINE_LOCATION,
        ),
        123
      )
    }) {
      Text("Request Permissions!")
    }
  }

  @Composable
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
