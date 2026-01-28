package com.example.calculator.domain.repository

import com.example.calculator.domain.model.CalculatorResult

interface CalculatorRepository {
    fun evaluate(expression: String): Double

    fun saveHistory(expression: String, result: String)
    fun loadHistory(onResult: (List<Pair<String, String>>) -> Unit)

    fun saveTheme(colorHex: String)
    fun loadTheme(onResult: (String?) -> Unit)
}