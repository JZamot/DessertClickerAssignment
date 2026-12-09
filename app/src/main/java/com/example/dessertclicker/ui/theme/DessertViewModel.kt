package com.example.dessertclicker.ui.theme

import androidx.lifecycle.ViewModel
import com.example.dessertclicker.data.Datasource.dessertList
import com.example.dessertclicker.data.DessertUIState
import com.example.dessertclicker.determineDessertToShow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update



class DessertViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(DessertUIState())
    val uiState: StateFlow<DessertUIState> = _uiState.asStateFlow()

    fun dessertClicked() {
        _uiState.update { currentState ->
            val updatedDessertsSold = currentState.dessertsSold + 1
            val dessertToShow = determineDessertToShow(dessertList, updatedDessertsSold)
            currentState.copy(
                currentDessertImageId = dessertToShow.imageId,
                currentDessertPrice = dessertToShow.price,
                revenue = currentState.revenue + currentState.currentDessertPrice,
                dessertsSold = updatedDessertsSold,



            )
        }
    }
}

