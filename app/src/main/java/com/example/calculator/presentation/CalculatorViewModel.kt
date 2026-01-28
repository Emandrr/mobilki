package com.example.calculator.presentation

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.camera.camera2.pipe.core.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.calculator.domain.usecase.CalculateUseCase
import com.example.calculator.domain.usecase.LoadHistoryUseCase
import com.example.calculator.domain.usecase.LoadThemeUseCase
import com.example.calculator.domain.usecase.SaveHistoryUseCase
import com.example.calculator.domain.usecase.SaveThemeUseCase
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols

class CalculatorViewModel(
    private val calculateUseCase: CalculateUseCase,
    private val saveHistoryUseCase: SaveHistoryUseCase,
    private val loadHistoryUseCase: LoadHistoryUseCase,
    private val saveThemeUseCase: SaveThemeUseCase,
    private val loadThemeUseCase: LoadThemeUseCase,
    private val context: Context
) : ViewModel() {

    private val _display = MutableLiveData("0")
    val display: LiveData<String> = _display

    private val _history = MutableLiveData<List<Pair<String,String>>>(emptyList())
    val history: LiveData<List<Pair<String,String>>> = _history

    private val _theme = MutableLiveData<String?>()
    val theme: LiveData<String?> = _theme

    private var expression = ""
    private var lastResult: Double? = null

    private val operators = setOf('+', '-', '*', '/', '%')
    private val formatter = DecimalFormat("#.######", DecimalFormatSymbols().apply { decimalSeparator = ',' })


    fun saveHistory(expression: String, result: String) {
        saveHistoryUseCase.execute(expression, result)
        loadHistory()
    }

    fun loadHistory() {
        loadHistoryUseCase.execute { list ->
            _history.postValue(list)

        }
    }

    fun saveTheme(colorHex: String) {
        saveThemeUseCase.execute(colorHex)
        _theme.value = colorHex
    }

    fun loadTheme() {
        loadThemeUseCase.execute { colorHex ->
            _theme.postValue(colorHex)
        }
    }


    fun onInput(input: String) {
        val value = when (input) {
            "." -> ","
            "−" -> "-"
            "×" -> "*"
            "÷" -> "/"
            else -> input
        }
        val c = value[0]

        if (lastResult != null && expression.isEmpty()) {
            if (c in "0123456789,") lastResult = null
            else if (c in operators) {
                expression = formatResult(lastResult)
                lastResult = null
            }
        }

        when {
            c in operators -> {
                if (expression.isEmpty() && c == '-') expression = "-0"
                else if (expression.isNotEmpty()) {
                    if (expression.last() in operators) expression = expression.dropLast(1) + c
                    else expression += c
                }
            }
            value == "," -> {
                val lastNumber = expression.takeLastWhile { it !in operators }
                if (!lastNumber.contains(",")) expression += if (lastNumber.isEmpty() || lastNumber == "-") "-0,".removePrefix("-") else ","
            }
            else -> expression += value
        }

        _display.value = if (expression.isEmpty()) "0" else expression
    }

    fun onPlusMinus() {
        if (expression.isEmpty() && lastResult != null) {
            lastResult = -lastResult!!
            _display.value = formatResult(lastResult)
            return
        }

        if (expression.isEmpty()) {
            expression = "-0"
            _display.value = expression
            return
        }

        val i = expression.lastIndexOfAny(operators.toCharArray())
        if (i == -1) expression = if (expression.startsWith("-")) expression.drop(1) else "-$expression"
        else {
            val left = expression.substring(0, i + 1)
            val right = expression.substring(i + 1)
            if (right.isNotEmpty()) expression = left + if (right.startsWith("-")) right.drop(1) else "-$right"
        }
        _display.value = if (expression.isEmpty()) "0" else expression
    }

    fun onClear() {
        expression = ""
        lastResult = null
        _display.value = "0"
    }

    fun onBackspace() {
        if (expression.isNotEmpty()) {
            expression = expression.dropLast(1)
            _display.value = if (expression.isEmpty()) "0" else expression
        } else if (lastResult != null) {
            val resultStr = formatResult(lastResult!!)
            if (resultStr.length > 1) {
                lastResult = resultStr.dropLast(1).replace(',', '.').toDoubleOrNull()
                _display.value = formatResult(lastResult)
            } else {
                lastResult = null
                _display.value = "0"
            }
        } else _display.value = "0"
    }

    fun onCalculate() {
        val exprToCalc = if (expression.isEmpty()) lastResult?.toString() ?: return else expression
        val result = try {
            calculateUseCase.execute(exprToCalc.replace(',', '.'))
        } catch (e: Exception) {
            Double.NaN
        }

        when {
            result.isInfinite() -> {
                _display.value = "inf"
                Toast.makeText(context, "Деление на 0!", Toast.LENGTH_SHORT).show()
            }
            result.isNaN() -> {
                _display.value = "inf"
                Toast.makeText(context, "Ошибка вычисления", Toast.LENGTH_SHORT).show()
            }
            result > 1e12 -> {
                _display.value = formatter.format(result)
                Toast.makeText(context, "Слишком большое число", Toast.LENGTH_SHORT).show()
            }
            else -> _display.value = formatter.format(result)
        }

        saveHistory(exprToCalc, result.toString())

        lastResult = result
        expression = ""
    }

    fun onCopyResult() {
        lastResult?.let {
            val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
            clipboard.setPrimaryClip(ClipData.newPlainText("Calculator", formatResult(it)))
            Toast.makeText(context, "Скопировано", Toast.LENGTH_SHORT).show()
        }
    }

    private fun formatResult(value: Double?): String {
        return if (value == null) "0"
        else if (value.isNaN() || value.isInfinite()) "inf"
        else formatter.format(value)
    }
}
