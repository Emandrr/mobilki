package com.example.calculator.presentation

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.calculator.domain.usecase.LoadThemeUseCase
import com.example.calculator.domain.usecase.SaveThemeUseCase

class ThemeViewModel(
    private val loadThemeUseCase: LoadThemeUseCase,
    private val saveThemeUseCase: SaveThemeUseCase
) : ViewModel() {

    private val colors = listOf("#FF0000", "#000000")
    private var currentIndex = 0

    private val _themeColor = MutableLiveData<String>()
    val themeColor: LiveData<String> = _themeColor

    fun loadTheme() {
        loadThemeUseCase.execute { colorHex ->
            colorHex?.let {
                _themeColor.postValue(it)
                currentIndex = colors.indexOf(it).takeIf { it >= 0 } ?: 0
            }
        }
    }

    fun nextTheme() {
        currentIndex = (currentIndex + 1) % colors.size
        val newColor = colors[currentIndex]
        _themeColor.value = newColor
        saveThemeUseCase.execute(newColor)
    }
}
