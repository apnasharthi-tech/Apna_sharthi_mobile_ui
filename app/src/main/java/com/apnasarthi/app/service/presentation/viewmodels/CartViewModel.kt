package com.apnasarthi.app.service.presentation.viewmodels

import androidx.compose.runtime.mutableStateMapOf
import androidx.lifecycle.ViewModel

class CartViewModel : ViewModel() {

    // Reactive cart state
    private val _cart = mutableStateMapOf<String, Int>()
    val cart: Map<String, Int> = _cart

    fun updateItem(name: String, qty: Int) {
        if (qty <= 0) {
            _cart.remove(name)
        } else {
            _cart[name] = qty
        }
    }

    fun getQuantity(name: String): Int {
        return _cart[name] ?: 0
    }

    fun clearCart() {
        _cart.clear()
    }
}