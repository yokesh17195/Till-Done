package com.till.ldone.domain.usecase.settings

import com.till.ldone.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class CompleteWelcome @Inject constructor(
    private val repository: SettingsRepository
) {
    suspend operator fun invoke() = repository.setWelcomeSeen()
}