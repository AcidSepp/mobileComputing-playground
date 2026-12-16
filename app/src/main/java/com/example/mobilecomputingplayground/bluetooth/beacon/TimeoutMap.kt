package com.example.mobilecomputingplayground.bluetooth.beacon

import kotlin.time.Duration
import kotlin.time.Duration.Companion.seconds

class TimeoutMap<T>(val holdDuration: Duration = 30.seconds) {

  var map: Map<T, Long> = mapOf()

  fun refresh(list: Collection<T>) {
    val currentTime = System.currentTimeMillis()
    val newMap = map.toMutableMap()
    list.forEach {
      newMap.remove(it)
      newMap[it] = currentTime
    }
    newMap.forEach { (t, rememberedTime) ->
      if (currentTime - rememberedTime > holdDuration.inWholeMilliseconds) {
        newMap.remove(t)
      }
    }
    map = newMap
  }
}
