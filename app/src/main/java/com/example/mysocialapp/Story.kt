package com.example.mysocialapp

/**
 * Data Class для хранения данных об "Истории".
 * @param username Имя пользователя.
 * @param avatarUrl Ссылка на аватар пользователя.
 * @param isAddButton Флаг, является ли это кнопкой "Добавить" (для плюсика).
 */
data class Story(
    val username: String,
    val avatarUrl: String,
    val isAddButton: Boolean = false
)