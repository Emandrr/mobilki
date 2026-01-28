package com.example.calculator.presentation

import android.os.Bundle
import android.widget.Button
import android.widget.GridLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.calculator.R
import com.example.calculator.data.datasource.CalculatorDataSource
import com.example.calculator.data.repository.CalculatorRepositoryImpl
import com.example.calculator.domain.usecase.CalculateUseCase

class MainActivity : AppCompatActivity() {

    private lateinit var display: TextView
    private lateinit var viewModel: CalculatorViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        display = findViewById(R.id.display)

        val dataSource = CalculatorDataSource()
        val repository = CalculatorRepositoryImpl(dataSource)
        val useCase = CalculateUseCase(repository)
        viewModel = CalculatorViewModel(useCase)

        viewModel.display.observe(this) { display.text = it }

        val grid = findViewById<GridLayout>(R.id.buttonsGrid)
        for (i in 0 until grid.childCount) {
            val btn = grid.getChildAt(i) as? Button ?: continue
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
}
