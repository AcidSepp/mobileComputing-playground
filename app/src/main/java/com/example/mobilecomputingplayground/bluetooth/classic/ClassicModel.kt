package com.example.mobilecomputingplayground.bluetooth.classic

import android.Manifest.permission.BLUETOOTH_CONNECT
import android.Manifest.permission.BLUETOOTH_SCAN
import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothDevice
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.annotation.RequiresPermission
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import javax.inject.Inject

class ClassicModel @Inject constructor(
  val bluetoothAdapter: BluetoothAdapter,
  @ApplicationContext val context: Context,
) {

  val devices = MutableStateFlow(listOf<BluetoothDevice>())

  val receiver = object : BroadcastReceiver() {
    @RequiresPermission(allOf = [BLUETOOTH_CONNECT, BLUETOOTH_SCAN])
    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    override fun onReceive(
      context: Context,
      intent: Intent,
    ) {
      when (intent.action) {
        BluetoothDevice.ACTION_FOUND -> {
          val device = intent.getParcelableExtra(
            BluetoothDevice.EXTRA_DEVICE,
            BluetoothDevice::class.java
          )
          if (device?.name != null) {
            val mutableSet = devices.value.toMutableSet()
            mutableSet.add(device)
            devices.value = mutableSet.toList()
          }
        }
      }
    }
  }

  @RequiresApi(Build.VERSION_CODES.P)
  @RequiresPermission(allOf = [BLUETOOTH_CONNECT, BLUETOOTH_SCAN])
  fun start() {
    val filter = IntentFilter(BluetoothDevice.ACTION_FOUND)
    context.registerReceiver(
      receiver,
      filter
    )
    bluetoothAdapter.startDiscovery()
  }

  fun stop() {
    context.unregisterReceiver(receiver)
  }

}
