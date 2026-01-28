package com.example.calculator.domain.usecase

import com.example.calculator.data.remote.FirebaseDataSource

class LoadThemeUseCase(private val firebase: FirebaseDataSource) {
    fun execute(onResult: (String?) -> Unit) = firebase.loadTheme(onResult)
}