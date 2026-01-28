package com.example.calculator.domain.repository

import com.example.calculator.domain.model.CalculatorResult

interface CalculatorRepository {
    fun evaluate(expression: String): Double
}