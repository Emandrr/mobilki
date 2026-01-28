package com.example.calculator.domain.usecase

import com.example.calculator.data.security.PassKeyStorage

class CreatePassKeyUseCase(private val storage: PassKeyStorage) {
    fun execute(pin: String) = storage.savePassKey(pin)
}