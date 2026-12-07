package com.example.mobilecomputingplayground

import android.Manifest.permission.BLUETOOTH_CONNECT
import android.Manifest.permission.BLUETOOTH_SCAN
import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothDevice
import android.bluetooth.BluetoothHidDevice
import android.bluetooth.BluetoothHidDeviceAppSdpSettings
import android.bluetooth.BluetoothManager
import android.bluetooth.BluetoothProfile
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Build
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.annotation.RequiresApi
import androidx.annotation.RequiresPermission
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import java.util.concurrent.Executors

private var host: BluetoothDevice? = null
private var hid: BluetoothHidDevice? = null

class BluetoothActivity : ComponentActivity() {


  private val descriptor = byteArrayOf(
    0x05,
    0x01,
    0x09,
    0x06,
    0xA1.toByte(),
    0x01,
    0x85.toByte(),
    0x01,        // Keyboard, Report ID 1
    0x05,
    0x07,
    0x19,
    0xE0.toByte(),
    0x29,
    0xE7.toByte(),
    0x15,
    0x00,
    0x25,
    0x01,
    0x75,
    0x01,
    0x95.toByte(),
    0x08,
    0x81.toByte(),
    0x02,                     // modifiers
    0x95.toByte(),
    0x01,
    0x75,
    0x08,
    0x81.toByte(),
    0x01,                     // reserved
    0x95.toByte(),
    0x06,
    0x75,
    0x08,
    0x15,
    0x00,
    0x25,
    0x65,
    0x05,
    0x07,
    0x19,
    0x00,
    0x29,
    0x65,
    0x81.toByte(),
    0x00,                   // 6 keys
    0xC0.toByte()
  )

  @RequiresApi(Build.VERSION_CODES.P)
  private val sdp = BluetoothHidDeviceAppSdpSettings(
    "My Keyboard",
    "Android HID",
    "Me",
    BluetoothHidDevice.SUBCLASS1_KEYBOARD,
    descriptor
  )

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

  private val callback = @RequiresApi(Build.VERSION_CODES.P)
  object : BluetoothHidDevice.Callback() {
    override fun onAppStatusChanged(
      device: BluetoothDevice?,
      registered: Boolean,
    ) {
      Log.d(
        "HID",
        "registered=$registered"
      )
    }

    override fun onConnectionStateChanged(
      device: BluetoothDevice,
      state: Int,
    ) {
      host = if (state == BluetoothProfile.STATE_CONNECTED) device else null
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
      BluetoothContent(devices)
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

    bluetoothAdapter.getProfileProxy(
      this,
      object : BluetoothProfile.ServiceListener {
        @RequiresPermission(BLUETOOTH_CONNECT)
        override fun onServiceConnected(
          profile: Int,
          proxy: BluetoothProfile?,
        ) {
          hid = proxy as BluetoothHidDevice
          hid!!.registerApp(
            sdp,
            null,
            null,
            Executors.newSingleThreadExecutor(),
            callback
          )
        }

        override fun onServiceDisconnected(profile: Int) {
          hid = null
        }
      },
      BluetoothProfile.HID_DEVICE
    )

    startActivity(
      Intent(BluetoothAdapter.ACTION_REQUEST_DISCOVERABLE).putExtra(
        BluetoothAdapter.EXTRA_DISCOVERABLE_DURATION,
        120
      )
    )
  }

  @RequiresPermission(BLUETOOTH_SCAN)
  override fun onDestroy() {
    super.onDestroy()
    unregisterReceiver(receiver)
  }
}

@Composable
@RequiresApi(Build.VERSION_CODES.S)
@RequiresPermission(allOf = [BLUETOOTH_CONNECT, BLUETOOTH_SCAN])
fun BluetoothContent(devices: MutableState<List<String>>) {
  val devicesRemembered by remember {
    devices
  }
  VeryBasicLayout {
    devicesRemembered.forEach {
      Text(it)
    }

    Button(onClick = {
      if (hid != null) {
        hid?.sendReport(
          host,
          1,
          byteArrayOf(
            0,
            0,
            0x04,
            0,
            0,
            0,
            0,
            0
          )
        ) // 'a' down
        hid?.sendReport(
          host,
          1,
          ByteArray(8)
        )
      }
    }) {
      Text("Type A!!!")
    }
  }
}
