@file:OptIn(ExperimentalCoroutinesApi::class)

package com.example.mobilecomputingplayground.cookies

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class CookieViewModel @Inject constructor(val cookieModel: CookieModel) :
  ViewModel() {

  val mutableUserId: MutableStateFlow<Int> = TODO()
  var userId: StateFlow<Int> = TODO()

  var clicks: StateFlow<Int> = TODO()

  fun increment() {

  }

  fun changeUser(newUserId: Int) {

  }
}
