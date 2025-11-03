package com.example.myapplication

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.content.Intent
import android.icu.util.Calendar
import android.os.Bundle
import android.provider.CalendarContract
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.text.SimpleDateFormat
import java.util.Locale


class EntryActivity : AppCompatActivity() {

    lateinit var btnBack: Button
    lateinit var txtViewDetail: TextView
    lateinit var btnEntrySubmit: Button
    lateinit var spinnerCity: Spinner
    lateinit var txtDOB: TextView
    lateinit var txtTime: TextView

    var selectedDOB = ""
    var selectedTime = ""
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_entry)

        btnBack = findViewById(R.id.btnBack)
        txtViewDetail = findViewById(R.id.txtViewDetail)
        btnEntrySubmit = findViewById(R.id.btnEntrySubmit)
        spinnerCity = findViewById(R.id.spinnerCity)
        txtDOB = findViewById(R.id.txtDOB)
        txtTime = findViewById(R.id.txtTime)

        val data = intent.extras
        var msg = data?.getString("msg")
        var id = data?.getInt("id")

        if (msg.isNullOrEmpty()) {
            msg = "Empty Message"
        }

        txtViewDetail.text = "$msg : $id"
        btnBack.setOnClickListener {
            intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }
        //spinner
        val cityList = listOf("Select your City", "Yangon", "Mandalay", "Naypyidaw")
//       val adapter= ArrayAdapter(this,android.R.layout.simple_spinner_item,cityList)
//        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        val adapter = ArrayAdapter(this, R.layout.custom_spinner_item, cityList)
        adapter.setDropDownViewResource(R.layout.custom_spinner_dropdown_item)

        spinnerCity.adapter = adapter

        btnEntrySubmit.setOnClickListener {
            val selectedCity = spinnerCity.selectedItem.toString()
            if (selectedCity == cityList[0]) {
                Toast.makeText(this, "Please Add Your City", Toast.LENGTH_LONG).show()
            } else {
                Toast.makeText(this, "You Selected:$selectedCity", Toast.LENGTH_LONG).show()
            }
        }
        //Date Picker
        txtDOB.setOnClickListener {
            showDatePickerDialog()
        }
        txtTime.setOnClickListener {
            showtimePickerDialog()
        }

    }//on create

    private fun showtimePickerDialog() {
        val calendar = Calendar.getInstance()
        val timePickerDialog = TimePickerDialog(
            this, { _, hr, min ->
//            txtTime.text="$hr:$min"
                val c = Calendar.getInstance()
                c.set(Calendar.HOUR_OF_DAY, hr)
                c.set(Calendar.MINUTE, min)
                var timeFormat = SimpleDateFormat("hh:mm a", Locale.getDefault())
                selectedTime = timeFormat.format(c.time).toString()
                txtTime.text = selectedTime.toString()

            },
            calendar.get(Calendar.HOUR_OF_DAY),
            calendar.get(Calendar.MINUTE),
            false
        )
        timePickerDialog.show()
    }

    private fun showDatePickerDialog() {
        val calendar = Calendar.getInstance()
        val datePickerDialog = DatePickerDialog(
            this, { _, y, m, d ->
//            selectedDOB="$y/ ${m+1}/ $d"
                val c = Calendar.getInstance()
                c.set(y, m, d)
                val dateFormat = SimpleDateFormat("dd MMMM yyyy", Locale.getDefault())
                selectedDOB = dateFormat.format(c.time).toString()
                txtDOB.text = selectedDOB.toString()
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)

        )
        datePickerDialog.show()


    }//date picker

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        val result = when (item.itemId) {
            R.id.itemHome -> {
                intent = Intent(this, MainActivity::class.java)
                startActivity(intent)
                true
            }

            R.id.itemSetting -> {
                Toast.makeText(this, "Clicked Setting", Toast.LENGTH_LONG).show()
                true
            }

            R.id.itemSearch -> {
                Toast.makeText(this, "Clicked Search", Toast.LENGTH_LONG).show()
                true
            }

            R.id.itemExit -> {
                finish()
                true
            }

            else -> false
        }
return true
    }

}//end class