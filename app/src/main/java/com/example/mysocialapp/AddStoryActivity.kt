package com.example.mysocialapp

import android.app.Activity
import android.content.Intent
import android.net.Uri
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts

class AddStoryActivity : AppCompatActivity() {

    private lateinit var storyPreviewImageView: ImageView
    private lateinit var selectImageButton: Button
    private lateinit var publishStoryButton: Button

    private var selectedImageUri: Uri? = null

    private val pickImageLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val data: Intent? = result.data
            selectedImageUri = data?.data
            storyPreviewImageView.setImageURI(selectedImageUri)
            publishStoryButton.isEnabled = true
        } else {
            Toast.makeText(this, "Изображение не выбрано", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_story)

        storyPreviewImageView = findViewById(R.id.storyPreviewImageView)
        selectImageButton = findViewById(R.id.selectImageButton)
        publishStoryButton = findViewById(R.id.publishStoryButton)

        selectImageButton.setOnClickListener {
            openGallery()
        }

        // --- ИЗМЕНЕНИЕ: Обновляем слушатель кнопки "Опубликовать" ---
        publishStoryButton.setOnClickListener {
            if (selectedImageUri != null) {
                // Показываем сообщение
                Toast.makeText(this, "История опубликована!", Toast.LENGTH_SHORT).show()
                // Закрываем экран AddStoryActivity
                finish()
            } else {
                Toast.makeText(this, "Сначала выберите изображение", Toast.LENGTH_SHORT).show()
            }
        }
        // --- Конец изменения ---
    }

    private fun openGallery() {
        val intent = Intent(Intent.ACTION_PICK)
        intent.type = "image/*"
        pickImageLauncher.launch(intent)
    }
}