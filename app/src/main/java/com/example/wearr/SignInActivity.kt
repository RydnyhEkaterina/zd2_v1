package com.example.wearr

import android.content.Intent
import android.content.SharedPreferences
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class SignInActivity : AppCompatActivity() {
    lateinit var etEmail : EditText
    lateinit var etPassword : EditText
    lateinit var Btn : Button
    lateinit var prefs : SharedPreferences
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sign_in)
        etEmail = findViewById(R.id.etEmail)
        etPassword = findViewById(R.id.etPassword)
        Btn = findViewById(R.id.btn)

        prefs = getSharedPreferences("Prefs", MODE_PRIVATE)

        Btn.setOnClickListener{
            signin()
        }
    }
    fun signin(){
        if (etEmail.text.toString().isNotEmpty() && etPassword.text.toString().isNotEmpty()){
            if (etPassword.text.toString().length < 8) {
                Toast.makeText(this, "Пароль должен содержать минимум 8 символов", Toast.LENGTH_SHORT).show()
                return
            }

            val savedEmail = prefs.getString("etEmail", "")
            val savedPassword = prefs.getString("etPassword", "")
            if (savedEmail ==""){
                prefs.edit().putString("etEmail", etEmail.text.toString()).apply()
                prefs.edit().putString("etPassword", etPassword.text.toString()).apply()
            }
            else{
                if (etEmail.text.toString() == savedEmail && etPassword.text.toString() == savedPassword){
                    val intent = Intent(this, MainActivity::class.java)
                    startActivity(intent)
                    finish()
                }
                else{
                    Toast.makeText(this, "Неверный логин или пароль", Toast.LENGTH_SHORT).show()
                }
            }
        } else{
            Toast.makeText(this, "Заполните все поля", Toast.LENGTH_SHORT).show()
        }
    }
}