package com.example.mysocialapp

import android.app.Activity
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText

class EditProfileActivity : AppCompatActivity() {

    private lateinit var editUsername: EditText
    private lateinit var editBio: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_profile)

        editUsername = findViewById(R.id.editUsername)
        editBio = findViewById(R.id.editBio)
        val saveButton: Button = findViewById(R.id.saveButton)

        val receivedName = intent.getStringExtra("EXTRA_USERNAME")
        val receivedBio = intent.getStringExtra("EXTRA_BIO")

        editUsername.setText(receivedName)
        editBio.setText(receivedBio)

        saveButton.setOnClickListener {
            // ВЫЗЫВАЕМ ФУНКЦИЮ СОХРАНЕНИЯ
            saveAndReturnData()
        }
    }

    private fun saveAndReturnData() {
        // 1. Получаем НОВЫЙ текст из полей ввода
        val newUsername = editUsername.text.toString()
        val newBio = editBio.text.toString()

        // 2. Создаем новый Intent (он будет нести данные обратно)
        val resultIntent = Intent()

        // 3. Кладем в него новые данные
        resultIntent.putExtra("EXTRA_USERNAME", newUsername)
        resultIntent.putExtra("EXTRA_BIO", newBio)

        // 4. Устанавливаем результат OK и прикрепляем Intent с данными
        setResult(Activity.RESULT_OK, resultIntent)

        // 5. Закрываем Activity (как и раньше)
        finish()
    }
}