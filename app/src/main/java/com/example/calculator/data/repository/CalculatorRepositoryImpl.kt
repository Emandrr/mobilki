package com.example.calculator.data.repository

import com.example.calculator.data.datasource.CalculatorDataSource
import com.example.calculator.domain.repository.CalculatorRepository

class CalculatorRepositoryImpl(
    private val dataSource: CalculatorDataSource
) : CalculatorRepository {

    override fun evaluate(expression: String): Double {
        return dataSource.evaluate(expression)
    }
}