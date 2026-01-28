package com.example.calculator.presentation

import android.graphics.Color
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class HistoryAdapter(private val items: List<Pair<String,String>>) :
    RecyclerView.Adapter<HistoryAdapter.HistoryViewHolder>() {

    class HistoryViewHolder(val textView: TextView) : RecyclerView.ViewHolder(textView)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HistoryViewHolder {
        val tv = TextView(parent.context)
        tv.setTextColor(Color.WHITE)
        tv.textSize = 16f
        tv.setPadding(8,4,8,4)
        return HistoryViewHolder(tv)
    }

    override fun onBindViewHolder(holder: HistoryViewHolder, position: Int) {
        val item = items[position]
        holder.textView.text = "${item.first} = ${item.second}"
    }

    override fun getItemCount(): Int = items.size
}