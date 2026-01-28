package com.example.calculator.domain.usecase

import com.example.calculator.data.security.PassKeyStorage

    class ResetPassKeyUseCase(private val storage: PassKeyStorage) {
        fun execute() = storage.clear()
    }