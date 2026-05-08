package com.example.cleannewsjetpack.di

import android.app.Application
import com.example.cleannewsjetpack.data.manager.LocalUserManagerImpl
import com.example.cleannewsjetpack.domain.manager.LocalUserManager
import com.example.cleannewsjetpack.domain.usecases.AppEntryUseCases
import com.example.cleannewsjetpack.domain.usecases.ReadAppEntry
import com.example.cleannewsjetpack.domain.usecases.SaveAppEntry
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object AppModule {


    @Singleton
    @Provides
    fun localUserManager(application: Application): LocalUserManager = LocalUserManagerImpl(application)

    @Provides
    @Singleton
    fun provideAppEntryUseCases(localUserManager: LocalUserManager) = AppEntryUseCases(ReadAppEntry(localUserManager),
        SaveAppEntry(localUserManager)
    )
}