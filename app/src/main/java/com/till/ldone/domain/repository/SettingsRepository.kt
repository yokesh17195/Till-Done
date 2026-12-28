package com.till.ldone.domain.repository

import kotlinx.coroutines.flow.Flow

interface SettingsRepository {

    val welcomeSeen: Flow<Boolean>

    suspend fun setWelcomeSeen()

}