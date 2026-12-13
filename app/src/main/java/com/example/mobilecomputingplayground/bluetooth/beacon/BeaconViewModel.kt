package com.example.mobilecomputingplayground.bluetooth.beacon

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.text.DecimalFormat
import javax.inject.Inject

@HiltViewModel
class BeaconViewModel @Inject constructor(private val beaconModel: BeaconModel) :
  ViewModel() {

  val data = beaconModel.dataFlow.map {
    it.map { beacon ->
      "${beacon.bluetoothName}: ${beacon.distance.oneDecimal()}m"
    }.toList()
  }.stateIn(
    viewModelScope,
    SharingStarted.WhileSubscribed(),
    listOf()
  )

  fun start() {
    viewModelScope.launch(Dispatchers.IO) {
      beaconModel.start()
    }
  }

  fun stop() {
    viewModelScope.launch(Dispatchers.IO) {
      beaconModel.stop()
    }
  }
}


fun Number.oneDecimal(): String = DecimalFormat("#.#").format(this)

