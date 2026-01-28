package com.example.calculator.domain.usecase

import com.example.calculator.data.remote.FirebaseDataSource

class SaveHistoryUseCase(private val firebase: FirebaseDataSource) {
    fun execute(expression: String, result: String) {
        firebase.saveHistory(expression, result)
    }
}