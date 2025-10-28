package com.example.samachar.data.manager

import com.example.samachar.data.manager.dataStore

class LocalUserManagerImp(
    private val context: Context
): LocalUserManager {
    override suspend fun saveAppEntry() {
        context.dataStore.edit { setting->
            setting[com.example.samachar.data.manager.PreferencesKey.APP_ENTRY] = true
        }
    }

    override fun readAppEntry(): Flow<Boolean> {
        return context.dataStore.data.map { preference->
            preference[com.example.samachar.data.manager.PreferencesKey.APP_ENTRY]?:false
        }
    }
}