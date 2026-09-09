package com.example.intentapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.intentapp.databinding.ActivitySecondBinding

class SecondActivity : AppCompatActivity() {

    lateinit var binding: ActivitySecondBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        //inisialisasi binding
        binding = ActivitySecondBinding.inflate(layoutInflater)

        //set ui
        setContentView(binding.root)

        //terima intent dari main activity
        val name = intent.getStringExtra(MainActivity.EXTRA_NAME)

        with(binding){
            //update text berdasarkan intent yang diterima
            txtName.text = name
        }
    }
}