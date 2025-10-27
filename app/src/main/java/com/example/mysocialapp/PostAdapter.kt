package com.example.mysocialapp

import android.content.Context
import android.graphics.Typeface
import android.text.SpannableString
import android.text.Spanned
import android.text.style.StyleSpan
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
// УБИРАЕМ ненужные импорты лончера отсюда
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

// --- ИНТЕРФЕЙС ДОЛЖЕН БЫТЬ ЗДЕСЬ, ВНЕ КЛАССА ---
interface OnPostActionListener {
    fun onEditClick(position: Int, currentDescription: String)
}
// --- КОНЕЦ ИНТЕРФЕЙСА ---

// Адаптер принимает внешний интерфейс
class PostAdapter(
    private val postList: MutableList<Post>,
    private val listener: OnPostActionListener // Тип OnPostActionListener
) : RecyclerView.Adapter<PostAdapter.ViewHolder>() {

    // Лончер УБРАН отсюда

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        // ... (поля ViewHolder без изменений) ...
        val userAvatar: ImageView = itemView.findViewById(R.id.postUserAvatar)
        val usernameHeader: TextView = itemView.findViewById(R.id.postUsernameHeader)
        val deletePostButton: ImageView = itemView.findViewById(R.id.deletePostButton)
        val editPostButton: ImageView = itemView.findViewById(R.id.editPostButton)
        val postImageView: ImageView = itemView.findViewById(R.id.postImageView)
        val likeButton: ImageView = itemView.findViewById(R.id.likeButton)
        val commentButton: ImageView = itemView.findViewById(R.id.commentButton)
        val description: TextView = itemView.findViewById(R.id.postDescription)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.list_item_post, parent, false)
        // Инициализация лончера УБРАНА отсюда
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val currentPosition = holder.absoluteAdapterPosition
        if (currentPosition == RecyclerView.NO_POSITION) { return }
        val post = postList[currentPosition]
        val context = holder.itemView.context

        // ... (Шапка, Картинка, Описание, Лайк, Комментарий - без изменений) ...
        holder.usernameHeader.text = post.username
        Glide.with(context).load(post.userAvatarUrl).placeholder(R.drawable.ic_profile).circleCrop().into(holder.userAvatar)
        Glide.with(context).load(post.imageUrl).placeholder(R.drawable.ic_launcher_background).into(holder.postImageView)
        val fullDescriptionText = "${post.username}: ${post.description}"
        val spannableDescription = SpannableString(fullDescriptionText)
        val usernameLength = post.username.length
        spannableDescription.setSpan(StyleSpan(Typeface.BOLD), 0, usernameLength, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
        holder.description.text = spannableDescription
        if (post.isLiked) { holder.likeButton.setImageResource(R.drawable.ic_like_filled) } else { holder.likeButton.setImageResource(R.drawable.ic_like) }
        holder.likeButton.setOnClickListener { /* ... */ }
        holder.commentButton.setOnClickListener { /* ... */ }


        // --- Логика админских кнопок ---
        val isAdmin = checkIsAdmin(context)
        holder.deletePostButton.visibility = if (isAdmin) View.VISIBLE else View.GONE
        holder.editPostButton.visibility = if (isAdmin) View.VISIBLE else View.GONE

        holder.deletePostButton.setOnClickListener {
            val positionToDelete = holder.absoluteAdapterPosition
            if (positionToDelete != RecyclerView.NO_POSITION) {
                postList.removeAt(positionToDelete)
                notifyItemRemoved(positionToDelete)
                Toast.makeText(context, "Пост удален (временно)", Toast.LENGTH_SHORT).show()
            }
        }

        // Слушатель кнопки редактирования вызывает listener
        holder.editPostButton.setOnClickListener {
            val positionToEdit = holder.absoluteAdapterPosition
            if (positionToEdit != RecyclerView.NO_POSITION) {
                listener.onEditClick(positionToEdit, postList[positionToEdit].description)
            }
        }
        // --- Конец логики админских кнопок ---
    }

    override fun getItemCount(): Int { return postList.size }
    private fun checkIsAdmin(context: Context): Boolean { /* ... */ return context.getSharedPreferences(ProfileFragment.PREFS_NAME, Context.MODE_PRIVATE).getString(ProfileFragment.KEY_USERNAME, "") == "admin"}
}