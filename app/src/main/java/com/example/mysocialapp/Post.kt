package com.example.mysocialapp

/**
 * Data Class для хранения данных о посте.
 * @param username Имя пользователя.
 * @param userAvatarUrl Ссылка на аватар пользователя.
 * @param imageUrl URL картинки поста.
 * @param description Текст-описание под постом.
 * @param isLiked Состояние "лайка".
 */
data class Post(
    val username: String,
    val userAvatarUrl: String,
    val imageUrl: String,
    // ИЗМЕНЕНИЕ: Меняем 'val' на 'var', чтобы описание можно было редактировать
    var description: String,
    var isLiked: Boolean = false
)