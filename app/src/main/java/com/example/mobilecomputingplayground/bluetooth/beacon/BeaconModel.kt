package com.example.mobilecomputingplayground.bluetooth.beacon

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

  suspend fun start() {
    beaconManager.startRangingBeacons(region)
  }

  suspend fun stop() {
    beaconManager.stopRangingBeacons(region)
  }

  data class BeaconInfo(
    val bluetoothId: String,
    val bluetoothName: String,
    val bluetoothDistance: Double,
  )
}
