package com.example.mobilecomputingplayground.bluetooth.hid

import android.Manifest.permission.ACCESS_FINE_LOCATION
import android.Manifest.permission.BLUETOOTH_CONNECT
import android.Manifest.permission.BLUETOOTH_SCAN
import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothDevice
import android.bluetooth.BluetoothHidDevice
import android.bluetooth.BluetoothHidDeviceAppSdpSettings
import android.bluetooth.BluetoothProfile
import android.content.Context
import android.content.Intent
import android.content.Intent.FLAG_ACTIVITY_NEW_TASK
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.annotation.RequiresPermission
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.combine
import java.util.concurrent.Executors
import javax.inject.Inject


class HidModel @Inject constructor(
  val bluetoothAdapter: BluetoothAdapter,
  @ApplicationContext val context: Context,
) {

  private val host = MutableStateFlow<BluetoothDevice?>(null)
  private val hid = MutableStateFlow<BluetoothHidDevice?>(null)

  val isConnected: Flow<Boolean> =
    host.combine(hid) { a, b -> a != null && b != null }

  private val callback =
    @RequiresApi(Build.VERSION_CODES.P) object : BluetoothHidDevice.Callback() {
      override fun onConnectionStateChanged(
        device: BluetoothDevice,
        state: Int,
      ) {
        host.value =
          if (state == BluetoothProfile.STATE_CONNECTED) device else null
      }
    }

  // @formatter:off
  private val descriptor = byteArrayOf(
    0x05,0x01, 0x09,0x06, 0xA1.toByte(),0x01, 0x85.toByte(),0x01,        // Keyboard, Report ID 1
    0x05,0x07, 0x19,0xE0.toByte(), 0x29,0xE7.toByte(), 0x15,0x00, 0x25,0x01,
    0x75,0x01, 0x95.toByte(),0x08, 0x81.toByte(),0x02,                     // modifiers
    0x95.toByte(),0x01, 0x75,0x08, 0x81.toByte(),0x01,                     // reserved
    0x95.toByte(),0x06, 0x75,0x08, 0x15,0x00, 0x25,0x65,
    0x05,0x07, 0x19,0x00, 0x29,0x65, 0x81.toByte(),0x00,                   // 6 keys
    0xC0.toByte()
  )
  // @formatter:on

  @RequiresApi(Build.VERSION_CODES.P)
  private val sdp = BluetoothHidDeviceAppSdpSettings(
    "My Keyboard",
    "Android HID",
    "Me",
    BluetoothHidDevice.SUBCLASS1_KEYBOARD,
    descriptor
  )

  private val profileListener = object : BluetoothProfile.ServiceListener {
    @RequiresApi(Build.VERSION_CODES.P)
    @RequiresPermission(allOf = [BLUETOOTH_CONNECT, BLUETOOTH_SCAN, ACCESS_FINE_LOCATION])
    override fun onServiceConnected(
      profile: Int,
      proxy: BluetoothProfile?,
    ) {
      hid.value = proxy as BluetoothHidDevice
      hid.value!!.registerApp(
        sdp,
        null,
        null,
        Executors.newSingleThreadExecutor(),
        callback
      )
    }

    override fun onServiceDisconnected(profile: Int) {
      hid.value = null
    }
  }

  @RequiresApi(Build.VERSION_CODES.P)
  @RequiresPermission(allOf = [BLUETOOTH_CONNECT, BLUETOOTH_SCAN, ACCESS_FINE_LOCATION])
  fun start() {
    bluetoothAdapter.getProfileProxy(
      context,
      profileListener,
      BluetoothProfile.HID_DEVICE
    )
  }

  @RequiresApi(Build.VERSION_CODES.P)
  @RequiresPermission(allOf = [BLUETOOTH_CONNECT, BLUETOOTH_SCAN, ACCESS_FINE_LOCATION])
  fun typeA() {
    if (hid.value != null) {
      hid.value!!.sendReport(
        host.value,
        1,
        // @formatter:off
        byteArrayOf(0, 0, 0x04, 0, 0, 0, 0, 0)
        // @formatter:on
      )
      hid.value!!.sendReport(
        host.value,
        1,
        ByteArray(8)
      )
    }
  }

  @RequiresApi(Build.VERSION_CODES.P)
  @RequiresPermission(allOf = [BLUETOOTH_CONNECT, BLUETOOTH_SCAN, ACCESS_FINE_LOCATION])
  fun makeDiscoverable() {
    context.startActivity(
      Intent(BluetoothAdapter.ACTION_REQUEST_DISCOVERABLE).putExtra(
        BluetoothAdapter.EXTRA_DISCOVERABLE_DURATION,
        120
      ).also {
        it.addFlags(FLAG_ACTIVITY_NEW_TASK)
      }
    )
  }

}
