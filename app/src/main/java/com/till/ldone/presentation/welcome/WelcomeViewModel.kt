package com.till.ldone.presentation.welcome

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.till.ldone.domain.usecase.settings.CompleteWelcome
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WelcomeViewModel @Inject constructor(private val completeWelcome: CompleteWelcome): ViewModel() {

    fun onGetStarted(onDone: () -> Unit) {
        viewModelScope.launch {
            completeWelcome()
            onDone()
        }
    }

}