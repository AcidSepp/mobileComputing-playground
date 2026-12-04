package com.example.mobilecomputingplayground.settings

import androidx.datastore.core.DataStore
import kotlinx.coroutines.flow.Flow
import java.util.prefs.Preferences
import javax.inject.Inject


class SettingsModel @Inject constructor(dataStore: DataStore<Preferences>) {

  val valueFlow: Flow<Float> = TODO()

  suspend fun changeValue(newValue: Float) {

  }

}
