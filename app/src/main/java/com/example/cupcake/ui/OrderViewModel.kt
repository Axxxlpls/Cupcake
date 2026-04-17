package com.example.cupcake.ui

import androidx.lifecycle.ViewModel
import com.example.cupcake.data.OrderUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class OrderViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(OrderUiState(pickupOptions = pickupOptions()))
    val uiState: StateFlow<OrderUiState> = _uiState.asStateFlow()

    fun setQuantity(numberCupcakes: Int) {
        _uiState.value = _uiState.value.copy(
            quantity = numberCupcakes,
            price = calculatePrice(quantity = numberCupcakes)
        )
    }

    fun setFlavor(flavor: String) {
        _uiState.value = _uiState.value.copy(flavor = flavor)
    }

    fun setDate(date: String) {
        _uiState.value = _uiState.value.copy(
            date = date,
            price = calculatePrice(pickupDate = date)
        )
    }

    fun resetOrder() {
        _uiState.value = OrderUiState(pickupOptions = pickupOptions())
    }

    private fun calculatePrice(
        quantity: Int = _uiState.value.quantity,
        pickupDate: String = _uiState.value.date
    ): String {
        var price = quantity * 2.0
        if (pickupOptions()[0] == pickupDate) {
            price += 3.0
        }
        return "$%.2f".format(price)
    }

    private fun pickupOptions(): List<String> {
        val options = mutableListOf<String>()
        val formatter = SimpleDateFormat("E MMM d", Locale.getDefault())
        val calendar = Calendar.getInstance()

        repeat(4) {
            options.add(formatter.format(calendar.time))
            calendar.add(Calendar.DATE, 1)
        }
        return options
    }

    // 🔥 IMPORTANTE (para compartir)
    fun shareOrder(): String {
        return "🧁 Cupcake Order\n\n" +
                "📦 Quantity: ${_uiState.value.quantity}\n" +
                "🍰 Flavor: ${_uiState.value.flavor}\n" +
                "📅 Pickup: ${_uiState.value.date}\n" +
                "💵 Total: ${_uiState.value.price}"
    }
}