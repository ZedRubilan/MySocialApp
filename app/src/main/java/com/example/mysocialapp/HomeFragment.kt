package com.example.mysocialapp

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

// Реализуем интерфейс OnPostActionListener
class HomeFragment : Fragment(), OnPostActionListener {

    // --- View & Data ---
    private lateinit var storiesRecyclerView: RecyclerView
    private lateinit var storyAdapter: StoryAdapter
    private val storyList: MutableList<Story> by lazy { mutableListOf() }

    private lateinit var postsRecyclerView: RecyclerView
    private lateinit var postAdapter: PostAdapter
    private val postList: MutableList<Post> by lazy { mutableListOf() }


    // --- Лончер для EditPostActivity ---
    private val editPostLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val data: Intent? = result.data
            val newDescription = data?.getStringExtra("EXTRA_NEW_DESCRIPTION")
            val position = data?.getIntExtra("EXTRA_POST_POSITION", -1) ?: -1

            if (newDescription != null && position != -1 && position < postList.size) {
                postList[position].description = newDescription
                if (::postAdapter.isInitialized) { // Проверяем перед вызовом адаптера
                    postAdapter.notifyItemChanged(position)
                }
            }
        }
    }


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupStoriesRecyclerView(view)
        setupPostsRecyclerView(view) // Передаем this

        // Загрузка данных
        if (storyList.isEmpty()) { loadDummyStories() }
        if (postList.isEmpty()) { loadDummyPosts() }
    }

    private fun setupStoriesRecyclerView(view: View) {
        storiesRecyclerView = view.findViewById(R.id.storiesRecyclerView)
        storiesRecyclerView.setHasFixedSize(true)
        storiesRecyclerView.layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        // Инициализируем адаптер
        storyAdapter = StoryAdapter(storyList)
        storiesRecyclerView.adapter = storyAdapter
    }

    private fun setupPostsRecyclerView(view: View) {
        postsRecyclerView = view.findViewById(R.id.postsRecyclerView)
        postsRecyclerView.setHasFixedSize(true)
        postsRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        // Инициализируем адаптер, передаем 'this'
        postAdapter = PostAdapter(postList, this)
        postsRecyclerView.adapter = postAdapter

        // Добавляем разделитель
        val dividerDrawable = ContextCompat.getDrawable(requireContext(), R.drawable.divider)
        if (dividerDrawable != null && postsRecyclerView.itemDecorationCount == 0) {
            val itemDecoration = DividerItemDecoration(requireContext(), DividerItemDecoration.VERTICAL)
            itemDecoration.setDrawable(dividerDrawable)
            postsRecyclerView.addItemDecoration(itemDecoration)
        }
    }

    // --- Реализация интерфейса ---
    override fun onEditClick(position: Int, currentDescription: String) {
        val intent = Intent(requireContext(), EditPostActivity::class.java)
        intent.putExtra("EXTRA_CURRENT_DESCRIPTION", currentDescription)
        intent.putExtra("EXTRA_POST_POSITION", position)
        editPostLauncher.launch(intent)
    }

    // --- ПУБЛИЧНЫЙ МЕТОД ДЛЯ СТАТИСТИКИ ---
    /**
     * Возвращает текущее количество постов в списке.
     */
    fun getPostCount(): Int {
        // Просто возвращаем размер. Если список еще не инициализирован, обращение к .size его инициализирует (вернет 0).
        return postList.size
    }
    // --- КОНЕЦ ПУБЛИЧНОГО МЕТОДА ---


    fun addNewPost(imageUriString: String, description: String) {
        val prefs = requireActivity().getSharedPreferences(ProfileFragment.PREFS_NAME, Context.MODE_PRIVATE)
        val currentUsername = prefs.getString(ProfileFragment.KEY_USERNAME, "Вы") ?: "Вы"
        val userAvatarUrl = "https://picsum.photos/id/1005/100/100"
        val newPost = Post(currentUsername, userAvatarUrl, imageUriString, description, isLiked = false)

        postList.add(0, newPost)
        if (::postAdapter.isInitialized) { postAdapter.notifyItemInserted(0) }
        postsRecyclerView.scrollToPosition(0)
    }

    private fun loadDummyStories() {
        storyList.clear()
        storyList.add(Story("Ваша...", "", isAddButton = true))
        storyList.add(Story("android_dev", "https://picsum.photos/id/1011/100/100"))
        storyList.add(Story("tech_lover", "https://picsum.photos/id/1012/100/100"))
        storyList.add(Story("photo_guru", "https://picsum.photos/id/1025/100/100"))
        storyList.add(Story("kotlin_fan", "https://picsum.photos/id/1013/100/100"))
        storyList.add(Story("creative_user", "https://picsum.photos/id/1014/100/100"))
        storyList.add(Story("space_man", "https://picsum.photos/id/1015/100/100"))
        storyList.add(Story("travel_bug", "https://picsum.photos/id/1016/100/100"))
        if (::storyAdapter.isInitialized) { storyAdapter.notifyDataSetChanged() }
    }

    private fun loadDummyPosts() {
        postList.clear()
        postList.add(Post("android_dev", "https://picsum.photos/id/1011/100/100", "https://picsum.photos/id/1/600/600", "Потрясающий вид!", isLiked = false))
        postList.add(Post("tech_lover", "https://picsum.photos/id/1012/100/100", "https://picsum.photos/id/10/600/600", "Мое рабочее место.", isLiked = false))
        postList.add(Post("photo_guru", "https://picsum.photos/id/1025/100/100", "https://picsum.photos/id/22/600/600", "Люблю гулять здесь.", isLiked = false))
        postList.add(Post("kotlin_fan", "https://picsum.photos/id/1013/100/100", "https://picsum.photos/id/40/600/600", "Kotlin - это мощь! #coding #android", isLiked = false))
        if (::postAdapter.isInitialized) { postAdapter.notifyDataSetChanged() }
    }
}