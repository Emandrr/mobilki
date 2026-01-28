package com.example.calculator.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.calculator.domain.usecase.CalculateUseCase

class CalculatorViewModelFactory(
    private val useCase: CalculateUseCase
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CalculatorViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return CalculatorViewModel(useCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}