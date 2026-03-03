package com.example.azkar

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.azkar.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var home: HomeActivity
    private lateinit var salah: Salah_Fragment


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        

        binding = ActivityMainBinding.inflate(layoutInflater)
        
        enableEdgeToEdge()
        setContentView(binding.root)

        home = HomeActivity()
        salah= Salah_Fragment()
        binding.btnAzkar.setOnClickListener {
            addlink(home)
        }
        binding.btnMwaed.setOnClickListener {
            addlink(salah)
        }


    }

    private fun addlink(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}
