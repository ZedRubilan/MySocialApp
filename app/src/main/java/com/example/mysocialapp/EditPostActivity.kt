package com.example.mysocialapp

import android.app.Activity
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class EditPostActivity : AppCompatActivity() {

    // --- View ---
    private lateinit var editDescriptionEditText: EditText
    private lateinit var savePostButton: Button

    // --- Данные ---
    private var postPosition: Int = -1 // Позиция поста, которую мы получили

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_post)

        // --- Находим View ---
        editDescriptionEditText = findViewById(R.id.editDescriptionEditText)
        savePostButton = findViewById(R.id.savePostButton)

        // --- Получаем данные из Intent (от PostAdapter через HomeFragment) ---
        val currentDescription = intent.getStringExtra("EXTRA_CURRENT_DESCRIPTION")
        postPosition = intent.getIntExtra("EXTRA_POST_POSITION", -1) // Сохраняем позицию

        // --- Отображаем текущее описание в EditText ---
        editDescriptionEditText.setText(currentDescription)

        // --- Слушатель кнопки "Сохранить" ---
        savePostButton.setOnClickListener {
            saveAndReturnData() // Вызываем функцию сохранения
        }
    }

    /**
     * Сохраняет данные и возвращает их обратно (в HomeFragment через ActivityResultLauncher)
     */
    private fun saveAndReturnData() {
        // 1. Получаем НОВЫЙ текст из EditText
        val newDescription = editDescriptionEditText.text.toString().trim()

        // Проверяем, что позиция поста корректна
        if (postPosition == -1) {
            Toast.makeText(this, "Ошибка: Не удалось определить пост", Toast.LENGTH_SHORT).show()
            finish() // Просто закрываем, если что-то пошло не так
            return
        }

        // 2. Создаем Intent для результата
        val resultIntent = Intent()

        // 3. Кладем НОВОЕ описание и ОРИГИНАЛЬНУЮ позицию
        resultIntent.putExtra("EXTRA_NEW_DESCRIPTION", newDescription)
        resultIntent.putExtra("EXTRA_POST_POSITION", postPosition)

        // 4. Устанавливаем результат OK и передаем Intent
        setResult(Activity.RESULT_OK, resultIntent)

        // 5. Закрываем экран
        finish()
    }
}