package com.example.xpenzo

import android.annotation.SuppressLint
import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import java.util.Calendar
import java.text.SimpleDateFormat
import java.util.Locale

class MainActivity5 : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main5)

        val imageViewCalendar = findViewById<ImageView>(R.id.imageViewCalendar)
        val textViewDate = findViewById<TextView>(R.id.textViewDate)

        imageViewCalendar.setOnClickListener {
            // Get current date
            val c = Calendar.getInstance()
            val year = c.get(Calendar.YEAR)
            val month = c.get(Calendar.MONTH)
            val day = c.get(Calendar.DAY_OF_MONTH)

            // Show date picker dialog
            val datePickerDialog = DatePickerDialog(
                this,
                { _, selectedYear, selectedMonth, selectedDay ->
                    val selectedCalendar = Calendar.getInstance()
                    selectedCalendar.set(selectedYear, selectedMonth, selectedDay)
                    val sdf = SimpleDateFormat("EEE, MMM d, yyyy", Locale.getDefault())
                    val formattedDate = sdf.format(selectedCalendar.time)
                    textViewDate.text = formattedDate
                },
                year, month, day
            )
            datePickerDialog.show()
        }
    }
}
