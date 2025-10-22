package com.example.pr21

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.content.Intent
import android.content.SharedPreferences
import android.widget.EditText
import android.widget.Toast

class MainActivity : AppCompatActivity() {
    private lateinit var sharedPreferences: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        sharedPreferences = getSharedPreferences("user_prefs", MODE_PRIVATE)
        checkUser()
    }

    private fun checkUser() {
        val savedEmail = sharedPreferences.getString("email", null)
        val savedPassword = sharedPreferences.getString("password", null)

        if (savedEmail != null && savedPassword != null) {
            val intent = Intent(this, main::class.java)
            startActivity(intent)
            finish()
        }
    }

    private fun isValidEmail(email: String): Boolean {
        val emailPattern = "[a-zA-Z0-9._-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}"
        return email.matches(emailPattern.toRegex())
    }

    fun GoMain(view: View) {
        val email = findViewById<EditText>(R.id.Email).text.toString()
        val password = findViewById<EditText>(R.id.Password).text.toString()

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Заполните все поля", Toast.LENGTH_SHORT).show()
            return
        }

        if (!isValidEmail(email)) {
            Toast.makeText(this, "Введите корректный email", Toast.LENGTH_SHORT).show()
            return
        }

        // Проверяем, совпадают ли введенные данные с сохраненными
        val savedEmail = sharedPreferences.getString("email", null)
        val savedPassword = sharedPreferences.getString("password", null)

        if (savedEmail != null && savedPassword != null) {
            // Если данные уже сохранены, проверяем их
            if (email != savedEmail || password != savedPassword) {
                Toast.makeText(this, "Неверный email или пароль", Toast.LENGTH_SHORT).show()
                return
            }
        } else {
            // Если данных нет, сохраняем их
            sharedPreferences.edit()
                .putString("email", email)
                .putString("password", password)
                .apply()
        }

        val intent = Intent(this, main::class.java)
        startActivity(intent)
        finish()
    }
}