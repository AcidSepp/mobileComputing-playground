package com.example.mobilecomputingplayground.bluetooth.le

import android.Manifest.permission.ACCESS_FINE_LOCATION
import android.Manifest.permission.BLUETOOTH_CONNECT
import android.Manifest.permission.BLUETOOTH_SCAN
import android.bluetooth.BluetoothDevice
import android.bluetooth.le.BluetoothLeScanner
import android.bluetooth.le.ScanCallback
import android.bluetooth.le.ScanResult
import android.content.Context
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.annotation.RequiresPermission
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import javax.inject.Inject

class LeModel @Inject constructor(
  val bluetoothLeScanner: BluetoothLeScanner,
  @ApplicationContext val context: Context,
) {

  val devices = MutableStateFlow(listOf<BluetoothDevice>())

  @RequiresApi(Build.VERSION_CODES.P)
  @RequiresPermission(allOf = [BLUETOOTH_CONNECT, BLUETOOTH_SCAN, ACCESS_FINE_LOCATION])
  private val callback = object : ScanCallback() {

    @RequiresApi(Build.VERSION_CODES.P)
    @RequiresPermission(allOf = [BLUETOOTH_CONNECT, BLUETOOTH_SCAN])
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
  }

  @RequiresApi(Build.VERSION_CODES.P)
  @RequiresPermission(allOf = [BLUETOOTH_CONNECT, BLUETOOTH_SCAN, ACCESS_FINE_LOCATION])
  fun start() {
    bluetoothLeScanner.startScan(callback)
  }

  @RequiresApi(Build.VERSION_CODES.P)
  @RequiresPermission(allOf = [BLUETOOTH_CONNECT, BLUETOOTH_SCAN, ACCESS_FINE_LOCATION])
  fun stop() {
    bluetoothLeScanner.stopScan(callback)
  }

}
