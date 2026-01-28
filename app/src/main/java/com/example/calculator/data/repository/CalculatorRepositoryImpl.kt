package com.example.calculator.data.repository

import com.example.calculator.data.datasource.CalculatorDataSource
import com.example.calculator.data.remote.FirebaseDataSource
import com.example.calculator.domain.repository.CalculatorRepository

class CalculatorRepositoryImpl(
    private val localDataSource: CalculatorDataSource,
    private val remoteDataSource: FirebaseDataSource
) : CalculatorRepository {

    override fun evaluate(expression: String): Double {
        return localDataSource.evaluate(expression)
    }

    override fun saveHistory(expression: String, result: String) {
        remoteDataSource.saveHistory(expression, result)
    }

    override fun loadHistory(onResult: (List<Pair<String, String>>) -> Unit) {
        remoteDataSource.loadHistory(onResult)
    }

    override fun saveTheme(colorHex: String) {
        remoteDataSource.saveTheme(colorHex)
    }

    override fun loadTheme(onResult: (String?) -> Unit) {
        remoteDataSource.loadTheme(onResult)
    }
}
