package com.example.myapplication

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.viewModels

class MainActivity : AppCompatActivity() {
    private val viewModel: CurrencyViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    setContentView(R.layout.activity_main)

        val etSoles =findViewById<EditText>(R.id.etSoles)
        val tvRes = findViewById<TextView>(R.id.tvDolares)

        viewModel.dolares.observe(this){texto ->
            tvRes.text=texto
        }
        findViewById<Button>(R.id.btnConvertir).setOnClickListener {
            val monto = etSoles.text.toString().toDoubleOrNull() ?:0.0
            viewModel.convertir(monto)
        }
    }
}