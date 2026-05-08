package com.example.cleannewsjetpack.presentation.onboarding

import androidx.annotation.DrawableRes
import com.example.cleannewsjetpack.R

data class Page(
    val title:String,
    val description : String,
    @DrawableRes val image:Int
)


val pages = listOf(
    Page(
        title = "Dummy is the page",
        description = "Dummy is the page type setting industry",
        image = R.drawable.onboarding1
    ),
    Page(
        title = "Dummy is the page",
        description = "Dummy is the page type setting industry",
        image = R.drawable.onboarding2
    ),
    Page(
        title = "Dummy is the page",
        description = "Dummy is the page type setting industry",
        image = R.drawable.onboarding3
    )

)