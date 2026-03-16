package com.example.moodtracker

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class HistoryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_history)

        val tvHistory = findViewById<TextView>(R.id.tvHistory)
        val btnBack = findViewById<Button>(R.id.btnBack)

        // รับข้อมูลจาก MainActivity
        val moodList = intent.getStringArrayListExtra("moodList") ?: arrayListOf()

        // for loop วนแสดงประวัติ ข้อ 3
        var historyText = ""
        for (item in moodList) {
            historyText += "• $item\n"
        }

        // ถ้าไม่มีข้อมูล
        if (historyText.isEmpty()) {
            tvHistory.text = "ยังไม่มีประวัติการบันทึก"
        } else {
            tvHistory.text = historyText
        }

        // ปุ่มกลับ
        btnBack.setOnClickListener {
            finish()
        }
    }
}