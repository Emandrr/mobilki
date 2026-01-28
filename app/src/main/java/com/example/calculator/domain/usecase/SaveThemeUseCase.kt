package com.example.calculator.domain.usecase

import com.example.calculator.data.remote.FirebaseDataSource

class SaveThemeUseCase(private val firebase: FirebaseDataSource) {
    fun execute(colorHex: String) = firebase.saveTheme(colorHex)
}