package com.example.calculator.domain.usecase

import com.example.calculator.data.remote.FirebaseDataSource

class LoadHistoryUseCase(private val firebase: FirebaseDataSource) {
    fun execute(onResult: (List<Pair<String,String>>) -> Unit) {
        firebase.loadHistory(onResult)
    }
}