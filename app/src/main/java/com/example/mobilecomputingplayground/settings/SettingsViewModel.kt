package com.example.mobilecomputingplayground.settings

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
class SettingsViewModel @Inject constructor(val model: SettingsModel) :
  ViewModel() {

  val value: StateFlow<Float> = model.valueFlow.stateIn(
    viewModelScope,
    SharingStarted.WhileSubscribed(),
    1.0f
  )

  fun changeValue(newValue: Float) {
    viewModelScope.launch(Dispatchers.IO) {
      model.changeValue(newValue)
    }
  }
}
