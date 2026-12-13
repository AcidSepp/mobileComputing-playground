package com.example.mobilecomputingplayground.bluetooth

import android.Manifest
import android.annotation.SuppressLint
import android.bluetooth.BluetoothManager
import android.bluetooth.le.ScanCallback
import android.bluetooth.le.ScanResult
import android.bluetooth.le.ScanSettings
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
import com.example.mobilecomputingplayground.VeryBasicLayout
import org.altbeacon.beacon.Beacon
import org.altbeacon.beacon.BeaconManager
import org.altbeacon.beacon.BeaconParser
import org.altbeacon.beacon.BeaconRegion
import org.altbeacon.beacon.MonitorNotifier


@SuppressLint("MissingPermission")
class BluetoothBeaconActivity : ComponentActivity() {

  val devices = mutableStateOf(listOf<String>())

  val rangingObserver = Observer<Collection<Beacon>> { beacons ->
    Log.d(
      TAG,
      "Ranged: ${beacons.count()} beacons"
    )
    for (beacon: Beacon in beacons) {
      Log.d(
        TAG,
        "${beacon.bluetoothAddress} about ${beacon.distance} meters away"
      )
      if (beacon.bluetoothAddress != null && !devices.value.contains(beacon.bluetoothAddress)) {
        val newList = mutableListOf(beacon.bluetoothAddress)
        newList.addAll(devices.value)
        devices.value = newList
      }
    }
  }

  val monitoringObserver = Observer<Int> { state ->
    if (state == MonitorNotifier.INSIDE) {
      Log.d(
        TAG,
        "Detected beacons(s)"
      )
    } else {
      Log.d(
        TAG,
        "Stopped detect beacons"
      )
    }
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

//    BeaconManager.setDebug(true)
    val beaconManager = BeaconManager.getInstanceForApplication(this)
    // If you wish to detect a different type of beacon than AltBeacon, use a different beacon parser for that beacon type in the line below
    val iBeaconParser = BeaconParser()
      .setBeaconLayout("m:2-3=0215,i:4-19,i:20-21,i:22-23,p:24-24")
    val region = BeaconRegion(
      "wildcard altbeacon",
      iBeaconParser,
//      AltBeaconParser(),
      null,
      null,
      null
    )

    if (beaconManager.beaconParsers.none { it.layout == iBeaconParser.layout }) {
      beaconManager.beaconParsers.add(iBeaconParser)
    }

    val vm = beaconManager.getRegionViewModel(region)
    vm.regionState.observe(
      this,
      monitoringObserver
    )
    vm.rangedBeacons.observe(
      this,
      rangingObserver
    )

    beaconManager.startMonitoring(region)
    beaconManager.startRangingBeacons(region)

    setContent {
      BluetoothBeaconContent(devices)
    }

//    rawScanTest()
  }

  @SuppressLint("MissingPermission")
  private fun rawScanTest() {
    val scanner =
      getSystemService(BluetoothManager::class.java).adapter.bluetoothLeScanner
    val settings = ScanSettings.Builder()
      .setScanMode(ScanSettings.SCAN_MODE_LOW_LATENCY).build()
    scanner!!.startScan(
      null,
      settings,
      object : ScanCallback() {
        @RequiresApi(Build.VERSION_CODES.O)
        override fun onScanResult(
          type: Int,
          r: ScanResult,
        ) {
          Log.d(
            "RawScan",
            "${r.device.address}"
          )
          if (r.device.address == "B8:27:EB:8B:D6:3E") {
            Log.d(
              "RawScan",
              "rssi=${r.rssi} legacy=${r.isLegacy} " +
                r.scanRecord?.bytes?.joinToString("") { "%02x".format(it) })
          }
        }

        override fun onScanFailed(errorCode: Int) {
          Log.e(
            "RawScan",
            "failed $errorCode"
          )
        }
      })
  }
}

@RequiresApi(Build.VERSION_CODES.R)
@SuppressLint("MissingPermission")
@Composable
fun BluetoothBeaconContent(devices: MutableState<List<String>>) {
  val devicesRemembered by remember {
    devices
  }
  VeryBasicLayout {
    Text("Bluetooth Beacon result:")
    devicesRemembered.forEach {
      Text("$it")
    }
  }
}
