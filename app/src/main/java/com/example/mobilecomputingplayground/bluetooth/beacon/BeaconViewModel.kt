package com.example.mobilecomputingplayground.bluetooth.beacon

import android.Manifest.permission.ACCESS_FINE_LOCATION
import android.Manifest.permission.BLUETOOTH_CONNECT
import android.Manifest.permission.BLUETOOTH_SCAN
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.annotation.RequiresPermission
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import java.text.DecimalFormat
import javax.inject.Inject

@HiltViewModel
class BeaconViewModel @Inject constructor(private val beaconModel: BeaconModel) :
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

  val data = beaconModel.dataFlow.map {
    it.sortedBy { beacon -> beacon.bluetoothName }.map { beacon ->
      "${beacon.bluetoothName}: ${beacon.distance.oneDecimal()}m"
    }.toList()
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
      beaconModel.stop()
  }

  @RequiresApi(Build.VERSION_CODES.TIRAMISU)
  @RequiresPermission(allOf = [BLUETOOTH_CONNECT, BLUETOOTH_SCAN, ACCESS_FINE_LOCATION])
  fun start() {
      isRunning.value = true
      beaconModel.start()
  }
}

fun Number.oneDecimal(): String = DecimalFormat("#.#").format(this)

