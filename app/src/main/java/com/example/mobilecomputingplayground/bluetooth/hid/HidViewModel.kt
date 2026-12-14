package com.example.mobilecomputingplayground.bluetooth.hid

import android.Manifest.permission.ACCESS_FINE_LOCATION
import android.Manifest.permission.BLUETOOTH_CONNECT
import android.Manifest.permission.BLUETOOTH_SCAN
import androidx.annotation.RequiresPermission
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class HidViewModel @Inject constructor(val hidModel: HidModel) : ViewModel() {

  var connected: StateFlow<Boolean> = hidModel.isConnected.stateIn(
    viewModelScope,
    SharingStarted.WhileSubscribed(),
    false
  )

  @RequiresPermission(allOf = [BLUETOOTH_CONNECT, BLUETOOTH_SCAN, ACCESS_FINE_LOCATION])
  fun typeA() {
    hidModel.typeA()
  }

  @RequiresPermission(allOf = [BLUETOOTH_CONNECT, BLUETOOTH_SCAN, ACCESS_FINE_LOCATION])
  fun start() {
    hidModel.start()
  }

  @RequiresPermission(allOf = [BLUETOOTH_CONNECT, BLUETOOTH_SCAN, ACCESS_FINE_LOCATION])
  fun makeDiscoverable() {
    hidModel.makeDiscoverable()
  }

  fun stop() {
    hidModel.stop()
  }
}
