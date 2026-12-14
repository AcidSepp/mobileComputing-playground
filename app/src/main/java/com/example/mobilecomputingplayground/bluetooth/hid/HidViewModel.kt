package com.example.mobilecomputingplayground.bluetooth.hid

import android.Manifest.permission.ACCESS_FINE_LOCATION
import android.Manifest.permission.BLUETOOTH_CONNECT
import android.Manifest.permission.BLUETOOTH_SCAN
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.annotation.RequiresPermission
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HidViewModel @Inject constructor(val hidModel: HidModel) : ViewModel() {

  var connected: StateFlow<Boolean> = hidModel.isConnected.stateIn(
    viewModelScope,
    SharingStarted.WhileSubscribed(),
    false
  )

  @RequiresApi(Build.VERSION_CODES.P)
  @RequiresPermission(allOf = [BLUETOOTH_CONNECT, BLUETOOTH_SCAN, ACCESS_FINE_LOCATION])
  fun typeA() = viewModelScope.launch(Dispatchers.IO) {
    hidModel.typeA()
  }

  @RequiresApi(Build.VERSION_CODES.P)
  @RequiresPermission(allOf = [BLUETOOTH_CONNECT, BLUETOOTH_SCAN, ACCESS_FINE_LOCATION])
  fun start() = viewModelScope.launch(Dispatchers.IO) {
    hidModel.start()
  }

  @RequiresApi(Build.VERSION_CODES.P)
  @RequiresPermission(allOf = [BLUETOOTH_CONNECT, BLUETOOTH_SCAN, ACCESS_FINE_LOCATION])
  fun makeDiscoverable() = viewModelScope.launch(Dispatchers.IO) {
    hidModel.makeDiscoverable()
  }
}
