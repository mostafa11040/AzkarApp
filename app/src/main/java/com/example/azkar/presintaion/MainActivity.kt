package com.example.azkar.presintaion

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.azkar.R
import com.example.azkar.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var home: HomeFragment
    private lateinit var salah: Salah_Fragment


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        

        binding = ActivityMainBinding.inflate(layoutInflater)
        
        enableEdgeToEdge()
        setContentView(binding.root)
        home = HomeFragment()
        salah= Salah_Fragment()
        addlink(salah)
        binding.bottomAppBar.setOnItemSelectedListener { item ->
            when (item.itemId) {

                R.id.MorningAzkar -> {
                    addlink(home)
                    true
                }

                R.id.MoaqetElsalah -> {
                    addlink(salah)
                    true
                }

                else -> false
            }
        }
    }
/*        binding.btnAzkar.setOnClickListener {
            addlink(home)
        }
        binding.btnMwaed.setOnClickListener {
            addlink(salah)
        }*/


    private fun addlink(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}
