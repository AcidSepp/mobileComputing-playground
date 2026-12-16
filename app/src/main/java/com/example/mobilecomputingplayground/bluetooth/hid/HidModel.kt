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

  val isConnected: Flow<Boolean> = host.combine(hid) { a, b ->
    a != null && b != null
  }

  private val callback = object : BluetoothHidDevice.Callback() {
    override fun onConnectionStateChanged(
      device: BluetoothDevice,
      state: Int,
    ) {
      host.value =
        if (state == BluetoothProfile.STATE_CONNECTED) device else null
    }
  }

  private val profileListener = object : BluetoothProfile.ServiceListener {
    @RequiresPermission(allOf = [BLUETOOTH_CONNECT, BLUETOOTH_SCAN, ACCESS_FINE_LOCATION])
    override fun onServiceConnected(
      profile: Int,
      proxy: BluetoothProfile?,
    ) {
      hid.value = proxy as BluetoothHidDevice
      hid.value!!.registerApp(
        SDP,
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

  @RequiresPermission(allOf = [BLUETOOTH_CONNECT, BLUETOOTH_SCAN, ACCESS_FINE_LOCATION])
  fun start() {
    bluetoothAdapter.getProfileProxy(
      context,
      profileListener,
      BluetoothProfile.HID_DEVICE
    )
  }

  fun stop() {
    bluetoothAdapter.closeProfileProxy(
      123,
      hid.value
    )
  }

  @RequiresPermission(allOf = [BLUETOOTH_CONNECT, BLUETOOTH_SCAN, ACCESS_FINE_LOCATION])
  fun click() {
    if (hid.value != null) {
      val pressedButtons = PRESS_LFTT_MOUSE
      val mouseX = 0.toByte()
      val mouseY = 0.toByte()

      hid.value!!.sendReport(
        host.value,
        1,
        // @formatter:off
        byteArrayOf(pressedButtons, mouseX, mouseY)
        // @formatter:on
      )
      hid.value!!.sendReport(
        host.value,
        1,
        ByteArray(8)
      )
    }
  }

  @RequiresPermission(allOf = [BLUETOOTH_CONNECT, BLUETOOTH_SCAN, ACCESS_FINE_LOCATION])
  fun makeDiscoverable() {
    context.startActivity(
      Intent(BluetoothAdapter.ACTION_REQUEST_DISCOVERABLE).putExtra(
        BluetoothAdapter.EXTRA_DISCOVERABLE_DURATION,
        120
      ).also {
        it.addFlags(FLAG_ACTIVITY_NEW_TASK)
      })
  }

  companion object {
    val PRESS_LFTT_MOUSE = 0b01.toByte()
    val PRESS_LEFT_MOUSE = 0b10.toByte()
    val PRESS_MIDDLE_MOUSE = 0b100.toByte()

    // see https://bytescope.dev/en/hid-inspector/
    val DESCRIPTOR =
      "05 01 09 02 a1 01 09 01 a1 00 05 09 19 01 29 03 15 00 25 01 95 03 75 01 81 02 95 01 75 05 81 01 05 01 09 30 09 31 15 81 25 7f 75 08 95 02 81 06 c0 c0".split(" ")
        .map {
          it.hexToInt().toByte()
        }.toByteArray()
    private val SDP = BluetoothHidDeviceAppSdpSettings(
      "My Keyboard",
      "Android HID",
      "Me",
      BluetoothHidDevice.SUBCLASS1_MOUSE,
      DESCRIPTOR
    )
  }

}
