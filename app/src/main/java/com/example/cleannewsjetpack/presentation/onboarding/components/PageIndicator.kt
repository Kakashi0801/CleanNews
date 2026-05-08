package com.example.cleannewsjetpack.presentation.onboarding.components

import android.graphics.Color
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.example.cleannewsjetpack.presentation.Dimens.IndicatorSize

@Composable
fun PageIndicator(
    modifier: Modifier = Modifier,
    pageSize: Int,
    selectedPage: Int,
    selectedColor: androidx.compose.ui.graphics.Color = MaterialTheme.colorScheme.primary,
    useSelectedColor:androidx.compose.ui.graphics.Color = androidx.compose.ui.graphics.Color.LightGray
) {
    Row(modifier = modifier) {
        repeat(pageSize){ page->
            Box(modifier = Modifier.size(IndicatorSize).clip(CircleShape).background(color = if (page == selectedPage) selectedColor else useSelectedColor).padding(2.dp)
            ){

        }
    }
}
}