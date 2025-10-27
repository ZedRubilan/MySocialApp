package com.example.mysocialapp

import android.app.Activity
import android.content.Intent
import android.net.Uri
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts

class AddPostActivity : AppCompatActivity() {

    private lateinit var postPreviewImageView: ImageView
    private lateinit var selectImageButton: Button
    private lateinit var descriptionEditText: EditText
    private lateinit var publishPostButton: Button

    private var selectedImageUri: Uri? = null

    private val pickImageLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val data: Intent? = result.data
            selectedImageUri = data?.data
            postPreviewImageView.setImageURI(selectedImageUri)
            publishPostButton.isEnabled = selectedImageUri != null
        } else {
            Toast.makeText(this, "Изображение не выбрано", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_post)

        postPreviewImageView = findViewById(R.id.postPreviewImageView)
        selectImageButton = findViewById(R.id.selectImageButton)
        descriptionEditText = findViewById(R.id.descriptionEditText)
        publishPostButton = findViewById(R.id.publishPostButton)

        selectImageButton.setOnClickListener { openGallery() }
        publishPostButton.setOnClickListener { publishPost() }
    }

    private fun openGallery() {
        val intent = Intent(Intent.ACTION_PICK)
        intent.type = "image/*"
        pickImageLauncher.launch(intent)
    }

    /**
     * "Публикует" пост (ОТПРАВЛЯЕТ ДАННЫЕ ОБРАТНО)
     */
    private fun publishPost() {
        val description = descriptionEditText.text.toString().trim()

        if (selectedImageUri == null) {
            Toast.makeText(this, "Сначала выберите изображение", Toast.LENGTH_SHORT).show()
            return
        }

        // --- КОД ДЛЯ ОТПРАВКИ РЕЗУЛЬТАТА ---
        val resultIntent = Intent()
        resultIntent.putExtra("EXTRA_IMAGE_URI", selectedImageUri.toString()) // URI картинки
        resultIntent.putExtra("EXTRA_DESCRIPTION", description) // Описание
        setResult(Activity.RESULT_OK, resultIntent) // Устанавливаем результат OK
        // --- КОНЕЦ КОДА ОТПРАВКИ ---

        Toast.makeText(this, "Пост опубликован!", Toast.LENGTH_SHORT).show()
        finish() // Закрываем экран
    }
}