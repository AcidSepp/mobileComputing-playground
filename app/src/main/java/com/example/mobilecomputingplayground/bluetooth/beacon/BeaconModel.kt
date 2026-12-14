package com.example.mobilecomputingplayground.bluetooth.beacon

import android.Manifest.permission.ACCESS_FINE_LOCATION
import android.Manifest.permission.BLUETOOTH_CONNECT
import android.Manifest.permission.BLUETOOTH_SCAN
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.annotation.RequiresPermission
import androidx.lifecycle.asFlow
import com.davidgyoungtech.beaconparsers.IBeaconParser
import kotlinx.coroutines.flow.map
import org.altbeacon.beacon.Beacon
import org.altbeacon.beacon.BeaconManager
import org.altbeacon.beacon.BeaconRegion
import javax.inject.Inject

class BeaconModel @Inject constructor(val beaconManager: BeaconManager) {

  val dataBuffer = TimeoutMap<Beacon>()

  val dataFlow =
    beaconManager.getRegionViewModel(region).rangedBeacons.asFlow().map {
      dataBuffer.refresh(it)
      dataBuffer.map.keys.toList()
    }

  private val region: BeaconRegion
    get() {
      val region = BeaconRegion(
        "wildcard iBeacon",
        IBeaconParser(),
        null,
        null,
        null
      )
      return region
    }

  @RequiresApi(Build.VERSION_CODES.TIRAMISU)
  @RequiresPermission(allOf = [BLUETOOTH_CONNECT, BLUETOOTH_SCAN, ACCESS_FINE_LOCATION])
  fun start() {
    beaconManager.startRangingBeacons(region)
  }

  @RequiresApi(Build.VERSION_CODES.TIRAMISU)
  @RequiresPermission(allOf = [BLUETOOTH_CONNECT, BLUETOOTH_SCAN, ACCESS_FINE_LOCATION])
  fun stop() {
    beaconManager.stopRangingBeacons(region)
  }
}
