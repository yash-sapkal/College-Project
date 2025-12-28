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
import com.example.cctv.util.ConstantData
import com.google.android.material.textfield.TextInputEditText
import kotlin.coroutines.Continuation

class LoginActivity : AppCompatActivity() {
    private lateinit var etUser: TextInputEditText
    private lateinit var etUpass: TextInputEditText
    private lateinit var btnL: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        etUser = findViewById(R.id.etUser)
        etUpass = findViewById(R.id.etUpass)
        btnL = findViewById(R.id.btnL)

        btnL.setOnClickListener {
            val uname = etUser.text.toString()
            val upass = etUpass.text.toString()

            if (TextUtils.isEmpty(uname)){
                Toast.makeText(this,"Please Enter Username", Toast.LENGTH_SHORT).show()
                etUser.error = "Required!"
            }else if (TextUtils.isEmpty(upass)){
                Toast.makeText(this,"Please Enter Password", Toast.LENGTH_SHORT).show()
                etUpass.error = "Required!"
            }else{
                val sp = getSharedPreferences(ConstantData.SP_LOGIN, MODE_PRIVATE)
                val ed = sp.edit()
                ed.putString(ConstantData.KEY_UNAME,uname)
                ed.putString(ConstantData.KEY_UPASS,upass)
                ed.commit()


                if (uname.equals("admin") && upass.equals("admin")){
                    val intent = Intent(this@LoginActivity, AdminHomeActivity::class.java)
                    startActivity(intent)
                    finish()
                }else{
                    val intent = Intent(this@LoginActivity, HomeActivity::class.java)
                    startActivity(intent)
                    finish()
                }
            }
        }
    }
}