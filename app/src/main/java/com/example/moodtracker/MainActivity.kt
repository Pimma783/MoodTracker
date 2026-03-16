package com.example.moodtracker

import android.content.Intent
import android.content.res.Configuration
import android.media.MediaPlayer
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private var selectedMood = "😊"
    private val moodList = mutableListOf<String>()
    private val TAG = "MoodTracker"

    override fun onCreate(savedInstanceState: Bundle?) {
        val prefs = getSharedPreferences("settings", MODE_PRIVATE)
        val isEnglish = prefs.getBoolean("isEnglish", true)
        setLocale(if (isEnglish) "en" else "th")

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etMoodNote = findViewById<EditText>(R.id.etMoodNote)
        val btnHappy = findViewById<Button>(R.id.btnHappy)
        val btnNeutral = findViewById<Button>(R.id.btnNeutral)
        val btnSad = findViewById<Button>(R.id.btnSad)
        val btnSave = findViewById<Button>(R.id.btnSave)
        val btnHistory = findViewById<Button>(R.id.btnHistory)
        val btnExit = findViewById<Button>(R.id.btnExit)
        val btnLanguage = findViewById<Button>(R.id.btnLanguage)

        btnHappy.setOnClickListener {
            selectedMood = "😊"
            Toast.makeText(this, "อารมณ์ดี!", Toast.LENGTH_SHORT).show()
        }

        btnNeutral.setOnClickListener {
            selectedMood = "😐"
            Toast.makeText(this, "อารมณ์ปกติ", Toast.LENGTH_SHORT).show()
        }

        btnSad.setOnClickListener {
            selectedMood = "😢"
            Toast.makeText(this, "อารมณ์ไม่ดี", Toast.LENGTH_SHORT).show()
        }

        // ปุ่มบันทึก พร้อมเสียง
        btnSave.setOnClickListener {
            val note = etMoodNote.text.toString()
            if (note.isEmpty()) {
                Toast.makeText(this, "กรุณากรอกบันทึกก่อน!", Toast.LENGTH_SHORT).show()
            } else {
                val entry = "$selectedMood $note"
                moodList.add(entry)
                Log.d(TAG, "บันทึกอารมณ์: $entry")

                // เล่นเสียง ข้อ 11
                val mediaPlayer = MediaPlayer.create(this, R.raw.save_sound)
                mediaPlayer.start()
                mediaPlayer.setOnCompletionListener {
                    mediaPlayer.release()
                }

                Toast.makeText(this, "บันทึกแล้ว!", Toast.LENGTH_SHORT).show()
                etMoodNote.text.clear()
            }
        }

        btnHistory.setOnClickListener {
            val intent = Intent(this, HistoryActivity::class.java)
            intent.putStringArrayListExtra("moodList", ArrayList(moodList))
            startActivity(intent)
        }

        btnExit.setOnClickListener {
            finish()
        }

        btnLanguage.setOnClickListener {
            val currentIsEnglish = prefs.getBoolean("isEnglish", true)
            val newIsEnglish = !currentIsEnglish
            prefs.edit().putBoolean("isEnglish", newIsEnglish).apply()
            setLocale(if (newIsEnglish) "en" else "th")
            recreate()
        }
    }

    private fun setLocale(lang: String) {
        val locale = Locale(lang)
        Locale.setDefault(locale)
        val config = Configuration()
        config.setLocale(locale)
        resources.updateConfiguration(config, resources.displayMetrics)
    }
}