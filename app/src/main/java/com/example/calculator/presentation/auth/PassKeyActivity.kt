package com.example.calculator.presentation.auth

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.calculator.R
import com.example.calculator.data.security.BiometricDataSource
import com.example.calculator.data.security.PassKeyStorage
import com.example.calculator.domain.usecase.CreatePassKeyUseCase
import com.example.calculator.domain.usecase.IsPassKeyCreatedUseCase
import com.example.calculator.domain.usecase.ResetPassKeyUseCase
import com.example.calculator.domain.usecase.ValidatePassKeyUseCase
import com.example.calculator.presentation.MainActivity

class PassKeyActivity : AppCompatActivity() {

    private lateinit var viewModel: PassKeyViewModel
    private lateinit var pinFields: List<EditText>
    private lateinit var btnConfirm: Button
    private lateinit var btnBiometric: Button
    private lateinit var btnReset: Button
    private lateinit var tvTitle: TextView
    private lateinit var biometricSource: BiometricDataSource
    private lateinit var storage: PassKeyStorage

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pass_key)

        storage = PassKeyStorage(this)
        biometricSource = BiometricDataSource(this)

        val validateUseCase = ValidatePassKeyUseCase(storage)
        val isCreatedUseCase = IsPassKeyCreatedUseCase(storage)
        val createUseCase = CreatePassKeyUseCase(storage)
        val resetUseCase = ResetPassKeyUseCase(storage)

        viewModel = ViewModelProvider(
            this,
            PassKeyViewModelFactory(validateUseCase, isCreatedUseCase, createUseCase, resetUseCase)
        )[PassKeyViewModel::class.java]

        tvTitle = findViewById(R.id.tvTitle)
        pinFields = listOf(
            findViewById(R.id.pin1),
            findViewById(R.id.pin2),
            findViewById(R.id.pin3),
            findViewById(R.id.pin4)
        )
        btnConfirm = findViewById(R.id.btnConfirm)
        btnBiometric = findViewById(R.id.btnBiometric)
        btnReset = findViewById(R.id.btnReset)

        btnConfirm.setOnClickListener { handlePinInput() }
        btnBiometric.setOnClickListener { launchBiometricAuth() }
        btnReset.setOnClickListener { resetPin() }

        viewModel.mode.observe(this) { mode ->
            tvTitle.text = if (mode == PassKeyViewModel.Mode.CREATE_PIN) "Create PIN" else "Enter PIN"
            btnReset.isEnabled = mode == PassKeyViewModel.Mode.CHECK_PIN
            pinFields.forEach { it.text.clear() }
        }

        viewModel.authResult.observe(this) { success ->
            if (success) {
                // После успешного входа открываем MainActivity
                startActivity(Intent(this, MainActivity::class.java))
                finish() // закрываем PassKeyActivity
            } else {
                Toast.makeText(this, "Wrong PIN", Toast.LENGTH_SHORT).show()
                pinFields.forEach { it.text.clear() }
            }
        }
    }

    private fun handlePinInput() {
        val pin = pinFields.joinToString("") { it.text.toString() }
        if (pin.length < 4) {
            Toast.makeText(this, "Enter 4 digits", Toast.LENGTH_SHORT).show()
            return
        }
        viewModel.validatePin(pin)
    }

    private fun launchBiometricAuth() {
        biometricSource.authenticate(
            onSuccess = {
                startActivity(Intent(this, MainActivity::class.java))
                finish()
            },
            onError = { err ->
                Toast.makeText(this, "Biometric Error: $err", Toast.LENGTH_SHORT).show()
            }
        )
    }

    private fun resetPin() {
        viewModel.resetPin()
        Toast.makeText(this, "PIN reset. Enter new PIN", Toast.LENGTH_SHORT).show()
    }
}

