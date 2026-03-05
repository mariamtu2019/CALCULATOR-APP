package com.example.calculator

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val inputA = findViewById<EditText>(R.id.input_a)
        val inputB = findViewById<EditText>(R.id.input_b)
        val resultView = findViewById<TextView>(R.id.result_view)

        val addBtn = findViewById<Button>(R.id.btn_add)
        val subBtn = findViewById<Button>(R.id.btn_sub)
        val mulBtn = findViewById<Button>(R.id.btn_mul)
        val divBtn = findViewById<Button>(R.id.btn_div)

        fun parseInputs(): Pair<Double?, Double?> {
            val a = inputA.text.toString().trim().takeIf { it.isNotEmpty() }?.toDoubleOrNull()
            val b = inputB.text.toString().trim().takeIf { it.isNotEmpty() }?.toDoubleOrNull()
            return Pair(a, b)
        }

        addBtn.setOnClickListener {
            val (a, b) = parseInputs()
            if (a == null || b == null) {
                resultView.text = getString(R.string.invalid_input)
            } else {
                resultView.text = getString(R.string.result_format, a + b)
            }
        }

        subBtn.setOnClickListener {
            val (a, b) = parseInputs()
            if (a == null || b == null) {
                resultView.text = getString(R.string.invalid_input)
            } else {
                resultView.text = getString(R.string.result_format, a - b)
            }
        }

        mulBtn.setOnClickListener {
            val (a, b) = parseInputs()
            if (a == null || b == null) {
                resultView.text = getString(R.string.invalid_input)
            } else {
                resultView.text = getString(R.string.result_format, a * b)
            }
        }

        divBtn.setOnClickListener {
            val (a, b) = parseInputs()
            if (a == null || b == null) {
                resultView.text = getString(R.string.invalid_input)
            } else if (b == 0.0) {
                resultView.text = getString(R.string.div_by_zero)
            } else {
                resultView.text = getString(R.string.result_format, a / b)
            }
        }
    }
}
