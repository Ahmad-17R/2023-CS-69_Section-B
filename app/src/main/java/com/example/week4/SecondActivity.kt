package com.example.week4

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import java.util.*

class SecondActivity : AppCompatActivity() {

    private var selectedDate = ""
    private var selectedTime = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.second_activity)

        val btnBack = findViewById<Button>(R.id.btn_back)
        val etName = findViewById<EditText>(R.id.et_name)
        val etPhone = findViewById<EditText>(R.id.et_phone)
        val etEmail = findViewById<EditText>(R.id.et_email)
        val spType = findViewById<Spinner>(R.id.sp_appointment_type)
        val btnDate = findViewById<Button>(R.id.btn_pick_date)
        val tvDate = findViewById<TextView>(R.id.tv_selected_date)
        val btnTime = findViewById<Button>(R.id.btn_pick_time)
        val tvTime = findViewById<TextView>(R.id.tv_selected_time)
        val rgGender = findViewById<RadioGroup>(R.id.rg_gender)
        val cbTerms = findViewById<CheckBox>(R.id.cb_terms)
        val btnConfirm = findViewById<Button>(R.id.btn_confirm)

        btnBack.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        btnDate.setOnClickListener {
            val calendar = Calendar.getInstance()
            val datePickerDialog = DatePickerDialog(this, { _, year, month, day ->
                selectedDate = "$day/${month + 1}/$year"
                tvDate.text = selectedDate
            }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH))
            datePickerDialog.show()
        }

        btnTime.setOnClickListener {
            val calendar = Calendar.getInstance()
            val timePickerDialog = TimePickerDialog(this, { _, hour, minute ->
                selectedTime = String.format("%02d:%02d", hour, minute)
                tvTime.text = selectedTime
            }, calendar.get(Calendar.HOUR_OF_DAY), calendar.get(Calendar.MINUTE), true)
            timePickerDialog.show()
        }

        btnConfirm.setOnClickListener {
            val name = etName.text.toString()
            val phone = etPhone.text.toString()
            val email = etEmail.text.toString()
            val type = spType.selectedItem.toString()
            val genderId = rgGender.checkedRadioButtonId
            val gender = if (genderId != -1) findViewById<RadioButton>(genderId).text.toString() else ""

            if (name.isEmpty()) {
                etName.error = getString(R.string.error_name_empty)
                return@setOnClickListener
            }
            if (phone.isEmpty()) {
                etPhone.error = getString(R.string.error_phone_empty)
                return@setOnClickListener
            }
            if (email.isEmpty()) {
                etEmail.error = getString(R.string.error_email_empty)
                return@setOnClickListener
            }
            if (selectedDate.isEmpty()) {
                Toast.makeText(this, "Please select a date", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (selectedTime.isEmpty()) {
                Toast.makeText(this, "Please select a time", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (gender.isEmpty()) {
                Toast.makeText(this, "Please select gender", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (!cbTerms.isChecked) {
                Toast.makeText(this, getString(R.string.error_terms_required), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val intent = Intent(this, ConfirmationActivity::class.java).apply {
                putExtra("NAME", name)
                putExtra("PHONE", phone)
                putExtra("EMAIL", email)
                putExtra("TYPE", type)
                putExtra("DATE", selectedDate)
                putExtra("TIME", selectedTime)
                putExtra("GENDER", gender)
            }
            startActivity(intent)
        }
    }
}
