package com.example.lab_week_01

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val nameDisplay = findViewById<TextView>(R.id.name_display)
        val nameWrapper = findViewById<TextInputLayout>(R.id.name_wrapper)
        val studentWrapper = findViewById<TextInputLayout>(R.id.student_wrapper)
        val nameInput = findViewById<TextInputEditText>(R.id.name_input)
        val studentInput = findViewById<TextInputEditText>(R.id.student_input)
        val submitBtn = findViewById<Button>(R.id.name_submit)

        submitBtn.setOnClickListener {

            nameWrapper.error = null
            studentWrapper.error = null

            val nameText = nameInput?.text?.toString()?.trim() ?: ""
            val studentText = studentInput?.text?.toString()?.trim() ?: ""

            if (nameText.isEmpty()) {
                nameWrapper.error = getString(R.string.name_empty)
                nameInput?.requestFocus()
                Toast.makeText(this, getString(R.string.name_empty), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (studentText.length != 11 || !studentText.all { it.isDigit() }) {
                studentWrapper.error = getString(R.string.student_number_invalid)
                studentInput?.requestFocus()
                Toast.makeText(this, getString(R.string.student_number_invalid), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val result = "${getString(R.string.name_greet)}\n$nameText\n${getString(R.string.student_number_label)}: $studentText"
            nameDisplay.text = result

            Toast.makeText(this, "Submission successful", Toast.LENGTH_SHORT).show()
        }
    }
}
