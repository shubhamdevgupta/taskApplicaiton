import androidx.lifecycle.*
import com.example.testapplicaiotn.Post
import com.example.testapplicaiotn.PostRepository
import kotlinx.coroutines.launch

class PostViewModel(private val repository: PostRepository) : ViewModel() {
    private val _posts = MutableLiveData<List<Post>>()
    val posts: LiveData<List<Post>> get() = _posts

    private var currentPage = 1
    private val pageSize = 10

    fun loadNextPage() {
        viewModelScope.launch {
            val newPosts = repository.getPostsByPage(currentPage, pageSize)
            val updatedList = (_posts.value ?: emptyList()) + newPosts
            _posts.value = updatedList
            currentPage++
        }
    }
}
