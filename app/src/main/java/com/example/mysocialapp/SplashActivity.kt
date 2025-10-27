package com.example.mysocialapp

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity

/**
 * Это Splash Screen (Загрузочный экран).
 * Он показывается первым при запуске.
 */
class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash) // Используем наш макет с логотипом

        // Время, которое Splash Screen будет на экране (в миллисекундах)
        val splashTimeOut: Long = 2000 // 2000 мс = 2 секунды

        // Используем Handler, чтобы выполнить код с задержкой
        Handler(Looper.getMainLooper()).postDelayed({

            // 1. Создаем Intent для перехода на MainActivity
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)

            // 2. Закрываем SplashActivity, чтобы пользователь не мог на него вернуться
            finish()

        }, splashTimeOut)
    }
}