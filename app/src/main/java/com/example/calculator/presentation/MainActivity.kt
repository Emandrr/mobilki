package com.example.calculator.presentation

import CalculatorViewModelFactory
import ThemeViewModelFactory
import android.content.Intent
import android.content.pm.ActivityInfo
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.calculator.R
import com.example.calculator.data.datasource.CalculatorDataSource
import com.example.calculator.data.remote.FirebaseDataSource
import com.example.calculator.data.repository.CalculatorRepositoryImpl
import com.example.calculator.data.security.PassKeyStorage
import com.example.calculator.domain.usecase.*


class MainActivity : AppCompatActivity() {

    private lateinit var display: TextView
    private lateinit var viewModel: CalculatorViewModel
    private lateinit var historyRecyclerView: RecyclerView
    private lateinit var historyAdapter: HistoryAdapter
    private lateinit var rootLayout: ConstraintLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE
        setContentView(R.layout.activity_main)

        rootLayout = findViewById(R.id.rootLayout)
        display = findViewById(R.id.display)
        historyRecyclerView = findViewById(R.id.historyRecyclerView)
        historyAdapter = HistoryAdapter(emptyList())
        historyRecyclerView.layoutManager = LinearLayoutManager(this)
        historyRecyclerView.adapter = historyAdapter

        val firebaseDataSource = FirebaseDataSource()
        val localDataSource = CalculatorDataSource()
        val repository = CalculatorRepositoryImpl(localDataSource, firebaseDataSource)

        val calculateUC = CalculateUseCase(repository)
        val saveHistoryUC = SaveHistoryUseCase(firebaseDataSource)
        val loadHistoryUC = LoadHistoryUseCase(firebaseDataSource)
        val saveThemeUC = SaveThemeUseCase(firebaseDataSource)
        val loadThemeUC = LoadThemeUseCase(firebaseDataSource)

        val factory = CalculatorViewModelFactory(
            calculateUC,
            saveHistoryUC,
            loadHistoryUC,
            saveThemeUC,
            loadThemeUC,
            this
        )
        viewModel = ViewModelProvider(this, factory)[CalculatorViewModel::class.java]

        val themeFactory = ThemeViewModelFactory(loadThemeUC, saveThemeUC)
        val themeViewModel = ViewModelProvider(this, themeFactory)[ThemeViewModel::class.java]


        val btnChangeTheme = findViewById<Button>(R.id.btnChangeTheme)
        btnChangeTheme.setOnClickListener { themeViewModel.nextTheme() }

        themeViewModel.themeColor.observe(this) { colorHex ->
            applyTheme(colorHex)
        }

        themeViewModel.loadTheme()

        viewModel.display.observe(this) { display.text = it }
        viewModel.history.observe(this) { history ->
            historyAdapter = HistoryAdapter(history.reversed())
            historyRecyclerView.adapter = historyAdapter
            historyRecyclerView.scrollToPosition(0)
        }

        viewModel.loadTheme()
        viewModel.loadHistory()

        val buttons = listOf(
            R.id.btnClear, R.id.btnBackspace, R.id.btnPercent, R.id.btnDivide,
            R.id.btn7, R.id.btn8, R.id.btn9, R.id.btnMultiply,
            R.id.btn4, R.id.btn5, R.id.btn6, R.id.btnMinus,
            R.id.btn1, R.id.btn2, R.id.btn3, R.id.btnPlus,
            R.id.btn0, R.id.btnPlusMinus, R.id.btnComma, R.id.btnEquals
        )

        buttons.forEach { id ->
            val btn = findViewById<Button>(id)
            btn.setOnClickListener {
                when (btn.text.toString()) {
                    "C" -> viewModel.onClear()
                    "=" -> viewModel.onCalculate()
                    "±" -> viewModel.onPlusMinus()
                    "⌫", "←", "DEL" -> viewModel.onBackspace()
                    else -> {
                        val input = when (btn.text.toString()) {
                            "−" -> "-"
                            "×" -> "*"
                            "÷" -> "/"
                            else -> btn.text.toString()
                        }
                        viewModel.onInput(input)
                    }
                }
            }
        }
    }

    private fun applyTheme(colorHex: String) {
        window.statusBarColor = Color.parseColor(colorHex)
        rootLayout.setBackgroundColor(Color.parseColor(colorHex))
    }
}
