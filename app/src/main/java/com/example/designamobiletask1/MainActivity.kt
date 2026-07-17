package com.example.designamobiletask1

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Dashboard Buttons Click Listeners
        findViewById<Button>(R.id.btnCalculator).setOnClickListener {
            startActivity(Intent(this, CalculatorActivity::class.java))
        }

        findViewById<Button>(R.id.btnToDo).setOnClickListener {
            startActivity(Intent(this, ToDoActivity::class.java))
        }

        findViewById<Button>(R.id.btnClock).setOnClickListener {
            startActivity(Intent(this, ClockActivity::class.java))
        }
    }
}
