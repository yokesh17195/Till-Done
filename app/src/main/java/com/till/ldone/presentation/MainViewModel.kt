package com.till.ldone.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.till.ldone.domain.usecase.settings.ObserveWelcomeScreen
import com.till.ldone.navigation.Routes
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.take
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(observeWelcomeSeen: ObserveWelcomeScreen): ViewModel() {

    val startRoute: StateFlow<String?> = observeWelcomeSeen()
        .take(1)
        .map { seen -> if (seen) Routes.HOME else Routes.WELCOME }
        .stateIn(viewModelScope, SharingStarted.Eagerly, null)

}