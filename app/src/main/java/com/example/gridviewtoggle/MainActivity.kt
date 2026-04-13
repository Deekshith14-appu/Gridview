package com.example.gridviewtoggle



import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.shape.RoundedCornerShape

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            DessertApp()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DessertApp() {

    var isGrid by remember { mutableStateOf(false) }

    val desserts = listOf(
        "Cupcake","Donut","Eclair","Froyo","Gingerbread",
        "Honeycomb","Ice Cream Sandwich","Jelly Bean",
        "KitKat","Lollipop","Marshmallow","Nougat",
        "Oreo","Pie","Quince Tart","Red Velvet Cake",
        "Snow Cone","Tiramisu"
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Android Dessert Release") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFD1C4E9) // light purple
                ),
                actions = {
                    IconButton(onClick = { isGrid = !isGrid }) {
                        Icon(
                            imageVector = if (isGrid)
                                Icons.AutoMirrored.Filled.List
                            else
                                Icons.Default.Menu,
                            contentDescription = "Toggle"
                        )
                    }
                }
            )
        }
    ) { padding ->

        if (isGrid) {
            DessertGrid(desserts, Modifier.padding(padding))
        } else {
            DessertList(desserts, Modifier.padding(padding))
        }
    }
}

@Composable
fun DessertList(items: List<String>, modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier.padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(items) { item ->
            DessertCard(item)
        }
    }
}

@Composable
fun DessertGrid(items: List<String>, modifier: Modifier = Modifier) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        modifier = modifier.padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(items) { item ->
            DessertCard(item)
        }
    }
}

@Composable
fun DessertCard(text: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(80.dp),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF6A4FB3) // dark purple
        ),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.fillMaxSize()
        ) {
            Text(
                text = text,
                color = Color.White,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}