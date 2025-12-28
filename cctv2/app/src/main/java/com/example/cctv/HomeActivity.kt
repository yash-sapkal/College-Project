package com.example.cctv

import android.os.Bundle
import android.annotation.SuppressLint
import android.content.Intent
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.GravityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.drawerlayout.widget.DrawerLayout
import com.example.cctv.fragments.CartFragment
import com.example.cctv.fragments.HomeFragment
import com.example.cctv.fragments.InstallationFragment
import com.example.cctv.util.ConstantData
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.navigation.NavigationView

class HomeActivity : AppCompatActivity() {

    private lateinit var dLayout: DrawerLayout
    private lateinit var nav_view: NavigationView
    private lateinit var bnv: BottomNavigationView
    private lateinit var toolbar: Toolbar
    private lateinit var actionBarDrawerToggle: ActionBarDrawerToggle


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right,0)
            insets
        }
        dLayout = findViewById(R.id.dLayout)
        nav_view = findViewById(R.id.nav_view)
        bnv = findViewById(R.id.bnv)

        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)

        val toggle = androidx.appcompat.app.ActionBarDrawerToggle(this, dLayout, toolbar, R.string.nav_open, R.string.nav_close)
        dLayout.addDrawerListener(toggle)
        toggle.syncState()

        val sp = getSharedPreferences(ConstantData.SP_LOGIN, MODE_PRIVATE)
        val uname = sp.getString(ConstantData.KEY_UNAME,"User")

        val header = nav_view.getHeaderView(0)
        val  nameTv : TextView =  header.findViewById(R.id.nameTv)

        nameTv.text = uname

        supportFragmentManager.beginTransaction().replace(R.id.frameUser, HomeFragment()).commit()

        nav_view.setNavigationItemSelectedListener {
            when (it.itemId) {
                R.id.nav_logout -> {
                    sp.edit().clear().apply()
                    startActivity(Intent(this, LoginActivity::class.java))
                    finish()
                }
            }
            dLayout.closeDrawer(GravityCompat.START)
            true
        }

        bnv.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.home -> {
                    supportFragmentManager.beginTransaction().replace(R.id.frameUser, HomeFragment()).commit()
                    true
                }
                R.id.service -> {
                    supportFragmentManager.beginTransaction().replace(R.id.frameUser, InstallationFragment()).commit()
                    true
                }
                R.id.cart -> {
                    supportFragmentManager.beginTransaction().replace(R.id.frameUser, CartFragment()).commit()
                    true
                }
                else -> false
            }

        }
    }
    override fun onBackPressed() {
        if (dLayout.isDrawerOpen(GravityCompat.START)){
            dLayout.closeDrawer(GravityCompat.START)
        }else{
            super.onBackPressed()
        }
    }
}