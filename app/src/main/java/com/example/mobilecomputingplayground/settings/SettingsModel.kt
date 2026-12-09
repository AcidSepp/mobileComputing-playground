package com.example.mobilecomputingplayground.settings

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.prefs.Preferences
import javax.inject.Inject
import javax.inject.Singleton

val volumePreferencesKey = floatPreferencesKey("volume")

@Singleton
class SettingsModel @Inject constructor(val dataStore: DataStore<Preferences>) {

  val valueFlow: Flow<Float> = dataStore.data.map { preferences ->
    preferences.getFloat(
      "volume",
      1.0f
    )
  }

  suspend fun changeValue(newValue: Float) {
    dataStore.edit {
      it[volumePreferencesKey] = newValue
    }
  }

}
