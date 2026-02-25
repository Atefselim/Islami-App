package com.example.islami.home

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.example.islami.R
import com.example.islami.databinding.ActivityHomeBinding
import com.example.islami.fragments.HadethFragment
import com.example.islami.fragments.QuranFragment
import com.example.islami.fragments.RadioFragment
import com.example.islami.fragments.TasbeehFragment

class HomeActivity : AppCompatActivity() {
    lateinit var binding: ActivityHomeBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.islamicBottomNavView.setOnItemSelectedListener { menuItem->
            if (menuItem.itemId == R.id.navigation_quran){
                ShowFragment(QuranFragment())
            }
            else if(menuItem.itemId == R.id.navigation_hadeth){
                ShowFragment(HadethFragment())
            }
            else if(menuItem.itemId == R.id.navigation_tasbeeh){
                ShowFragment(TasbeehFragment())
            }
            else if(menuItem.itemId == R.id.navigation_radio){
                ShowFragment(RadioFragment())
            }
            else{
                ShowFragment(QuranFragment())
            }

            return@setOnItemSelectedListener true

            }
        binding.islamicBottomNavView.selectedItemId = R.id.navigation_quran // default fragment
    }
    private fun ShowFragment(fragment: Fragment){
        supportFragmentManager.beginTransaction()
            .replace(R.id.islamic_container_fragment,fragment)
            .commit()
    }
}