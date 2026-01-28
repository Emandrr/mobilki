package com.example.calculator.domain.usecase

import com.example.calculator.data.platform.ClipboardDataSourceImpl

class ClipboardUseCase(private val clipboardDataSource: ClipboardDataSourceImpl) {
    fun execute(text: String) {
        clipboardDataSource.copy(text)
    }
}
