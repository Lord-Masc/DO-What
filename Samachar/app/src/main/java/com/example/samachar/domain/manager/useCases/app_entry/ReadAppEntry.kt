package com.example.samachar.domain.manager.useCases.app_entry

import com.example.samachar.domain.manager.LocalUserManger
import kotlinx.coroutines.flow.Flow

    class ReadAppEntry(
        private val localUserManger: LocalUserManger
    ) {

        operator fun invoke(): Flow<Boolean> {
            return localUserManger.readAppEntry()
        }

    }