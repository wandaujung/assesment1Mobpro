package com.nim.assessment1mobpro

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast

import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll

import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

import androidx.navigation.NavHostController
import androidx.navigation.compose.*

import com.nim.assessment1mobpro.ui.theme.Assessment1MobproTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Assessment1MobproTheme {
                MyApp()
            }
        }
    }
}

@Composable
fun MyApp() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "main") {

        composable("main") {
            MainScreen(navController)
        }

        composable("result/{name}/{mood}/{activity}") { backStackEntry ->
            ResultScreen(
                name = backStackEntry.arguments?.getString("name") ?: "",
                mood = backStackEntry.arguments?.getString("mood") ?: "",
                activity = backStackEntry.arguments?.getString("activity") ?: ""
            )
        }
    }
}

@Composable
fun MainScreen(navController: NavHostController) {

    val context = LocalContext.current

    var name by remember { mutableStateOf("") }
    var activity by remember { mutableStateOf("") }
    var mood by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE3F2FD)) //
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {

        Text(
            "Input Data",
            style = MaterialTheme.typography.h6
        )

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            elevation = 8.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Nama") },
                    colors = TextFieldDefaults.outlinedTextFieldColors(
                        textColor = Color.Black,
                        cursorColor = Color.Black,
                        focusedLabelColor = Color.Black,
                        unfocusedLabelColor = Color.DarkGray,
                        backgroundColor = Color(0xFFF1F8FF),
                        focusedBorderColor = Color.Blue,
                        unfocusedBorderColor = Color.Gray
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = activity,
                    onValueChange = { activity = it },
                    label = { Text("Aktivitas Favorit") },
                    colors = TextFieldDefaults.outlinedTextFieldColors(
                        textColor = Color.Black,
                        cursorColor = Color.Black,
                        focusedLabelColor = Color.Black,
                        unfocusedLabelColor = Color.DarkGray,
                        backgroundColor = Color(0xFFF1F8FF),
                        focusedBorderColor = Color.Blue,
                        unfocusedBorderColor = Color.Gray
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text("Pilih Mood:")

                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(
                        selected = mood == "Senang",
                        onClick = { mood = "Senang" }
                    )
                    Text("Senang")
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(
                        selected = mood == "Sedih",
                        onClick = { mood = "Sedih" }
                    )
                    Text("Sedih")
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(
                        selected = mood == "Capek",
                        onClick = { mood = "Capek" }
                    )
                    Text("Capek")
                }

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = {
                        if (name.isEmpty() || activity.isEmpty() || mood.isEmpty()) {
                            Toast.makeText(
                                context,
                                "Semua data wajib diisi!",
                                Toast.LENGTH_SHORT
                            ).show()
                        } else {
                            navController.navigate("result/$name/$mood/$activity")
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Submit")
                }
            }
        }
    }
}

@Composable
fun ResultScreen(name: String, mood: String, activity: String) {

    val context = LocalContext.current

    val recommendation = when (mood) {
        "Senang" -> "Tetap semangat!"
        "Sedih" -> "Coba istirahat"
        "Capek" -> "Tidur dulu ya"
        else -> ""
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE8F5E9))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Nama: $name")
        Text("Mood: $mood")
        Text("Saran: $recommendation")

        Spacer(modifier = Modifier.height(16.dp))

        Image(
            painter = painterResource(id = R.drawable.sample),
            contentDescription = "gambar",
            modifier = Modifier.size(200.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            val intent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse("https://www.google.com/search?q=$activity")
            )
            context.startActivity(intent)
        }) {
            Text("Cari di Google")
        }
    }
}