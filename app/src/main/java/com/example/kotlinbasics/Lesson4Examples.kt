// Bài 4: Coroutines và các khái niệm khác

import kotlinx.coroutines.*

// Khai báo hàm tạm ngưng (suspend function)
suspend fun getValue(): Double {
    delay(1000) // Giả lập công việc lâu dài
    return 42.0
}

// Gọi hàm tạm ngưng từ một hàm tạm ngưng khác
suspend fun processValue(): Double {
    val value = getValue()
    return value * 2
}

// Ví dụ về coroutines
fun coroutineExample() {
    println("Bắt đầu coroutine example...")
    
    // Chạy và chặn luồng hiện tại (runBlocking tạo một coroutine scope)
    runBlocking {
        // Chạy một hàm tạm ngưng
        val job: Job = launch {
            val output = getValue()
            println("Giá trị từ coroutine: $output")
        }
        
        // Chờ coroutine hoàn thành
        job.join()
        
        // Chạy hàm tạm ngưng trực tiếp
        val output = getValue()
        println("Giá trị từ runBlocking: $output")
        
        // Gọi hàm tạm ngưng khác
        val processedValue = processValue()
        println("Giá trị đã xử lý: $processedValue")
    }
    
    println("Kết thúc coroutine example")
}

// Phát hiện ngoại lệ (Exception handling)
fun exceptionExample() {
    println("\n=== Xử lý ngoại lệ ===")
    
    try {
        val number = "abc".toInt()
        println("Số: $number")
    } catch (exception: NumberFormatException) {
        println("Lỗi: Không thể chuyển đổi thành số - ${exception.message}")
    } catch (exception: Exception) {
        println("Lỗi khác: ${exception.message}")
    } finally {
        println("Khối finally luôn được thực thi")
    }
    
    // Ví dụ với chia cho 0
    try {
        val result = 10 / 0
        println("Kết quả: $result")
    } catch (e: ArithmeticException) {
        println("Lỗi chia cho 0: ${e.message}")
    }
}

// Lớp enum
enum class Direction {
    NORTH, SOUTH, WEST, EAST
}

// Enum với giá trị
enum class Planet(val mass: Double, val radius: Double) {
    MERCURY(3.303e+23, 2.4397e6),
    VENUS(4.869e+24, 6.0518e6),
    EARTH(5.976e+24, 6.37814e6),
    MARS(6.421e+23, 3.3972e6);
    
    fun surfaceGravity(): Double {
        val G = 6.67300E-11
        return G * mass / (radius * radius)
    }
}

// Kiểm tra các giá trị enum
fun enumExample() {
    println("\n=== Ví dụ về Enum ===")
    
    val direction = Direction.NORTH
    println("Hướng: $direction")
    
    when (direction) {
        Direction.NORTH -> println("Đi về phía Bắc")
        Direction.SOUTH -> println("Đi về phía Nam")
        Direction.WEST -> println("Đi về phía Tây")
        Direction.EAST -> println("Đi về phía Đông")
    }
    
    // Enum với phương thức
    val planet = Planet.EARTH
    println("Hành tinh: $planet")
    println("Trọng lực bề mặt: ${planet.surfaceGravity()}")
    
    // Lặp qua tất cả các giá trị enum
    println("\nTất cả các hướng:")
    for (dir in Direction.values()) {
        println("- $dir")
    }
}

// Đối tượng (Object)
object DataProviderManager {
    private val data = mutableListOf<String>()
    
    fun addData(item: String) {
        data.add(item)
    }
    
    fun getData(): List<String> {
        return data.toList()
    }
}

fun objectExample() {
    println("\n=== Ví dụ về Object ===")
    DataProviderManager.addData("Item 1")
    DataProviderManager.addData("Item 2")
    println("Dữ liệu: ${DataProviderManager.getData()}")
}

fun main() {
    // Chạy coroutine example
    coroutineExample()
    
    // Chạy exception example
    exceptionExample()
    
    // Chạy enum example
    enumExample()
    
    // Chạy object example
    objectExample()
}
