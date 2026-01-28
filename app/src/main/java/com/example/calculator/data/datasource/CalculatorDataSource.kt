package com.example.calculator.data.datasource

class CalculatorDataSource {

    fun evaluate(expression: String): Double {
        return try {
            calculate(expression.replace(",", "."))
        } catch (e: Exception) {
            Double.NaN
        }
    }

    private fun calculate(expr: String): Double {
        val values = mutableListOf<Double>()
        val ops = mutableListOf<Char>()
        var i = 0

        fun priority(c: Char) = when (c) {
            '+', '-' -> 1
            '*', '/' -> 2
            '%' -> 3
            else -> 0
        }

        fun apply() {
            val op = ops.removeAt(ops.lastIndex)
            when (op) {
                '%' -> {
                    val a = values.removeAt(values.lastIndex)
                    values.add(a / 100)
                }
                else -> {
                    val b = values.removeAt(values.lastIndex)
                    val a = values.removeAt(values.lastIndex)
                    val r = when (op) {
                        '+' -> a + b
                        '-' -> a - b
                        '*' -> a * b
                        '/' -> if (b == 0.0) Double.POSITIVE_INFINITY else a / b
                        else -> 0.0
                    }
                    values.add(r)
                }
            }
        }

        while (i < expr.length) {
            val c = expr[i]

            if (c.isDigit() || c == '.' || (c == '-' && (i == 0 || expr[i - 1] in "+-*/%"))) {
                val start = i
                i++
                while (i < expr.length && (expr[i].isDigit() || expr[i] == '.')) i++
                values.add(expr.substring(start, i).toDouble())
                continue
            }

            if (c in "+-*/%") {
                while (ops.isNotEmpty() && priority(ops.last()) >= priority(c)) {
                    apply()
                }
                ops.add(c)
            }

            i++
        }

        while (ops.isNotEmpty()) apply()

        return values.lastOrNull() ?: 0.0
    }
}
