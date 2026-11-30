package com.example.mobilecomputingplayground.clock

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.flow
import kotlin.time.Duration.Companion.seconds

class ClockModel {
  val clockFlow = flow {
    while (true) {
      emit(System.currentTimeMillis())
      delay(1.seconds)
    }
  }
}
