// Bài 3: Các khái niệm nâng cao

// Thuộc tính dự phòng (backing property)
class GameViewModel {
    private var _currentScrambledWord = "test"
    val currentScrambledWord: String
        get() = _currentScrambledWord
    
    fun updateWord(newWord: String) {
        _currentScrambledWord = newWord
    }
}

// Lệnh gọi an toàn (safe call)
fun safeCallExample(extras: Map<String, String>?) {
    val letterId = extras?.get("letter")?.toString()
    println("Letter ID: $letterId")
}

// Đối tượng companion
class DetailActivity {
    companion object {
        const val LETTER = "letter"
        const val EXTRA_MESSAGE = "extra_message"
    }
    
    fun getLetterConstant(): String {
        return LETTER
    }
}

// Khởi tạo trễ (lateinit)
class LateInitExample {
    private var wordsList: MutableList<String> = mutableListOf() // Có giá trị khi khởi tạo
    private lateinit var currentWord: String // Cần được gán sau khi khởi tạo
    
    fun initializeWord(word: String) {
        currentWord = word
    }
    
    fun getCurrentWord(): String {
        return if (::currentWord.isInitialized) {
            currentWord
        } else {
            "Chưa được khởi tạo"
        }
    }
}

// Toán tử Elvis
fun elvisOperatorExample() {
    var quantity: Int? = null
    val result1 = quantity ?: 0
    println("Khi quantity là null: $result1")
    
    quantity = 4
    val result2 = quantity ?: 0
    println("Khi quantity là 4: $result2")
}

// Hàm phạm vi: let
fun letExample(arguments: Map<String, String>?) {
    var letterId: String? = null
    arguments?.let {
        letterId = it["letter"]?.toString()
        println("Letter ID từ let: $letterId")
    }
}

// Hàm phạm vi: apply
class Binding {
    var flavorFragment: String? = null
    var text: String = ""
}

fun applyExample() {
    val binding = Binding()
    binding.apply {
        flavorFragment = "ExampleFragment"
        text = "Hello from apply"
    }
    println("Binding: ${binding.flavorFragment}, ${binding.text}")
}

fun main() {
    println("=== Thuộc tính dự phòng ===")
    val viewModel = GameViewModel()
    println("Từ hiện tại: ${viewModel.currentScrambledWord}")
    viewModel.updateWord("scrambled")
    println("Từ sau khi cập nhật: ${viewModel.currentScrambledWord}")
    
    println("\n=== Lệnh gọi an toàn ===")
    safeCallExample(mapOf("letter" to "A"))
    safeCallExample(null)
    
    println("\n=== Đối tượng companion ===")
    println("Hằng số LETTER: ${DetailActivity.LETTER}")
    val activity = DetailActivity()
    println("Từ instance: ${activity.getLetterConstant()}")
    
    println("\n=== Khởi tạo trễ ===")
    val lateInit = LateInitExample()
    println("Từ trước khi khởi tạo: ${lateInit.getCurrentWord()}")
    lateInit.initializeWord("Hello")
    println("Từ sau khi khởi tạo: ${lateInit.getCurrentWord()}")
    
    println("\n=== Toán tử Elvis ===")
    elvisOperatorExample()
    
    println("\n=== Hàm let ===")
    letExample(mapOf("letter" to "B"))
    letExample(null)
    
    println("\n=== Hàm apply ===")
    applyExample()
}

