package com.example.bottomsheetshowpreferences.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.bottomsheetshowpreferences.prefs.PreferenceManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class StartUpViewModel @Inject constructor (
    private val preferenceManager: PreferenceManager
): ViewModel(){

    // create state variables for currentCount and should show boolean
    private val _openCount = MutableStateFlow(0)
    val openCount: StateFlow<Int> = _openCount

    private val _shouldShowOnboarding = MutableStateFlow<Boolean>(false)
    val shouldShowOnboarding:StateFlow<Boolean> = _shouldShowOnboarding

    init {
//        preferenceManager.incrementOpenCount()
        updateOpenCount()
    }

   private fun updateOpenCount(){
        viewModelScope.launch {
            preferenceManager.incrementOpenCount()
            val count = preferenceManager.getOpenCount()
            val shouldShow = count in  1..2

            _openCount.value = count
            _shouldShowOnboarding.value = shouldShow
        }
    }

//    // Read the new updated count
//    val currentAppOpenCount = preferenceManager.getOpenCount()
//
//    // State and logic
//    fun shouldShowOnboarding():Boolean{
//        val count = preferenceManager.getOpenCount()
//        return count == 1 || count == 2
//    }
}