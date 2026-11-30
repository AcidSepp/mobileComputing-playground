package com.example.mobilecomputingplayground.di

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Text
import com.example.mobilecomputingplayground.VeryBasicLayout

class A : ComponentActivity() {

  var b: B = B(
    C("B"),
    D(E("D"))
  )

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    setContent {
      VeryBasicLayout {
        Text(b.toString())
      }
    }
  }
}
