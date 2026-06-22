package com.example.passwordgenerator

import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.NumberPicker
import android.widget.SeekBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    private val lower = "abcdefghijklmnopqrstuvwxyz"
    private val upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
    private val digits = "0123456789"
    private val special = "!@#$%^&*"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val lengthLabel = findViewById<TextView>(R.id.lengthLabel)
        val lengthSeekBar = findViewById<SeekBar>(R.id.lengthSeekBar)
        val countPicker = findViewById<NumberPicker>(R.id.countPicker)

        val lowerCheck = findViewById<CheckBox>(R.id.lowerCaseCheck)
        val upperCheck = findViewById<CheckBox>(R.id.upperCaseCheck)
        val digitsCheck = findViewById<CheckBox>(R.id.digitsCheck)
        val specialCheck = findViewById<CheckBox>(R.id.specialCheck)

        val resultText = findViewById<TextView>(R.id.resultText)
        val generateButton = findViewById<Button>(R.id.generateButton)

        countPicker.minValue = 1
        countPicker.maxValue = 15
        countPicker.value = 1

        lengthSeekBar.max = 14
        lengthSeekBar.progress = 6

        lengthLabel.text = "Длина пароля: 12"

        lengthSeekBar.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                val length = progress + 6
                lengthLabel.text = "Длина пароля: $length"
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {}

            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        generateButton.setOnClickListener {

            var chars = ""

            if (lowerCheck.isChecked) chars += lower
            if (upperCheck.isChecked) chars += upper
            if (digitsCheck.isChecked) chars += digits
            if (specialCheck.isChecked) chars += special

            if (chars.isEmpty()) {
                Toast.makeText(
                    this,
                    "Выберите хотя бы один тип символов",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            val length = lengthSeekBar.progress + 6
            val count = countPicker.value

            val builder = StringBuilder()

            repeat(count) {
                repeat(length) {
                    builder.append(chars[Random.nextInt(chars.length)])
                }
                builder.append("\n")
            }

            resultText.text = builder.toString()
        }
    }
}