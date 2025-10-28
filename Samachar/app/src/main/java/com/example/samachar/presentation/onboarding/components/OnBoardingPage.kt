package com.example.samachar.presentation.onboarding.components

import com.example.samachar.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import com.example.samachar.presentation.onboarding.Page
import com.example.samachar.presentation.Dimens.MediumPadding1
import com.example.samachar.presentation.Dimens.MediumPadding2
import com.example.samachar.presentation.onboarding.pages

@Composable
fun OnBoardingPage(
    modifier: Modifier = Modifier,
    page: Page
){
    Column(modifier = modifier) {
        Image(painter = painterResource(page.image), contentDescription = null,
            modifier = modifier.fillMaxWidth().fillMaxHeight(0.6f)
        )
        Spacer(modifier = Modifier.height(MediumPadding1))
        Text(text = page.title,
            modifier = Modifier.padding(horizontal = MediumPadding2),
            style = MaterialTheme.typography.displaySmall.copy(fontWeight = FontWeight.Bold),
            color = colorResource(id  = R.color.display_small)
        )
        Text(text = page.description,
            modifier = Modifier.padding(horizontal = MediumPadding2),
            style = MaterialTheme.typography.bodyMedium,
            color = colorResource(id  = R.color.text_medium)
        )
    }

}

@Preview(showBackground = true)
@Composable
fun mai1(){
    OnBoardingPage(page = pages[0])
}