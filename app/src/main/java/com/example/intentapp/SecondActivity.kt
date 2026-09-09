package com.example.intentapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.intentapp.databinding.ActivitySecondBinding

class SecondActivity : AppCompatActivity() {

    lateinit var binding: ActivitySecondBinding

    private var launcher = registerForActivityResult(activity_result_contract.StartActivityForResult()) { result ->
        //memeriksa kode dari result
        if (result.resultCode == Activity.RESULT_OK) {
            //ambil data dari intent
            val data = result.data

            //dapatkan alamat
            val name = data?.getStringExtra(MainActivity.EXTRA_NAME)
            val address = data?.getStringExtra(MainActivity.EXTRA_ADDRESS)

            binding.txtName.text = "$name beralamat di $address"
        }
    }

    companion object {
        const val EXTRA_ADDRESS = "extra_address"
    }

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

            btnToFillAddress.setOnClickListener {
                val intent = Intent(this@SecondActivity, ThirdActivity::class.java)
                    .putExtra(MainActivity.EXTRA_NAME, name)

                //gunakan launcher untuk open new activity + menerima respom ketika di finish
                launcher.launch(intent)
            }
        }
    }
}