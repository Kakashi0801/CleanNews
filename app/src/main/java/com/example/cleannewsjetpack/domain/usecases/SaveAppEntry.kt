package com.example.cleannewsjetpack.domain.usecases

import com.example.cleannewsjetpack.domain.manager.LocalUserManager
import javax.inject.Inject

class SaveAppEntry @Inject constructor(private val localUserManager: LocalUserManager) {
    suspend operator fun invoke(){
        localUserManager.saveAppEntry()
    }
}