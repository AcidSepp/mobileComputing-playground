package com.example.mobilecomputingplayground

import android.app.ActivityManager
import android.content.Intent
import android.content.IntentFilter
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.core.net.toUri
import com.example.mobilecomputingplayground.bluetooth.beacon.BeaconActivity
import com.example.mobilecomputingplayground.bluetooth.classic.ClassicActivity
import com.example.mobilecomputingplayground.bluetooth.hid.HidActivity
import com.example.mobilecomputingplayground.bluetooth.le.LeActivity
import com.example.mobilecomputingplayground.cookies.CookieClickerActivity
import com.example.mobilecomputingplayground.sensors.SensorActivity
import com.example.mobilecomputingplayground.settings.SettingsActivity
import com.example.mobilecomputingplayground.ui.theme.MobileComputingPlaygroundTheme

class MainActivity : ComponentActivity() {

  // In the parent Activity, declared as a property (not inside onClick)
  private val launcher = registerForActivityResult(
    ActivityResultContracts.StartActivityForResult()
  ) { result ->
    topText = "Child Activity result " + result.resultCode.toString()
    Log.i(
      "testerei",
      result.data.toString()
    )
  }

  private var topText by mutableStateOf("Top")


  @OptIn(ExperimentalMaterial3Api::class)
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()

    registerReceiver(
      MyBroadcastReceiver(),
      IntentFilter(Intent.ACTION_AIRPLANE_MODE_CHANGED)
    )

    val am = getSystemService(ActivityManager::class.java)
    am.appTasks.forEach { task ->
      val info = task.taskInfo
      Log.d(
        "BackStack",
        "base=${info!!.baseActivity?.className} " + "top=${info.topActivity?.className} count=${info.numActivities}"
      )
    }

    setContent {
      MobileComputingPlaygroundTheme {

        Scaffold(
          modifier = Modifier.fillMaxSize(),
          topBar = {
            TopAppBar(
              title = {
                Text(topText)
              },
              colors = TopAppBarDefaults.topAppBarColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                titleContentColor = MaterialTheme.colorScheme.primary,
              ),
            )
          },
          content = {
            Column(
              modifier = Modifier
                .padding(it)
                .fillMaxSize(),
              verticalArrangement = Arrangement.Center,
              horizontalAlignment = Alignment.CenterHorizontally
            ) {
              Button({
                       // https://developer.android.com/training/basics/intents/sending
                       Intent(
                         Intent.ACTION_VIEW,
                         "https://haw-landshut.de".toUri()
                       ).also {
                         startActivity(it)
                       }
                     }) {
                Text("Open haw-landshut.de")
              }
              Button({
                       val myIntent = Intent(
                         this@MainActivity,
                         SensorActivity::class.java
                       )
                       myIntent.putExtra(
                         "myKey",
                         "some Value"
                       )
                       this@MainActivity.startActivity(myIntent)
                     }) {
                Text("Open Sensor Activity")
              }
              Button({
                       val myIntent = Intent(
                         this@MainActivity,
                         PokemonActivity::class.java
                       )
                       this@MainActivity.startActivity(myIntent)
                     }) {
                Text("Open Pokemon Activity")
              }

              Button({
                       val myIntent = Intent()
                       myIntent.setClass(
                         this@MainActivity,
                         ChildActivity::class.java
                       )
                       launcher.launch(myIntent)
                     }) {
                Text("Open Child Activity")
              }

              Button({
                       val myIntent = Intent(
                         this@MainActivity,
                         MainActivity::class.java
                       )
                       this@MainActivity.startActivity(myIntent)
                     }) {
                Text("Open Main Activity")
              }

              Button(
                {
                  Intent(Intent.ACTION_MAIN).also {
                    it.`package` = "com.google.android.youtube"
                    startActivity(it)
                  }
                }) {
                Text("Open Youtube")
              }

              Button({
                       val myIntent = Intent(
                         this@MainActivity,
                         CookieClickerActivity::class.java
                       )
                       this@MainActivity.startActivity(myIntent)
                     }) {
                Text("Open Cookie Clicker Activity")
              }

              Button({
                       val myIntent = Intent(
                         this@MainActivity,
                         SettingsActivity::class.java
                       )
                       this@MainActivity.startActivity(myIntent)
                     }) {
                Text("Open Settings Activity")
              }

              Button({
                       val myIntent = Intent(
                         this@MainActivity,
                         BeaconActivity::class.java
                       )
                       this@MainActivity.startActivity(myIntent)
                     }) {
                Text("Open Bluetooth Beacon Activity")
              }

              Button({
                       val myIntent = Intent(
                         this@MainActivity,
                         LeActivity::class.java
                       )
                       this@MainActivity.startActivity(myIntent)
                     }) {
                Text("Open Bluetooth Le Activity")
              }

              Button({
                       val myIntent = Intent(
                         this@MainActivity,
                         ClassicActivity::class.java
                       )
                       this@MainActivity.startActivity(myIntent)
                     }) {
                Text("Open Bluetooth Classic Activity")
              }

              Button({
                       val myIntent = Intent(
                         this@MainActivity,
                         HidActivity::class.java
                       )
                       this@MainActivity.startActivity(myIntent)
                     }) {
                Text("Open Bluetooth HID Activity")
              }
            }
          })
      }
    }
  }
}


