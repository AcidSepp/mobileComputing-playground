package com.example.mobilecomputingplayground.bluetooth.le

import android.Manifest.permission.ACCESS_FINE_LOCATION
import android.Manifest.permission.BLUETOOTH_CONNECT
import android.Manifest.permission.BLUETOOTH_SCAN
import android.bluetooth.BluetoothDevice
import android.bluetooth.le.BluetoothLeScanner
import android.bluetooth.le.ScanCallback
import android.bluetooth.le.ScanResult
import android.content.Context
import androidx.annotation.RequiresPermission
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import javax.inject.Inject

class LeModel @Inject constructor(
  val scanner: BluetoothLeScanner,
  @ApplicationContext val context: Context,
) {

  val devices = MutableStateFlow(listOf<BluetoothDevice>())

  @RequiresPermission(allOf = [BLUETOOTH_CONNECT, BLUETOOTH_SCAN, ACCESS_FINE_LOCATION])
  private val callback = object : ScanCallback() {

    @RequiresPermission(allOf = [BLUETOOTH_CONNECT, BLUETOOTH_SCAN, ACCESS_FINE_LOCATION])
    override fun onScanResult(
      callbackType: Int,
      result: ScanResult?,
    ) {
      if (result?.device != null) {
        if (result.device.name != null && !devices.value.contains(result.device)) {
          val newList = mutableListOf(result.device)
          newList.addAll(devices.value)
          devices.value = newList
        }
      }
    }
  }

  @RequiresPermission(allOf = [BLUETOOTH_CONNECT, BLUETOOTH_SCAN, ACCESS_FINE_LOCATION])
  fun start() {
    scanner.startScan(callback)
  }

  @RequiresPermission(allOf = [BLUETOOTH_CONNECT, BLUETOOTH_SCAN, ACCESS_FINE_LOCATION])
  fun stop() {
    scanner.stopScan(callback)
  }

}
