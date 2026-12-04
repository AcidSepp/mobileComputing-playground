package com.example.mobilecomputingplayground.room

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.lifecycle.lifecycleScope
import androidx.room3.Room
import androidx.sqlite.driver.AndroidSQLiteDriver
import kotlinx.coroutines.launch

class RoomActivity : ComponentActivity() {

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)

    val userDao = Room.databaseBuilder<RoomExampleDatabase>(
      this,
      "room_example_user_database"
    ).setDriver(AndroidSQLiteDriver()).build().userDao()



    lifecycleScope.launch {
      userDao.getAll().collect {
        Log.d(
          "testerei",
          it.toString()
        )
      }

      val exampleUser0 = ExampleUser(
        789,
        "Blau",
        "Purzelsberger"
      )

      userDao.insert(exampleUser0)
    }
  }

}
