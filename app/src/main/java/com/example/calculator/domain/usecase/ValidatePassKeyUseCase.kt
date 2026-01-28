package com.example.calculator.domain.usecase

import com.example.calculator.data.security.PassKeyStorage

class ValidatePassKeyUseCase(private val storage: PassKeyStorage) {
    fun execute(pin: String): Boolean = storage.getPassKey() == pin
}