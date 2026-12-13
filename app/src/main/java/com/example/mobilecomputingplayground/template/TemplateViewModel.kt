package com.example.mobilecomputingplayground.template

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
class TemplateViewModel @Inject constructor(val templateModel: TemplateModel) :
  ViewModel() {


  var data: StateFlow<String> = templateModel.dataFlow.stateIn(
    viewModelScope,
    SharingStarted.WhileSubscribed(),
    ""
  )


  fun update(new: String) {
    viewModelScope.launch(Dispatchers.IO) {
      templateModel.update(new)
    }
  }
}
