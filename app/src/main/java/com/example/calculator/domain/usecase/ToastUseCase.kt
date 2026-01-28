package com.example.calculator.domain.usecase

import com.example.calculator.data.platform.ToastDataSourceImpl

class ToastUseCase(private val toastDataSource: ToastDataSourceImpl) {
    fun execute(message: String) {
        toastDataSource.show(message)
    }
}
