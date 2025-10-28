import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import androidx.navigation.NavController
import com.example.navigationapp.ui.theme.Screens

@Composable
fun FirstScreen(navController: NavController) {
    var swipeTriggered by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Magenta)
            .pointerInput(Unit) {
                detectHorizontalDragGestures { _, dragAmount ->
                    if (!swipeTriggered && dragAmount < -30f) {
                        swipeTriggered = true
                        navController.navigate(Screens.SecondScreen.route)
                    }
                }
            },
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .padding(16.dp),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Swipe left ➡️",
                    color = Color.Magenta,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp,
                )
                Button(onClick = {
                    navController.navigate(Screens.SecondScreen.route)
                }) {
                    Text(text = "Next →")
                }
            }
        }
    }
}
