package com.example.project.ui


import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ProfileScreen(
    isDarkTheme: Boolean = isSystemInDarkTheme(),
) {
    val backgroundColor = if (isDarkTheme) Color(0xFF1C1C1E) else Color(0xFFF5F5F7)
    val primaryTextColor = if (isDarkTheme) Color(0xFFF2F2F7) else Color(0xFF1C1C1E)
    val secondaryTextColor = Color.Gray
    val buttonColor = Color(0xFF0A84FF)

    Surface(modifier = Modifier.fillMaxSize(), color = backgroundColor) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = { },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = buttonColor,
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = "Изменить",
                        fontSize = 14.sp,
                    )
                }
                Spacer(Modifier.width(12.dp))
                Column {
                    Text(
                        text = "Александр",
                        color = primaryTextColor,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = "Студент",
                        color = secondaryTextColor,
                        fontSize = 13.sp
                    )
                }
            }
        }
    }
}


@Preview
@Composable
fun ProfileScreenPreview() {
    ProfileScreen(false)
}