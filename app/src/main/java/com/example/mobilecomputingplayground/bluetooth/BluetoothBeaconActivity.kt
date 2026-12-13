package com.example.mobilecomputingplayground.bluetooth

import android.Manifest
import android.content.ContentValues.TAG
import android.os.Build
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.annotation.RequiresApi
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.lifecycle.Observer
import com.davidgyoungtech.beaconparsers.IBeaconParser
import com.example.mobilecomputingplayground.VeryBasicLayout
import org.altbeacon.beacon.Beacon
import org.altbeacon.beacon.BeaconManager
import org.altbeacon.beacon.BeaconRegion


class BluetoothBeaconActivity : ComponentActivity() {

  val devices = mutableStateOf(listOf<Beacon>())

  val rangingObserver = Observer<Collection<Beacon>> { beacons ->
    Log.d(
      TAG,
      "Ranged: ${beacons.count()} beacons"
    )
    val listOf = beacons.toList()
    devices.value = listOf
  }

  @RequiresApi(Build.VERSION_CODES.S)
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)

    requestPermissions(
      arrayOf(
        Manifest.permission.ACCESS_FINE_LOCATION,
        Manifest.permission.BLUETOOTH_SCAN,
        Manifest.permission.BLUETOOTH_CONNECT
      ),
      123
    )

    val beaconManager = BeaconManager.getInstanceForApplication(this)
    beaconManager.beaconParsers.add(IBeaconParser())

    val region = BeaconRegion(
      "wildcard altbeacon",
      IBeaconParser(),
      null,
      null,
      null
    )

    val vm = beaconManager.getRegionViewModel(region)
    vm.rangedBeacons.observe(
      this,
      rangingObserver
    )

    beaconManager.startRangingBeacons(region)

    setContent {
      BluetoothBeaconContent(devices)
    }
  }
}

@Composable
fun BluetoothBeaconContent(devices: MutableState<List<Beacon>>) {
  val devicesRemembered by remember {
    devices
  }
  VeryBasicLayout {
    Text("Bluetooth Beacon result:")
    devicesRemembered.forEach {
      Text("${it.bluetoothName}: ${it.distance}m")
    }
  }
}
