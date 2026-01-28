package com.example.calculator.domain.usecase

import com.example.calculator.domain.repository.CalculatorRepository

class CalculateUseCase(private val repository: CalculatorRepository) {
    fun execute(expression: String): Double {
        return repository.evaluate(expression)
    }
}