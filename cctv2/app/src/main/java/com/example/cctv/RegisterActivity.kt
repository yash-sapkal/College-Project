package com.example.cctv

import android.content.Intent
import android.os.Bundle
import android.text.TextUtils
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.textfield.TextInputEditText

class RegisterActivity : AppCompatActivity() {

    private lateinit var btnRg: Button
    private lateinit var etName: TextInputEditText
    private lateinit var etPass: TextInputEditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_register)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        btnRg = findViewById(R.id.btnRg)
        etName = findViewById(R.id.etName)
        etPass = findViewById(R.id.etPass)

        btnRg.setOnClickListener {
            val name = etName.text.toString()
            val pass = etPass.text.toString()

            if(TextUtils.isEmpty(name)){
                Toast.makeText(this, "Please Enter Name!!", Toast.LENGTH_SHORT).show()
                etName.error = "Required!"
            }else if(TextUtils.isEmpty(pass)){
                Toast.makeText(this, "Please Enter Password!!", Toast.LENGTH_SHORT).show()
                etPass.error = "Required!"
            }else{
               val intent = Intent(this@RegisterActivity,LoginActivity::class.java)
                startActivity(intent)
                finish()
            }
        }
    }
}