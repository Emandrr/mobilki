package com.example.calculator.presentation.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.calculator.domain.usecase.*

class PassKeyViewModelFactory(
    private val validateUseCase: ValidatePassKeyUseCase,
    private val isCreatedUseCase: IsPassKeyCreatedUseCase,
    private val createUseCase: CreatePassKeyUseCase,
    private val resetUseCase: ResetPassKeyUseCase
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return PassKeyViewModel(validateUseCase, isCreatedUseCase, createUseCase, resetUseCase) as T
    }
}
