package com.example.firstprojectwildanaldiramadhany

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.firstprojectwildanaldiramadhany.ui.theme.FirstProjectWildanAldiRamadhanyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FirstProjectWildanAldiRamadhanyTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    // Membungkus Greeting agar berada di tengah layar
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        contentAlignment = Alignment.Center
                    ) {
                        Greeting(
                            name = "Wildan Aldi Ramadhany",
                            age = 19,
                            address = "Jl Tirtasari 1 No 38, Sukun, Malang"
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, address: String, age: Int, modifier: Modifier = Modifier) {
    // Menggunakan Card agar tampilan memiliki dimensi (shadow/elevasi)
    Card(
        modifier = modifier.padding(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Text(
                text = "Profil Mahasiswa",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = name,
                fontSize = 24.sp,
                fontWeight = FontWeight.ExtraBold
            )
            Divider(modifier = Modifier.padding(vertical = 8.dp))
            Text(
                text = "Umur: $age Tahun",
                fontSize = 16.sp
            )
            Text(
                text = "Alamat: $address",
                fontSize = 16.sp
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    FirstProjectWildanAldiRamadhanyTheme {
        Greeting(
            name = "Wildan Aldi Ramadhany",
            age = 19,
            address = "Jl Tirtasari 1 No 38"
        )
    }
}