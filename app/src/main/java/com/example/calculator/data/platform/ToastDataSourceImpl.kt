package com.example.calculator.data.platform

import android.content.Context
import android.widget.Toast

class ToastDataSourceImpl(private val context: Context) {
    fun show(message: String) {
        Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
    }
}
