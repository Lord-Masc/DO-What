package com.example.samachar.presentation.onboarding.components

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.samachar.domain.manager.useCases.app_entry.AppEntryUseCases
import com.example.samachar.presentation.onboarding.OnBoardingEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OnBoardingViewModel @Inject constructor(
    private val appEntryUseCases: AppEntryUseCases
): ViewModel(){
    fun onEvent(
        event:OnBoardingEvent
    ){
       when(event){
           is OnBoardingEvent.saveAppEntry -> {
               saveUserEntry()
           }
       }
    }
    private fun saveUserEntry(){
        viewModelScope.launch{
            appEntryUseCases.saveAppEntry()
        }
    }
}