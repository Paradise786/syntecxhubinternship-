package com.example.designamobiletask1

import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import org.json.JSONArray
import org.json.JSONObject

class ToDoActivity : AppCompatActivity() {

    private lateinit var adapter: TaskAdapter
    private val taskList = mutableListOf<Task>()
    private lateinit var tvEmpty: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_to_do)

        tvEmpty = findViewById(R.id.tvEmpty)
        val rvTasks: RecyclerView = findViewById(R.id.rvTasks)
        val fabAdd: FloatingActionButton = findViewById(R.id.fabAdd)

        loadTasks()

        adapter = TaskAdapter(taskList) {
            saveTasks()
            updateEmptyState()
        }

        rvTasks.layoutManager = LinearLayoutManager(this)
        rvTasks.adapter = adapter

        updateEmptyState()

        fabAdd.setOnClickListener {
            showAddTaskDialog()
        }
    }

    private fun showAddTaskDialog() {
        val editText = EditText(this)
        editText.hint = "Enter task title"
        
        AlertDialog.Builder(this)
            .setTitle("New Task")
            .setView(editText)
            .setPositiveButton("Add") { _, _ ->
                val title = editText.text.toString()
                if (title.isNotEmpty()) {
                    val newTask = Task(title = title)
                    taskList.add(newTask)
                    adapter.notifyItemInserted(taskList.size - 1)
                    saveTasks()
                    updateEmptyState()
                } else {
                    Toast.makeText(this, "Title cannot be empty", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun updateEmptyState() {
        tvEmpty.visibility = if (taskList.isEmpty()) View.VISIBLE else View.GONE
    }

    private fun saveTasks() {
        val sharedPreferences = getSharedPreferences("ToDoPrefs", Context.MODE_PRIVATE)
        val editor = sharedPreferences.edit()
        val jsonArray = JSONArray()
        
        for (task in taskList) {
            val jsonObject = JSONObject()
            jsonObject.put("id", task.id)
            jsonObject.put("title", task.title)
            jsonObject.put("isCompleted", task.isCompleted)
            jsonArray.put(jsonObject)
        }
        
        editor.putString("tasks", jsonArray.toString())
        editor.apply()
    }

    private fun loadTasks() {
        val sharedPreferences = getSharedPreferences("ToDoPrefs", Context.MODE_PRIVATE)
        val tasksString = sharedPreferences.getString("tasks", null)
        
        if (tasksString != null) {
            val jsonArray = JSONArray(tasksString)
            for (i in 0 until jsonArray.length()) {
                val jsonObject = jsonArray.getJSONObject(i)
                val task = Task(
                    jsonObject.getLong("id"),
                    jsonObject.getString("title"),
                    jsonObject.getBoolean("isCompleted")
                )
                taskList.add(task)
            }
        }
    }
}
