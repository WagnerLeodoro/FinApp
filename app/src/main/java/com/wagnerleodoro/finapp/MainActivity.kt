package com.wagnerleodoro.finapp

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private lateinit var registerButton: Button
    private lateinit var statementButton: Button
    private lateinit var exitButton: Button

    @SuppressLint("UnsafeIntentLaunch")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        registerButton = findViewById(R.id.btnRegister)
        statementButton = findViewById(R.id.btnStatement)
        exitButton = findViewById(R.id.btnExit)

        registerButton.setOnClickListener {
            // Lógica para abrir a tela de cadastro
            val intent = Intent(this, RegisterCashFlow::class.java)
            startActivity(intent)
        }

        statementButton.setOnClickListener {
            //Lógica para abrir a tela de extrato
            val intent = Intent(this, ExtratoActivity::class.java)
            startActivity(intent)
        }

        exitButton.setOnClickListener {
            this.finish()
        }
    }
}