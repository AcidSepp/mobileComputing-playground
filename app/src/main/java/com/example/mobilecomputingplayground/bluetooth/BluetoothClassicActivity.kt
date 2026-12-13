package com.example.mobilecomputingplayground

import android.Manifest.permission.BLUETOOTH_CONNECT
import android.Manifest.permission.BLUETOOTH_SCAN
import android.bluetooth.BluetoothDevice
import android.bluetooth.BluetoothManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.annotation.RequiresApi
import androidx.annotation.RequiresPermission
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember

class BluetoothClassicActivity : ComponentActivity() {

  val devices = mutableStateOf(listOf<String>())

  val receiver = object : BroadcastReceiver() {

    @RequiresPermission(allOf = [BLUETOOTH_CONNECT, BLUETOOTH_SCAN])
    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    override fun onReceive(
      context: Context,
      intent: Intent,
    ) {
      val action: String = intent.action!!
      when (action) {
        BluetoothDevice.ACTION_FOUND -> {
          val device: BluetoothDevice = intent.getParcelableExtra(
            BluetoothDevice.EXTRA_DEVICE,
            BluetoothDevice::class.java
          )!!

          if (device.name != null && !devices.value.contains(device.name)) {
            val newList = mutableListOf(device.name)
            newList.addAll(devices.value)
            devices.value = newList
          }
        }
      }
    }
  }

  @RequiresApi(Build.VERSION_CODES.S)
  @RequiresPermission(allOf = [BLUETOOTH_CONNECT, BLUETOOTH_SCAN])
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    requestPermissions(
      arrayOf(
        BLUETOOTH_CONNECT,
        BLUETOOTH_SCAN
      ),
      123
    )

    setContent {
      BluetoothClassicContent(devices)
    }

    val systemService = getSystemService(
      BluetoothManager::class.java
    )!!
    val bluetoothAdapter = systemService.adapter!!

    val filter = IntentFilter(BluetoothDevice.ACTION_FOUND)
    registerReceiver(
      receiver,
      filter
    )

    bluetoothAdapter.startDiscovery()
  }

  @RequiresPermission(BLUETOOTH_SCAN)
  override fun onDestroy() {
    super.onDestroy()
    unregisterReceiver(receiver)
  }
}

@Composable
fun BluetoothClassicContent(devices: MutableState<List<String>>) {
  val devicesRemembered by remember {
    devices
  }
  VeryBasicLayout {
    Text("Bluetooth Classic Scan result:")
    devicesRemembered.forEach {
      Text(it)
    }
  }
}
