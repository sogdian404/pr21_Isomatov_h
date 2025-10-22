package com.example.pr21

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.content.Intent
import android.content.SharedPreferences
import android.widget.EditText
import android.widget.Toast
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class main : AppCompatActivity() {
    private lateinit var sharedPreferences: SharedPreferences
    private val bookList = mutableListOf<Book>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        sharedPreferences = getSharedPreferences("user_prefs", MODE_PRIVATE)
        loadBooks()
    }

    fun GoBack(view: View) {
        sharedPreferences.edit().remove("email").remove("password").apply()
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
        finish()
    }

    fun AddBook(view: View) {
        val bookName = findViewById<EditText>(R.id.BookName).text.toString()
        val author = findViewById<EditText>(R.id.author).text.toString()
        val pagesText = findViewById<EditText>(R.id.pagesCount).text.toString()

        if (bookName.isEmpty() || author.isEmpty() || pagesText.isEmpty()) {
            Toast.makeText(this, "Заполните все поля", Toast.LENGTH_SHORT).show()
            return
        }

        val pages = try {
            pagesText.toInt()
        } catch (e: NumberFormatException) {
            Toast.makeText(this, "Введите корректное число страниц", Toast.LENGTH_SHORT).show()
            return
        }

        if (pages <= 0) {
            Toast.makeText(this, "Страниц должно быть больше 0", Toast.LENGTH_SHORT).show()
            return
        }

        val isFiction = findViewById<android.widget.CheckBox>(R.id.checkBox).isChecked
        val newBook = Book(bookName, author, pages, isFiction)
        bookList.add(newBook)
        saveBooks()

        Toast.makeText(this, "Книга добавлена!", Toast.LENGTH_SHORT).show()


        findViewById<EditText>(R.id.BookName).text.clear()
        findViewById<EditText>(R.id.author).text.clear()
        findViewById<EditText>(R.id.pagesCount).text.clear()
        findViewById<android.widget.CheckBox>(R.id.checkBox).isChecked = false
    }

    fun OpenLib(view: View) {
        startActivity(Intent(this, Library::class.java))
    }

    private fun loadBooks() {
        val json = sharedPreferences.getString("books", null)
        if (json != null) {
            val type = object : TypeToken<List<Book>>() {}.type
            val savedBooks = Gson().fromJson<List<Book>>(json, type)
            bookList.clear()
            bookList.addAll(savedBooks ?: emptyList())
        }
    }

    private fun saveBooks() {
        val json = Gson().toJson(bookList)
        sharedPreferences.edit().putString("books", json).apply()
    }
}