package com.example.mysocialapp

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
// Убрали неиспользуемый import ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import de.hdodenhof.circleimageview.CircleImageView

class ProfileFragment : Fragment() {

    // --- View ---
    private lateinit var profileImageView: CircleImageView
    private lateinit var usernameTextView: TextView
    private lateinit var bioTextView: TextView
    private lateinit var editProfileButton: Button
    private lateinit var deleteUserButton: Button

    // --- Константы ---
    companion object {
        const val PREFS_NAME = "MyProfilePrefs"
        const val KEY_USERNAME = "username"
        const val KEY_BIO = "bio"
    }

    // --- Лончер для EditProfileActivity (Правильная структура) ---
    private val editProfileLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result -> // 'result' - это правильный параметр
        if (result.resultCode == Activity.RESULT_OK) { // Используем result.resultCode
            val data: Intent? = result.data
            val newName = data?.getStringExtra("EXTRA_USERNAME")
            val newBio = data?.getStringExtra("EXTRA_BIO")

            newName?.let {
                usernameTextView.text = it
                saveData(it, bioTextView.text.toString())
            }
            newBio?.let {
                bioTextView.text = it
                saveData(usernameTextView.text.toString(), it)
            }
            updateAdminButtonVisibility()
        }
    }

    // --- onCreateView (Правильная сигнатура) ---
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? { // Возвращаемый тип View?
        // Правильно "раздуваем" макет
        return inflater.inflate(R.layout.fragment_profile, container, false)
    }
    // --- Конец onCreateView ---

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Находим View
        profileImageView = view.findViewById(R.id.profileImageView)
        usernameTextView = view.findViewById(R.id.usernameTextView)
        bioTextView = view.findViewById(R.id.bioTextView)
        editProfileButton = view.findViewById(R.id.editProfileButton)
        deleteUserButton = view.findViewById(R.id.deleteUserButton)

        loadData() // Загружаем данные и обновляем кнопку админа

        // Слушатели кнопок
        editProfileButton.setOnClickListener {
            val currentName = usernameTextView.text.toString()
            val currentBio = bioTextView.text.toString()
            val intent = Intent(requireContext(), EditProfileActivity::class.java)
            intent.putExtra("EXTRA_USERNAME", currentName)
            intent.putExtra("EXTRA_BIO", currentBio)
            editProfileLauncher.launch(intent)
        }

        deleteUserButton.setOnClickListener {
            showDeleteConfirmationDialog()
        }
    }

    // Диалог подтверждения удаления
    private fun showDeleteConfirmationDialog() {
        AlertDialog.Builder(requireContext())
            .setTitle("Удалить пользователя?")
            .setMessage("Вы уверены, что хотите очистить данные этого профиля? Это действие нельзя будет отменить.")
            .setPositiveButton("Удалить") { _, _ -> // Используем _ для неиспользуемых параметров
                deleteUserData()
            }
            .setNegativeButton("Отмена", null)
            .setIcon(android.R.drawable.ic_dialog_alert)
            .show()
    }

    // Очистка данных пользователя
    private fun deleteUserData() {
        val prefs = requireActivity().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().apply { // Используем apply для краткости
            remove(KEY_USERNAME)
            remove(KEY_BIO)
            apply() // Сохраняем изменения
        }

        // Обновляем UI
        usernameTextView.text = getString(R.string.default_username) // Используем строки из ресурсов (лучше)
        bioTextView.text = getString(R.string.default_bio) // Используем строки из ресурсов (лучше)
        profileImageView.setImageResource(R.drawable.ic_profile) // Сбрасываем аватар

        Toast.makeText(requireContext(), "Данные пользователя удалены", Toast.LENGTH_SHORT).show()
        updateAdminButtonVisibility() // Скрываем кнопку, так как имя сброшено
    }

    // Обновление видимости кнопки админа
    private fun updateAdminButtonVisibility() {
        deleteUserButton.visibility = if (checkIsAdmin(requireContext())) View.VISIBLE else View.GONE
    }

    // Проверка, является ли пользователь админом
    private fun checkIsAdmin(context: Context): Boolean {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getString(KEY_USERNAME, "") == "admin"
    }

    // Загрузка данных
    private fun loadData() {
        val prefs = requireActivity().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        // Используем строки по умолчанию из ресурсов
        usernameTextView.text = prefs.getString(KEY_USERNAME, getString(R.string.default_username))
        bioTextView.text = prefs.getString(KEY_BIO, getString(R.string.default_bio))
        // TODO: Загрузка URI аватара и отображение через Glide
        profileImageView.setImageResource(R.drawable.ic_profile) // Пока заглушка

        updateAdminButtonVisibility() // Обновляем кнопку после загрузки
    }

    // Сохранение данных (Правильный синтаксис)
    private fun saveData(name: String, bio: String) { // Убран лишний return type
        val prefs = requireActivity().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().apply { // Используем apply для краткости
            putString(KEY_USERNAME, name)
            putString(KEY_BIO, bio)
            apply() // Сохраняем изменения
        }
    }

    // --- Добавляем строки по умолчанию в ресурсы ---
    // В файле res/values/strings.xml добавь:
    // <string name="default_username">Имя пользователя</string>
    // <string name="default_bio">Расскажите о себе...</string>
}