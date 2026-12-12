@file:OptIn(ExperimentalCoroutinesApi::class)

package com.example.mobilecomputingplayground.cookies

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CookieViewModel @Inject constructor(val cookieModel: CookieModel) :
  ViewModel() {

  private val mutableUserId: MutableStateFlow<Int> = MutableStateFlow(0)
  var userId: StateFlow<Int> = mutableUserId

  var clicks: StateFlow<Int> = mutableUserId.flatMapLatest {
    cookieModel.getUserScoreFlow(it)
  }.stateIn(
    viewModelScope,
    SharingStarted.WhileSubscribed(),
    0
  )

  fun cheating() {
    viewModelScope.launch(Dispatchers.IO) {
      while (true) {
        delay(100)
        cookieModel.incrementScoreForUser(0)
      }
    }
  }

  fun increment() {
    viewModelScope.launch(Dispatchers.IO) {
      cookieModel.incrementScoreForUser(mutableUserId.value)
    }
  }

  fun changeUser(newUserId: Int) {
    mutableUserId.value = newUserId
  }
}
