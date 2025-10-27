package com.example.mysocialapp

import android.content.Intent // УБЕДИСЬ, ЧТО ЭТОТ ИМПОРТ ЕСТЬ
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

/**
 * Адаптер для ГОРИЗОНТАЛЬНОГО RecyclerView "Историй".
 */
class StoryAdapter(private val storyList: List<Story>) : RecyclerView.Adapter<StoryAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val storyAvatar: ImageView = itemView.findViewById(R.id.storyAvatar)
        val storyUsername: TextView = itemView.findViewById(R.id.storyUsername)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.list_item_story, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val story = storyList[position]
        val context = holder.itemView.context

        holder.storyUsername.text = story.username

        if (story.isAddButton) {
            Glide.with(context)
                .load(R.drawable.ic_add_story)
                .circleCrop()
                .into(holder.storyAvatar)
        } else {
            Glide.with(context)
                .load(story.avatarUrl)
                .placeholder(R.drawable.ic_profile)
                .circleCrop()
                .into(holder.storyAvatar)
        }

        // --- ВОТ ЭТОТ БЛОК ДОЛЖЕН БЫТЬ ИМЕННО ТАКИМ ---
        holder.itemView.setOnClickListener {
            if (story.isAddButton) {
                // ЗАПУСКАЕМ AddStoryActivity
                val intent = Intent(context, AddStoryActivity::class.java)
                context.startActivity(intent)
            } else {
                // ДЛЯ ДРУГИХ ИСТОРИЙ ПОКА ОСТАВЛЯЕМ TOAST
                Toast.makeText(context, "Просмотр истории ${story.username}", Toast.LENGTH_SHORT).show()
            }
        }
        // --- КОНЕЦ ПРОВЕРКИ ---
    }

    override fun getItemCount(): Int {
        return storyList.size
    }
}