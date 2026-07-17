package com.example.designamobiletask1

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import net.objecthunter.exp4j.ExpressionBuilder

class CalculatorActivity : AppCompatActivity() {

    private lateinit var tvDisplay: TextView
    private lateinit var tvResult: TextView
    private var lastNumeric: Boolean = false
    private var stateError: Boolean = false
    private var lastDot: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_calculator)

        tvDisplay = findViewById(R.id.tvDisplay)
        tvResult = findViewById(R.id.tvResult)

        // Number and operator buttons ids
        val buttons = listOf(
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
            R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9,
            R.id.btnDot, R.id.btnAdd, R.id.btnSub, R.id.btnMul, R.id.btnDiv,
            R.id.btnBraceOpen, R.id.btnBraceClose
        )

        for (id in buttons) {
            findViewById<Button>(id).setOnClickListener {
                val button = it as Button
                if (stateError) {
                    tvDisplay.text = button.text
                    stateError = false
                } else {
                    tvDisplay.append(button.text)
                }
                lastNumeric = true
                calculateLive()
            }
        }

        // Scientific Buttons
        findViewById<Button>(R.id.btnSin).setOnClickListener { appendFunction("sin(") }
        findViewById<Button>(R.id.btnCos).setOnClickListener { appendFunction("cos(") }
        findViewById<Button>(R.id.btnTan).setOnClickListener { appendFunction("tan(") }
        findViewById<Button>(R.id.btnLog).setOnClickListener { appendFunction("log10(") }
        findViewById<Button>(R.id.btnSqrt).setOnClickListener { appendFunction("sqrt(") }
        findViewById<Button>(R.id.btnPi).setOnClickListener { 
            tvDisplay.append("pi")
            lastNumeric = true
            calculateLive()
        }
        findViewById<Button>(R.id.btnSq).setOnClickListener { 
            tvDisplay.append("^2")
            lastNumeric = true
            calculateLive()
        }
        findViewById<Button>(R.id.btnPow).setOnClickListener { 
            tvDisplay.append("^")
            lastNumeric = false
            calculateLive()
        }

        // Clear and Delete
        findViewById<Button>(R.id.btnC).setOnClickListener {
            tvDisplay.text = ""
            tvResult.text = ""
            lastNumeric = false
            stateError = false
            lastDot = false
        }

        findViewById<Button>(R.id.btnDel).setOnClickListener {
            val text = tvDisplay.text.toString()
            if (text.isNotEmpty()) {
                tvDisplay.text = text.substring(0, text.length - 1)
                lastNumeric = tvDisplay.text.isNotEmpty()
                calculateLive()
            }
        }

        findViewById<Button>(R.id.btnEqual).setOnClickListener {
            onEqual()
        }
    }

    private fun appendFunction(func: String) {
        if (stateError) {
            tvDisplay.text = func
            stateError = false
        } else {
            tvDisplay.append(func)
        }
        lastNumeric = false
    }

    private fun calculateLive() {
        if (lastNumeric && !stateError) {
            val txt = tvDisplay.text.toString()
                .replace("×", "*")
                .replace("÷", "/")
            try {
                val expression = ExpressionBuilder(txt).build()
                val result = expression.evaluate()
                tvResult.text = removeZeroAfterDot(result.toString())
            } catch (ex: Exception) {
                tvResult.text = ""
            }
        }
    }

    private fun onEqual() {
        if (lastNumeric && !stateError) {
            val txt = tvDisplay.text.toString()
                .replace("×", "*")
                .replace("÷", "/")
            try {
                val expression = ExpressionBuilder(txt).build()
                val result = expression.evaluate()
                tvDisplay.text = removeZeroAfterDot(result.toString())
                tvResult.text = ""
                lastDot = true 
            } catch (ex: Exception) {
                tvDisplay.text = "Error"
                stateError = true
                lastNumeric = false
            }
        }
    }

    private fun removeZeroAfterDot(result: String): String {
        var value = result
        if (result.contains(".0") && result.endsWith(".0")) {
            value = result.substring(0, result.length - 2)
        }
        return value
    }
}
