package com.example.samachar.presentation.onboarding.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.samachar.presentation.Dimens.IndicatorSize

@Composable
fun PageIndicator(
    modifier: Modifier = Modifier,
    pageSize: Int,
    selectedPage:Int,
    selectedColor: Color = MaterialTheme.colorScheme.primary,
    unselectedColor:Color = Color.Blue
){
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(IndicatorSize),
        verticalAlignment = Alignment.CenterVertically
    ) {
        repeat(pageSize) { index ->
            val color = if (index != selectedPage) selectedColor else unselectedColor
            Box(
                modifier = Modifier
                    .width(8.dp)
                    .height(8.dp)
                    .background(color, shape = CircleShape)
            )
        }
    }
}

