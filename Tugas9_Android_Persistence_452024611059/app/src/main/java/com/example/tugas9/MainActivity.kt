package com.example.tugas9

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                InventoryApp()
            }
        }
    }
}

@Composable
fun InventoryApp() {
    val context = LocalContext.current
    // Inisialisasi Database dan Dao secara langsung demi kesederhanaan tugas 9
    val database = remember { InventoryDatabase.getDatabase(context) }
    val viewModel = remember { InventoryViewModel(database.itemDao()) }

    val itemList by viewModel.allItems.collectAsState(initial = emptyList())

    var name by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var quantity by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {
        OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Nama Barang") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = price, onValueChange = { price = it }, label = { Text("Harga") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = quantity, onValueChange = { quantity = it }, label = { Text("Jumlah") }, modifier = Modifier.fillMaxWidth())

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                if (name.isNotBlank() && price.isNotBlank() && quantity.isNotBlank()) {
                    viewModel.insertItem(name, price.toDouble(), quantity.toInt())
                    name = ""; price = ""; quantity = "" // Reset form
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Simpan ke Room DB")
        }

        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "Daftar Barang di Database Lokal:", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn {
            items(itemList) { item ->
                Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                    Column(modifier = Modifier.padding(8.dp)) {
                        Text(text = "Nama: ${item.name}", style = MaterialTheme.typography.bodyLarge)
                        Text(text = "Harga: Rp${item.price} | Stok: ${item.quantity}")
                    }
                }
            }
        }
    }
}