package com.example.mobilecomputingplayground.template

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import kotlin.time.Duration.Companion.seconds

class TemplateModel @Inject constructor() {

  private var data = "template"

  val dataFlow = flow {
    while (true) {
      delay(1.seconds)
      emit(data)
    }
  }

  suspend fun update(new: String) {
    data = new
  }

}
