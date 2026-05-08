package com.example.cleannewsjetpack.domain.usecases

import com.example.cleannewsjetpack.domain.manager.LocalUserManager
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject


class ReadAppEntry @Inject constructor(private val localUserManager: LocalUserManager) {
    suspend operator fun invoke(): Flow<Boolean>{
        return localUserManager.readAppEntry();
    }
}