package com.example.mobilecomputingplayground.bluetooth.beacon

import android.Manifest.permission.ACCESS_FINE_LOCATION
import android.Manifest.permission.BLUETOOTH_CONNECT
import android.Manifest.permission.BLUETOOTH_SCAN
import android.content.pm.PackageManager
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
class BeaconActivity : ComponentActivity() {

  val viewModel by viewModels<BeaconViewModel>()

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
      ) != PackageManager.PERMISSION_GRANTED || ActivityCompat.checkSelfPermission(
        this,
        BLUETOOTH_SCAN
      ) != PackageManager.PERMISSION_GRANTED || ActivityCompat.checkSelfPermission(
        this,
        ACCESS_FINE_LOCATION
      ) != PackageManager.PERMISSION_GRANTED
    ) {
      setContent {
        SuperBasicBoringLayout {
          MissingPermissionsComponent()
        }
      }
    } else {
      setContent {
        SuperBasicBoringLayout {
          BeaconComponent(viewModel)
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
  fun BeaconComponent(viewModel: BeaconViewModel) {
    val data by viewModel.data.collectAsStateWithLifecycle()
    val buttonText by viewModel.buttonText.collectAsStateWithLifecycle()
    Text("Discovered Beacons:")
    data.forEach {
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
