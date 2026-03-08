package com.example.ca2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ca2.ui.theme.CA2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CA2Theme {
                ReviewForm()
            }
        }
    }
}

data class Review(
    val email: String,
    val daysStayed: Int,
    val location: Float,
    val valueForMoney: Float,
    val staff: Float
) {
    fun calculateScore(): Double {
        return (location * 0.4) + (valueForMoney * 0.3) + (staff * 0.3)
    }
}

@Composable
fun ReviewForm() {

    var email by remember { mutableStateOf("") }
    var daysStayed by remember { mutableStateOf("") }
    var location by remember { mutableStateOf(3f) }
    var value by remember { mutableStateOf(3f) }
    var staff by remember { mutableStateOf(3f) }
    var result by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(15.dp)
    ) {

        Text("Hostel Review", style = MaterialTheme.typography.headlineSmall)

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") }
        )

        OutlinedTextField(
            value = daysStayed,
            onValueChange = { daysStayed = it },
            label = { Text("No of Days Stay") }
        )

        Text("Location: ${location.toInt()}")
        Slider(
            value = location,
            onValueChange = { location = it },
            valueRange = 1f..5f,
            steps = 3
        )

        Text("Value for Money: ${value.toInt()}")
        Slider(
            value = value,
            onValueChange = { value = it },
            valueRange = 1f..5f,
            steps = 3
        )

        Text("Staff: ${staff.toInt()}")
        Slider(
            value = staff,
            onValueChange = { staff = it },
            valueRange = 1f..5f,
            steps = 3
        )

        Button(onClick = {

            if (email.isBlank() || daysStayed.isBlank()) {
                result = "Please complete required fields"
            } else {

                val review = Review(
                    email,
                    daysStayed.toInt(),
                    location,
                    value,
                    staff
                )

                val score = review.calculateScore()

                result = "Review Score: %.2f".format(score)

                email = ""
                daysStayed = ""
                location = 3f
                value = 3f
                staff = 3f
            }

        }) {
            Text("Send Review")
        }

        if (result.isNotEmpty()) {
            OutlinedTextField(
                value = result,
                onValueChange = {},
                readOnly = true,
                label = { Text("Score") }
            )
        }
    }
}