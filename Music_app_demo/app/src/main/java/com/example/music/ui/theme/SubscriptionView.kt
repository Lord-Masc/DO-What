package com.example.music.ui.theme

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material3.Card
import androidx.compose.material3.Divider
import androidx.compose.material.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SubscriptionView(){
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            Text(text = "Manage Subscription", fontSize = 16.sp)
        }
        Card(
            modifier = Modifier.fillMaxWidth().padding(8.dp).height(110.dp)
            ) {
            Row(
                modifier = Modifier.padding(top = 8.dp, start = 8.dp)
                ) {
                Text(text = "Musical",fontSize = 16.sp)

            }
            Row(
                modifier = Modifier.fillMaxWidth().padding(start = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween
                ) {
                Text(text = "Free Tier",fontSize = 16.sp)
                Row {
                    Text(text = "See All Plans",fontSize = 16.sp, modifier = Modifier.clickable{})
                    Icon(Icons.Default.KeyboardArrowRight, contentDescription = null)
                }
            }
            Divider(
                color = Color.Black,
                thickness = 1.dp,
                modifier = Modifier.padding(vertical = 10.dp)
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.KeyboardArrowRight,
                    contentDescription = null,
                    modifier = Modifier.size(24.dp), // Optional: Set icon size
                )
                Text(text = "Get a plain")
            }
        }
    }
}
@Preview(showBackground = true)
@Composable
fun SubscriptionPreview(){
    SubscriptionView()
}