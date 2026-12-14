package com.example.mobilecomputingplayground.bluetooth

import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothManager
import android.bluetooth.le.BluetoothLeScanner
import android.content.Context
import com.davidgyoungtech.beaconparsers.IBeaconParser
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import org.altbeacon.beacon.BeaconManager
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class BluetoothModule {

  @Provides
  fun provideBluetoothLeScanner(bluetoothAdapter: BluetoothAdapter): BluetoothLeScanner {
    return bluetoothAdapter.bluetoothLeScanner!!
  }

  @Provides
  fun provideBluetoothAdapter(@ApplicationContext context: Context): BluetoothAdapter {
    val systemService = context.getSystemService(
      BluetoothManager::class.java
    )!!
    return systemService.adapter!!
  }

  @Provides
  @Singleton
  fun provideBeaconManager(@ApplicationContext context: Context): BeaconManager {
    val beaconManager = BeaconManager.getInstanceForApplication(context)
    beaconManager.beaconParsers.add(IBeaconParser())
    return beaconManager
  }

}
