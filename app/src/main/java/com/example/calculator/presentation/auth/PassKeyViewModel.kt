package com.example.calculator.presentation.auth

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.calculator.data.security.PassKeyStorage
import com.example.calculator.domain.usecase.ValidatePassKeyUseCase
import com.example.calculator.domain.usecase.IsPassKeyCreatedUseCase
import com.example.calculator.domain.usecase.CreatePassKeyUseCase
import com.example.calculator.domain.usecase.ResetPassKeyUseCase

class PassKeyViewModel(
    private val validatePassKeyUseCase: ValidatePassKeyUseCase,
    private val isPassKeyCreatedUseCase: IsPassKeyCreatedUseCase,
    private val createPassKeyUseCase: CreatePassKeyUseCase,
    private val resetPassKeyUseCase: ResetPassKeyUseCase
) : ViewModel() {

    private val _authResult = MutableLiveData<Boolean>()
    val authResult: LiveData<Boolean> = _authResult

    private val _mode = MutableLiveData<Mode>()
    val mode: LiveData<Mode> = _mode

    init {
        if (isPassKeyCreatedUseCase.execute()) {
            _mode.value = Mode.CHECK_PIN
        } else {
            _mode.value = Mode.CREATE_PIN
        }
    }

    fun validatePin(pin: String) {
        if (mode.value == Mode.CREATE_PIN) {
            createPassKeyUseCase.execute(pin)
            _mode.value = Mode.CHECK_PIN
            _authResult.value = true
        } else {
            val success = validatePassKeyUseCase.execute(pin)
            _authResult.value = success
        }
    }

    fun resetPin() {
        resetPassKeyUseCase.execute()
        _mode.value = Mode.CREATE_PIN
    }

    enum class Mode {
        CREATE_PIN,
        CHECK_PIN
    }
}
