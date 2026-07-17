package com.example.designamobiletask1

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.materialswitch.MaterialSwitch
import java.text.SimpleDateFormat
import java.util.*

class ClockActivity : AppCompatActivity() {

    private lateinit var tvTime: TextView
    private lateinit var tvDate: TextView
    private lateinit var swFormat: MaterialSwitch
    
    private val handler = Handler(Looper.getMainLooper())
    private var isRunning = true

    private val timeRunnable = object : Runnable {
        override fun run() {
            if (isRunning) {
                updateTime()
                handler.postDelayed(this, 1000)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_clock)

        tvTime = findViewById(R.id.tvTime)
        tvDate = findViewById(R.id.tvDate)
        swFormat = findViewById(R.id.swFormat)
        
        val btnStart: Button = findViewById(R.id.btnStart)
        val btnStop: Button = findViewById(R.id.btnStop)

        btnStart.setOnClickListener {
            if (!isRunning) {
                isRunning = true
                handler.post(timeRunnable)
            }
        }

        btnStop.setOnClickListener {
            isRunning = false
        }

        // Initial start
        handler.post(timeRunnable)
    }

    private fun updateTime() {
        val calendar = Calendar.getInstance()
        
        // Time Format
        val pattern = if (swFormat.isChecked) "HH:mm:ss" else "hh:mm:ss a"
        val timeFormat = SimpleDateFormat(pattern, Locale.getDefault())
        tvTime.text = timeFormat.format(calendar.time)

        // Date Format
        val dateFormat = SimpleDateFormat("EEEE, d MMM yyyy", Locale.getDefault())
        tvDate.text = dateFormat.format(calendar.time)
    }

    override fun onResume() {
        super.onResume()
        if (isRunning) handler.post(timeRunnable)
    }

    override fun onPause() {
        super.onPause()
        handler.removeCallbacks(timeRunnable)
    }
}
