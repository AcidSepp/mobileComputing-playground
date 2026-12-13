package com.example.mobilecomputingplayground.bluetooth

import android.annotation.SuppressLint
import android.bluetooth.BluetoothDevice
import android.bluetooth.BluetoothManager
import android.bluetooth.le.ScanCallback
import android.bluetooth.le.ScanResult
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.annotation.RequiresApi
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import com.example.mobilecomputingplayground.VeryBasicLayout


@SuppressLint("MissingPermission")
class BluetoothLeActivity : ComponentActivity() {

  val devices = mutableStateOf(listOf<BluetoothDevice>())

  @RequiresApi(Build.VERSION_CODES.R)
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)

    val systemService = getSystemService(
      BluetoothManager::class.java
    )!!
    val bluetoothAdapter = systemService.adapter!!

    bluetoothAdapter.bluetoothLeScanner!!.startScan(object : ScanCallback() {
      override fun onScanResult(
        callbackType: Int,
        result: ScanResult?,
      ) {
        if (result != null) {
          val device: BluetoothDevice = result.device!!

          if (device.name != null && !devices.value.contains(device)) {
            val newList = mutableListOf(device)
            newList.addAll(devices.value)
            devices.value = newList
          }
        }
      }
    })

    setContent {
      BluetoothLeContent(devices)
    }
  }
}

@RequiresApi(Build.VERSION_CODES.R)
@SuppressLint("MissingPermission")
@Composable
fun BluetoothLeContent(devices: MutableState<List<BluetoothDevice>>) {
  val devicesRemembered by remember {
    devices
  }
  VeryBasicLayout {
    Text("BluetoothLE Scan result:")
    devicesRemembered.forEach {
      Text("Name: ${it.name} Address: ${it.address}")
    }
  }
}
