package com.apnasarthi.app.service.presentation.viewmodels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class OrderViewModel : ViewModel() {

    var orderPlaced by mutableStateOf(false)
        private set

    var orderId by mutableStateOf("")

    fun markOrderPlaced(id: String) {
        orderPlaced = true
        orderId = id
    }

    fun resetOrder() {
        orderPlaced = false
        orderId = ""
    }
}