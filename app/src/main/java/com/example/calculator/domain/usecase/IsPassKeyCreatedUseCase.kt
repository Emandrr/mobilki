package com.example.calculator.domain.usecase

import com.example.calculator.data.security.PassKeyStorage

class IsPassKeyCreatedUseCase(private val storage: PassKeyStorage) {
    fun execute(): Boolean = storage.isCreated()
}