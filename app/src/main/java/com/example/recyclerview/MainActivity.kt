package com.example.recyclerview

import UserAdapter
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.recyclerview.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private lateinit var adapter: UserAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding= ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val userList = listOf(
            User(R.drawable.ronaldo, "GOATANALDO","I am the real GOAT", "07"),
            User(R.drawable.messi, "Lioner Andreas Messi","Que mera Bobo", "10")
        )
        adapter = UserAdapter(userList)

        binding.recView.layoutManager = LinearLayoutManager(this)
        binding.recView.adapter =adapter
    }
}