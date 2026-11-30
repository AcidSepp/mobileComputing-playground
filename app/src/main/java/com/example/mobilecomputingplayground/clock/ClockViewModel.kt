package com.example.mobilecomputingplayground.clock

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlin.time.Instant

class ClockViewModel : ViewModel() {
  private val clockModel: ClockModel = ClockModel()

  val time: StateFlow<String> = clockModel.clockFlow.map {
    val instant = Instant.fromEpochMilliseconds(it)
    instant.toString()
  }.stateIn(
    viewModelScope,
    SharingStarted.WhileSubscribed(),
    ""
  )
}
