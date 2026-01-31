package com.example.calculator

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.calculator.databinding.ActivityChangeThemeBinding

class changeThemeActivity : AppCompatActivity() {
    lateinit var switchBinding: ActivityChangeThemeBinding
    lateinit var sharedPrefrences:SharedPreferences
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        switchBinding=ActivityChangeThemeBinding.inflate(layoutInflater)
        val view=switchBinding.root
        enableEdgeToEdge()
        setContentView(view)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        switchBinding.toolbar2.setNavigationOnClickListener {
            finish()
        }
        switchBinding.themeSwithch.setOnCheckedChangeListener { compoundButton, isChecked ->
sharedPrefrences=this.getSharedPreferences("Dark Theme",Context.MODE_PRIVATE)
            val editor=sharedPrefrences.edit()
            if(isChecked){
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
                editor.putBoolean("switch",true)

            }else{
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
                editor.putBoolean("switch",false)

            }
            editor.apply()
        }
    }

    override fun onResume() {
        sharedPrefrences=this.getSharedPreferences("Dark Theme",Context.MODE_PRIVATE)
        val  isDark=sharedPrefrences.getBoolean("switch",false)
        switchBinding.themeSwithch.isChecked=isDark
        super.onResume()
    }
}