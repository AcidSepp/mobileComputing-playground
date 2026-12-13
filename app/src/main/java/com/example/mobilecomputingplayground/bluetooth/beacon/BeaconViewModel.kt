package com.example.mobilecomputingplayground.bluetooth.beacon

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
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

  fun toggle() {
    if (!isRunning.value) {
      start()
    } else {
      stop()
    }
  }

  fun stop() {
    viewModelScope.launch(Dispatchers.IO) {
      isRunning.value = false
      beaconModel.stop()
    }
  }

  fun start() {
    viewModelScope.launch(Dispatchers.IO) {
      isRunning.value = true
      beaconModel.start()
    }
  }
}

fun Number.oneDecimal(): String = DecimalFormat("#.#").format(this)

