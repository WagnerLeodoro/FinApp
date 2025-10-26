package com.wagnerleodoro.finapp

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class OperationAdapter(private val operations: List<Operations>) : RecyclerView.Adapter<OperationAdapter.ViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_transaction, parent, false)
        return ViewHolder(view)
    }

    @SuppressLint("DefaultLocale", "SetTextI18n")
    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
       val operation = operations[position]
        holder.tvTransaction.text = if (operation.isDebit) "Débito" else "Crédito"
        holder.tvDescription.text = operation.description
        holder.tvTotal.text ="R$ ${String.format("%.2f", operation.value)}"
    }

    override fun getItemCount(): Int {
        return operations.size
    }

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTransaction: TextView = itemView.findViewById(R.id.tvTransactionResult)
        val tvDescription: TextView = itemView.findViewById(R.id.tvDescriptionResult)
        val tvTotal: TextView = itemView.findViewById(R.id.tvTotalResult)

    }

}