package com.example.cleannewsjetpack

import androidx.lifecycle.ViewModel
import com.example.cleannewsjetpack.domain.usecases.AppEntryUseCases
import javax.inject.Inject

class MainViewModel @Inject constructor(
    private val appEntryUseCases: AppEntryUseCases
): ViewModel() {



}