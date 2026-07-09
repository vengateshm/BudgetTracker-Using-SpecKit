package com.example.budgetplanner.data.repository

import com.example.budgetplanner.data.local.dao.AppSettingsDao
import com.example.budgetplanner.data.local.entity.AppSettingsEntity
import com.example.budgetplanner.domain.model.AppSettings
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

interface SettingsRepository {
    suspend fun saveSettings(settings: AppSettings)
    fun observeSettings(): Flow<AppSettings>
}

class RoomSettingsRepository(
    private val appSettingsDao: AppSettingsDao
) : SettingsRepository {
    override suspend fun saveSettings(settings: AppSettings) {
        appSettingsDao.upsertSettings(settings.toEntity())
    }

    override fun observeSettings(): Flow<AppSettings> {
        return appSettingsDao.observeSettings().map { entity -> entity?.toDomain() ?: AppSettings() }
    }

    private fun AppSettings.toEntity(): AppSettingsEntity = AppSettingsEntity(
        id = id,
        darkThemeEnabled = darkThemeEnabled,
        currencyCode = currencyCode
    )

    private fun AppSettingsEntity.toDomain(): AppSettings = AppSettings(
        id = id,
        darkThemeEnabled = darkThemeEnabled,
        currencyCode = currencyCode
    )
}
