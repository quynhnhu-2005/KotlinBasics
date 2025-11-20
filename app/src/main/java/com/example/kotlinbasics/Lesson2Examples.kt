// Bài 2: Lớp trừu tượng và Danh sách

// Lớp trừu tượng
abstract class Dwelling() {
    abstract val buildingMaterial: String
    abstract fun floorArea(): Double
}

// Lớp mở để có thể kế thừa
open class RoundHut(val residents: Int) : Dwelling() {
    override val buildingMaterial = "Straw"
    override fun floorArea(): Double {
        return 10.0
    }
}

// Lớp con kế thừa từ lớp mẹ
class SquareCabin(residents: Int) : Dwelling() {
    override val buildingMaterial = "Wood"
    override fun floorArea(): Double {
        return 20.0
    }
}

// Lớp con kế thừa từ lớp mở
class RoundTower(residents: Int, val floors: Int = 2) : RoundHut(residents) {
    override fun floorArea(): Double {
        return super.floorArea() * floors
    }
}

// Ví dụ về Danh sách
fun listExamples() {
    // Danh sách chỉ đọc
    val numbers = listOf(1, 2, 3, 4, 5, 6)
    println("Kích thước danh sách: ${numbers.size}")
    println("Mục đầu tiên: ${numbers[0]}")
    // Lấy mục cuối cùng
    println("Mục cuối cùng: ${numbers[numbers.size - 1]}")
    
    // Danh sách có thể thay đổi
    val mutableNumbers = mutableListOf(1, 2, 3)
    mutableNumbers.add(4)
    mutableNumbers.remove(1)
    println("Danh sách sau khi thay đổi: $mutableNumbers")
    
    // Lặp qua danh sách
    for (number in numbers) {
        print("$number ")
    }
    println()
    
    // Lặp với chỉ số
    for (i in numbers.indices) {
        println("Vị trí $i: ${numbers[i]}")
    }
}

// Ví dụ về Tập hợp (Map)
fun mapExamples() {
    val peopleAges = mutableMapOf<String, Int>(
        "Fred" to 30,
        "Ann" to 23,
        "Barbara" to 42,
        "Joe" to 51
    )
    
    println("Tuổi của mọi người: $peopleAges")
    
    // Thêm phần tử
    peopleAges.put("Bob", 25)
    peopleAges["Alice"] = 29
    
    // Lọc các mục
    val filteredNames = peopleAges.filter { it.key.length < 4 }
    println("Tên ngắn hơn 4 ký tự: $filteredNames")
    
    // Các phép toán trên tập hợp
    val words = listOf("about", "acute", "balloon", "best", "brief", "class")
    val filteredWords = words.filter { it.startsWith("b", ignoreCase = true) }
        .shuffled() // Xáo trộn
        .take(2) // Lấy 2 phần tử đầu
        .sorted() // Sắp xếp
    println("Từ bắt đầu bằng 'b': $filteredWords")
}

// Hàm lambda
fun lambdaExamples() {
    val triple: (Int) -> Int = { a: Int -> a * 3 }
    println("Triple của 5: ${triple(5)}")
    
    // Lambda với danh sách
    val numbers = listOf(1, 2, 3, 4, 5)
    val doubled = numbers.map { it * 2 }
    println("Số gấp đôi: $doubled")
    
    val evens = numbers.filter { it % 2 == 0 }
    println("Số chẵn: $evens")
}

fun main() {
    println("=== Ví dụ về Lớp trừu tượng ===")
    val squareCabin = SquareCabin(6)
    println("Vật liệu: ${squareCabin.buildingMaterial}")
    println("Diện tích sàn: ${squareCabin.floorArea()}")
    
    val roundTower = RoundTower(4, 3)
    println("Vật liệu: ${roundTower.buildingMaterial}")
    println("Diện tích sàn: ${roundTower.floorArea()}")
    
    println("\n=== Ví dụ về Danh sách ===")
    listExamples()
    
    println("\n=== Ví dụ về Tập hợp ===")
    mapExamples()
    
    println("\n=== Ví dụ về Lambda ===")
    lambdaExamples()
}

