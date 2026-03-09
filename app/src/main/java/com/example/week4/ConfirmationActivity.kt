package com.example.week4

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ConfirmationActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_confirmation)

        val name = intent.getStringExtra("NAME")
        val phone = intent.getStringExtra("PHONE")
        val email = intent.getStringExtra("EMAIL")
        val type = intent.getStringExtra("TYPE")
        val date = intent.getStringExtra("DATE")
        val time = intent.getStringExtra("TIME")
        val gender = intent.getStringExtra("GENDER")

        findViewById<TextView>(R.id.tv_res_name).text = getString(R.string.label_summary_name, name)
        findViewById<TextView>(R.id.tv_res_phone).text = getString(R.string.label_summary_phone, phone)
        findViewById<TextView>(R.id.tv_res_email).text = getString(R.string.label_summary_email, email)
        findViewById<TextView>(R.id.tv_res_type).text = getString(R.string.label_summary_type, type)
        findViewById<TextView>(R.id.tv_res_date).text = getString(R.string.label_summary_date, date)
        findViewById<TextView>(R.id.tv_res_time).text = getString(R.string.label_summary_time, time)
        findViewById<TextView>(R.id.tv_res_gender).text = getString(R.string.label_summary_gender, gender)

        findViewById<Button>(R.id.btn_home).setOnClickListener {
            val intent = android.content.Intent(this, MainActivity::class.java)
            intent.flags = android.content.Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
        }
    }
}
