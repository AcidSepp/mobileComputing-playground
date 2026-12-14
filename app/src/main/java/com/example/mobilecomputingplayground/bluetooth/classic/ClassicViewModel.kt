package com.example.mobilecomputingplayground.bluetooth.classic

import android.Manifest.permission.ACCESS_FINE_LOCATION
import android.Manifest.permission.BLUETOOTH_CONNECT
import android.Manifest.permission.BLUETOOTH_SCAN
import android.annotation.SuppressLint
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.annotation.RequiresPermission
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class ClassicViewModel @Inject constructor(val classicModel: ClassicModel) :
  ViewModel() {

  private var isRunning = MutableStateFlow(false)

  val buttonText = isRunning.map {
    if (it) {
      "Stop Discovery!"
    } else {
      "Start Discovery!"
    }
  }.stateIn(
    viewModelScope,
    SharingStarted.WhileSubscribed(),
    ""
  )

  @SuppressLint("MissingPermission")
  val discoveredDevices: StateFlow<List<String>> = classicModel.devices.map {
    it.map { device ->
      device.name
    }
  }.stateIn(
    viewModelScope,
    SharingStarted.WhileSubscribed(),
    listOf()
  )

  @RequiresApi(Build.VERSION_CODES.TIRAMISU)
  @RequiresPermission(allOf = [BLUETOOTH_CONNECT, BLUETOOTH_SCAN, ACCESS_FINE_LOCATION])
  fun toggle() {
    if (!isRunning.value) {
      start()
    } else {
      stop()
    }
  }

  @RequiresApi(Build.VERSION_CODES.TIRAMISU)
  @RequiresPermission(allOf = [BLUETOOTH_CONNECT, BLUETOOTH_SCAN, ACCESS_FINE_LOCATION])
  fun stop() {
    isRunning.value = false
    classicModel.stop()
  }


  @RequiresApi(Build.VERSION_CODES.TIRAMISU)
  @RequiresPermission(allOf = [BLUETOOTH_CONNECT, BLUETOOTH_SCAN, ACCESS_FINE_LOCATION])
  fun start() {
    isRunning.value = true
    classicModel.start()
  }
}
