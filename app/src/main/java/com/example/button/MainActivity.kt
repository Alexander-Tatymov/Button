package com.example.button

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import android.app.Activity
import android.widget.ImageButton

class MainActivity : Activity(), View.OnClickListener {

    private lateinit var imgrobot: ImageView
    private lateinit var txtComment: TextView
    private lateinit var editTextName: EditText
    private lateinit var btnOk: ImageButton
    private lateinit var btnReset: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        editTextName = findViewById(R.id.editTextName)
        btnOk = findViewById(R.id.btnOk)
        txtComment = findViewById(R.id.txtComment)
        imgrobot = findViewById(R.id.imgrobot)
        btnReset = findViewById(R.id.btnReset)


        btnOk.setOnClickListener(this)


        btnReset.setOnClickListener {
            resetUI()
        }
    }

    override fun onClick(v: View?) {
        if (v?.id == R.id.btnOk) {
            handleButtonClick()
        }
    }

    private fun handleButtonClick() {
        val name = editTextName.text.toString().trim()
        if (name.isNotEmpty()) {

            btnOk.visibility = View.GONE
            editTextName.visibility = View.GONE


            imgrobot.visibility = View.VISIBLE


            txtComment.text = "Здравствуй, $name!\nДобро пожаловать в мир разработки!"
        } else {
            Toast.makeText(this, "Пожалуйста, введите имя", Toast.LENGTH_SHORT).show()
        }
    }

    private fun resetUI() {

        btnOk.visibility = View.VISIBLE
        editTextName.visibility = View.VISIBLE
        imgrobot.visibility = View.GONE
        txtComment.text = ""
        editTextName.text.clear()
    }
}