fun main() {
    // Chương trình main() nhỏ nhất để in văn bản
    println("Hello, world!")
    
    // In một dòng văn bản
    println("This is the text to print!")
    
    // Nhận xét trong cùng dòng
    // This is a comment line.
    // This is another comment.
    
    // Biến - Assign once, cannot change
    val age = "5"
    val name = "Rover"
    
    // Assign and change as needed
    var roll = 6
    var rolledValue: Int = 4
    
    // In biến có các mẫu chuỗi
    println("You are already ${age}!")
    println("You are already ${age} days old, ${name}!")
    
    // Loại dữ liệu
    val intValue: Int = 42
    val stringValue: String = "Hello"
    val rangeValue: IntRange = 1..6
    val booleanValue: Boolean = true
    
    println("Int: $intValue, String: $stringValue, Range: $rangeValue, Boolean: $booleanValue")
    
    // Toán tử cơ bản
    val a = 10
    val b = 3
    println("$a * $b = ${a * b}") // multiplication
    println("$a / $b = ${a / b}") // division
    println("$a + $b = ${a + b}") // addition
    println("$a - $b = ${a - b}") // subtraction
    
    // Toán tử logic
    println("$a > $b: ${a > b}")   // greater than
    println("$a < $b: ${a < b}")   // less than
    println("$a == $b: ${a == b}") // equal
    println("$a >= $b: ${a >= b}") // greater or equal
    println("$a <= $b: ${a <= b}") // less or equal
    println("$a != $b: ${a != b}") // not equal
    
    // Tạo số ngẫu nhiên
    val diceRange = 1..6
    val randomNumber = diceRange.random()
    println("Số ngẫu nhiên: $randomNumber")
    
    // Gọi hàm
    printHello()
    printBorder("=", 23)
    
    // Hàm với tham số
    printBorder("*", 10)
    
    // Hàm trả về giá trị
    val diceRoll = roll()
    println("Bạn đã gieo được: $diceRoll")
    
    // Kiểm soát luồng với if/else
    val num = 4
    if (num > 4) {
        println("The variable is greater than 4")
    } else if (num == 4) {
        println("The variable is equal to 4")
    } else {
        println("The variable is less than 4")
    }
    
    // Kiểm soát luồng với when
    val rollResult = roll()
    val luckyNumber = 6
    when (rollResult) {
        luckyNumber -> println("You won!")
        1 -> println("So sorry! You rolled a 1. Try again!")
        2 -> println("Sadly, you rolled a 2. Try again!")
        3 -> println("Unfortunately, you rolled a 3. Try again!")
        4 -> println("No luck! You rolled a 4. Try again!")
        5 -> println("Don't cry! You rolled a 5. Try again!")
        6 -> println("Apologies! you rolled a 6. Try again!")
    }
    
    // Chỉ định kết quả của câu lệnh when cho một biến
    val drawableResource = when (diceRoll) {
        1 -> "dice_1"
        2 -> "dice_2"
        3 -> "dice_3"
        4 -> "dice_4"
        5 -> "dice_5"
        else -> "dice_6"
    }
    println("Drawable resource: $drawableResource")
    
    // Lặp lại với repeat()
    printBorder()
    
    // Lồng ghép vòng lặp repeat()
    printCakeBottom(age = 5, layers = 3)
    
    // Lớp đơn giản có thuộc tính và phương thức
    val simpleDice = SimpleDice()
    simpleDice.roll()
    
    // Lớp có thông số và tạo thực thể
    val myFirstDice = Dice(6)
    println("Xúc xắc có ${myFirstDice.numSides} mặt")
    val rollValue = myFirstDice.roll()
    println("Kết quả gieo xúc xắc: $rollValue")
}

// Hàm không có đối số
fun printHello() {
    println("Hello Kotlin")
}

// Hàm có đối số
fun printBorder(border: String, timesToRepeat: Int) {
    repeat(timesToRepeat) {
        print(border)
    }
    println()
}

// Hàm trả về một giá trị
fun roll(): Int {
    val randomNumber = (1..6).random()
    return randomNumber
}

// Hàm printBorder không tham số
fun printBorder() {
    repeat(23) {
        print("=")
    }
    println()
}

// Lớp đơn giản có thuộc tính và phương thức
class SimpleDice {
    var sides = 6

    fun roll() {
        val randomNumber = (1..6).random()
        println(randomNumber)
    }
}

// Lớp có thông số
class Dice(val numSides: Int) {
    fun roll(): Int {
        val randomNumber = (1..numSides).random()
        return randomNumber
    }
}

// Lồng ghép vòng lặp repeat()
fun printCakeBottom(age: Int, layers: Int) {
    repeat(layers) {
        repeat(age + 2) {
            print("@")
        }
        println()
    }
}

