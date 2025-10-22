package com.example.pr21

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import android.content.Intent
import android.content.SharedPreferences
import android.view.View
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.ListView
import android.widget.Toast
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class Library : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_library)

        val listView = findViewById<ListView>(R.id.ListView)
        val sharedPreferences = getSharedPreferences("user_prefs", MODE_PRIVATE)
        val json = sharedPreferences.getString("books",null)

        if (json !=null)
        {
            val type = object : TypeToken<List<Book>>(){}.type
            val savedBooks = Gson().fromJson<List<Book>>(json, type)
            val adapter = ArrayAdapter(this,android.R.layout.simple_list_item_1,savedBooks.map { "Название: "+it.title+ " | Вымисел: " + it.isFiction +" | Страниц: "+ it.pageCount})
            listView.adapter = adapter
        }
        else{
            listView.adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, emptyList<String>())
        }
    }

    fun GoAdd(view: View) {
        val intent = Intent(this, main::class.java)
        startActivity(intent)
        finish()
    }
}
