package com.wagnerleodoro.finapp

import android.annotation.SuppressLint
import android.os.Build
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ExtratoActivity : AppCompatActivity() {
    private lateinit var btnGoBack : Button
    private lateinit var tvSaldo : TextView
    private lateinit var recyclerView: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_extrato)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        recyclerView = findViewById(R.id.rcView)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = OperationAdapter(OperationsRepository.getOperations())

        btnGoBack = findViewById<Button>(R.id.btnGoBack)
        tvSaldo = findViewById<TextView>(R.id.tvSaldoResult)

        @SuppressLint("DefaultLocale")
        fun formatCurrency(value: Double): String {
            val formattedValue = String.format("%.2f", value)
            return "R$ $formattedValue"
        }

        val operations = OperationsRepository.getOperations()

        val saldo = operations.sumOf { operation -> if (operation.isDebit) -operation.value else operation.value }
        tvSaldo.text = formatCurrency(saldo)

        btnGoBack.setOnClickListener {
            finish()
        }
    }
}