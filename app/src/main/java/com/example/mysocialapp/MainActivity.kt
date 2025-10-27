package com.example.mysocialapp

import android.app.Activity
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.widget.Toolbar
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    // --- Лончер для AddPostActivity ---
    private val addPostLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val data: Intent? = result.data
            val imageUriString = data?.getStringExtra("EXTRA_IMAGE_URI")
            val description = data?.getStringExtra("EXTRA_DESCRIPTION")

            if (imageUriString != null && description != null) {
                // Находим HomeFragment и вызываем его метод
                val homeFragment = supportFragmentManager.findFragmentById(R.id.fragment_container) as? HomeFragment
                homeFragment?.addNewPost(imageUriString, description)
            }
        }
    } // <-- Закрывающая скобка


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)

        val bottomNavigation: BottomNavigationView = findViewById(R.id.bottom_navigation)
        bottomNavigation.setOnItemSelectedListener { item ->
            var selectedFragment: Fragment? = null
            when (item.itemId) {
                R.id.navigation_home -> {
                    selectedFragment = HomeFragment()
                    supportActionBar?.title = "MySocialApp"
                }
                R.id.navigation_profile -> {
                    selectedFragment = ProfileFragment()
                    supportActionBar?.title = "Профиль"
                }
            }
            if (selectedFragment != null) {
                loadFragment(selectedFragment)
            }
            true // Нужно возвращать true из слушателя
        }

        // Загружаем HomeFragment по умолчанию
        if (savedInstanceState == null) {
            bottomNavigation.selectedItemId = R.id.navigation_home // Вызываем слушатель
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true // Нужно возвращать true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        // Используем when как выражение
        return when (item.itemId) {
            R.id.action_add_post -> {
                val intent = Intent(this, AddPostActivity::class.java)
                addPostLauncher.launch(intent) // Запускаем через лончер
                true // Обработано
            }
            R.id.action_stats -> {
                showPostCount() // Вызываем функцию статистики
                true // Обработано
            }
            else -> super.onOptionsItemSelected(item) // Передаем дальше
        }
    }

    /**
     * Показывает количество постов.
     */
    private fun showPostCount() {
        val homeFragment = supportFragmentManager.findFragmentById(R.id.fragment_container) as? HomeFragment
        // --- Вызываем getPostCount() ---
        val postCount = homeFragment?.getPostCount() ?: 0
        Toast.makeText(this, "Всего постов в ленте: $postCount", Toast.LENGTH_LONG).show()
    }
}