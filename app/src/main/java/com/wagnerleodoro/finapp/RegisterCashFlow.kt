package com.wagnerleodoro.finapp

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class RegisterCashFlow : AppCompatActivity() {
    private lateinit var creditButton: RadioButton
    private lateinit var debitButton: RadioButton
    private lateinit var etValue: EditText
    private lateinit var etDescription: EditText
    private lateinit var addRegisterButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_register_cash_flow)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        creditButton = findViewById(R.id.rbCredit)
        debitButton = findViewById(R.id.rbDebit)
        etValue = findViewById(R.id.etValue)
        etDescription = findViewById(R.id.etDescription)
        addRegisterButton = findViewById(R.id.btnAddRegister)

        addRegisterButton.setOnClickListener {
            onSave()
        }

        val openExtratoButton = findViewById<Button>(R.id.btnExtrato)

        openExtratoButton.setOnClickListener {
            openExtratoActivity()
        }

    }

    fun onSave() {
        val value = extractValue() ?: return
        val isDebit = determineOperationType() ?: return
        val description = etDescription.text.toString()

        if (description.isNotEmpty()) {
            val operation = Operations(isDebit, description, value)
            OperationsRepository.addOperation(operation)
            Toast.makeText(this, "Transação salva!", Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(this, "Preencha todos os campos corretamente!", Toast.LENGTH_SHORT)
                .show()
        }

        clearInputFields()
    }

    fun openExtratoActivity() {
        val intent = Intent(this, ExtratoActivity::class.java)
        startActivity(intent)
    }

    private fun extractValue(): Double? {
        val valueText = etValue.text.toString()
        return try {
            valueText.toDouble().also {
                if (it <= 0) {
                    throw NumberFormatException("Valor deve ser maior que zero")
                }
            }
        } catch (
            e: NumberFormatException
        ) {
            println("Error: ${e.message}")
            null
        }
    }

    private fun determineOperationType(): Boolean? {
        return when {
            creditButton.isChecked -> false
            debitButton.isChecked -> true
            else -> null
        }
    }

    private fun clearInputFields() {
        etValue.text.clear()
        etDescription.text.clear()
    }
}