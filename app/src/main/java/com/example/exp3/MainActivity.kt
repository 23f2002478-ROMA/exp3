package com.example.exp3

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.appbar.MaterialToolbar

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toolbar = findViewById<MaterialToolbar>(R.id.topAppBar)

        // Load default fragment
        if (savedInstanceState == null) {
            loadFragment(FragmentOne())
        }

        toolbar.setOnMenuItemClickListener { item ->
            when (item.itemId) {

                R.id.menu_fragment_one -> {
                    loadFragment(FragmentOne())
                    true
                }

                R.id.menu_fragment_two -> {
                    loadFragment(FragmentTwo())
                    true
                }

                R.id.menu_third_activity -> {
                    startActivity(Intent(this, ThirdActivity::class.java))
                    true
                }

                else -> false
            }
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}