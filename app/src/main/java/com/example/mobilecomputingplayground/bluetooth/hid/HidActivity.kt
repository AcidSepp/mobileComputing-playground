package com.example.mobilecomputingplayground.bluetooth.hid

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
class HidActivity : ComponentActivity() {

  val viewModel by viewModels<HidViewModel>()

  @RequiresApi(Build.VERSION_CODES.S)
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
    viewModel.start()
    setContent {
      VeryBasicLayout {
        HidComponent(viewModel)
      }
    }
  }

  @Composable
  @RequiresApi(Build.VERSION_CODES.P)
  @RequiresPermission(allOf = [BLUETOOTH_CONNECT, BLUETOOTH_SCAN, ACCESS_FINE_LOCATION])
  fun HidComponent(viewModel: HidViewModel) {
    val connected by viewModel.connected.collectAsStateWithLifecycle()

    Button(onClick = {
      viewModel.makeDiscoverable()
    }) {
      Text("Make Discoverable")
    }

    Button(
      onClick = {
        viewModel.typeA()
      },
      enabled = connected
    ) {
      Text("Type A")
    }
  }
}


