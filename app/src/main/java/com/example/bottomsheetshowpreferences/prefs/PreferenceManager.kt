package com.example.bottomsheetshowpreferences.prefs

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class PreferenceManager @Inject constructor(
    @param:ApplicationContext private val context: Context
) {
    // Lazy instantiation of SharedPrefs instance
    private val sharedPrefs = context.getSharedPreferences(
        PrefsConstants.PREFS_FILE_NAME,
        Context.MODE_PRIVATE
    )

    // retrieves the current app open count

    fun getOpenCount():Int{
        // default value of 0 if the key is not found
        return sharedPrefs.getInt(PrefsConstants.KEY_OPEN_COUNT, 0)
    }

    // increment the app open count and persist it immediately
    fun incrementOpenCount(){
        val newCount = getOpenCount() + 1
        sharedPrefs.edit().putInt(PrefsConstants.KEY_OPEN_COUNT, newCount).apply()
    }

    fun resetOpenCount(){
        // set desired value
        val newCount = 0 // reset to 0

        // begin edit transaction
        sharedPrefs.edit()
            // put the new value
            .putInt(PrefsConstants.KEY_OPEN_COUNT, newCount)
            //apply the changes
            .apply()
    }
}