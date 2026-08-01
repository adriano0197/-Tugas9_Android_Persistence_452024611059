package com.example.tugas9

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class InventoryViewModel(private val itemDao: ItemDao) : ViewModel() {

    // Mengambil data otomatis berjalan asinkron karena mengembalikan Flow
    val allItems: Flow<List<Item>> = itemDao.getAllItems()

    // Eksekusi fungsi tulis database menggunakan Dispatchers.IO di background thread
    fun insertItem(name: String, price: Double, quantity: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            val newItem = Item(name = name, price = price, quantity = quantity)
            itemDao.insert(newItem)
        }
    }
}