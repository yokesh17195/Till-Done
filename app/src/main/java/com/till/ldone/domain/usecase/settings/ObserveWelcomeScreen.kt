package com.till.ldone.domain.usecase.settings

import com.till.ldone.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveWelcomeScreen @Inject constructor(
    private val repository: SettingsRepository
) {
    operator fun invoke(): Flow<Boolean> = repository.welcomeSeen
}