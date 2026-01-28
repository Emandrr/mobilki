package com.example.calculator.data.remote

import android.util.Log
import com.google.firebase.firestore.FirebaseFirestore



class FirebaseDataSource {
    private val db = FirebaseFirestore.getInstance()
    private val historyCollection = db.collection("calculator_history")
    private val themeDoc = db.collection("calculator_settings").document("theme")

    fun saveHistory(expression: String, result: String) {
        val data = hashMapOf(
            "expression" to expression,
            "result" to result,
            "timestamp" to System.currentTimeMillis()
        )
        historyCollection.add(data)
            .addOnSuccessListener { Log.d("FirebaseDataSource", "History saved") }
            .addOnFailureListener { e -> Log.e("FirebaseDataSource", "Error saving history", e) }
    }

    fun loadHistory(onResult: (List<Pair<String, String>>) -> Unit) {
        historyCollection.orderBy("timestamp")
            .get()
            .addOnSuccessListener { snapshot ->
                val list = snapshot.mapNotNull {
                    val expr = it.getString("expression")
                    val res = it.getString("result")
                    if (expr != null && res != null) expr to res else null
                }
                onResult(list)
            }
            .addOnFailureListener { e ->
                Log.e("FirebaseDataSource", "Error loading history", e)
                onResult(emptyList())
            }
    }

    fun saveTheme(colorHex: String) {
        themeDoc.set(mapOf("color" to colorHex))
            .addOnSuccessListener { Log.d("FirebaseDataSource", "Theme saved") }
            .addOnFailureListener { e -> Log.e("FirebaseDataSource", "Error saving theme", e) }
    }

    fun loadTheme(onResult: (String?) -> Unit) {
        themeDoc.get()
            .addOnSuccessListener { doc ->
                onResult(doc.getString("color"))
            }
            .addOnFailureListener { e ->
                Log.e("FirebaseDataSource", "Error loading theme", e)
                onResult(null)
            }
    }
}
