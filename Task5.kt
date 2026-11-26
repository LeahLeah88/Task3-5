class Box<T, U, V>(
    val first: T,
    val second: U,
    val third: V
) {
    fun sum(): Double {
        var result = 0.0

        if (first is Number) {
            result += first.toDouble()
        }

        if (second is Number) {
            result += second.toDouble()
        }

        if (third is Number) {
            result += third.toDouble()
        }

        return result
    }
}

fun main() {
    val box1 = Box<String, Int, Float>("Box 1", 10, 2.5f)
    val box2 = Box<String, Int, Float>("Box 2", 20, 3.5f)
    val box3 = Box<String, Int, Float>("Box 3", 30, 4.5f)

    val total = box1.sum() + box2.sum() + box3.sum()

    println("Сумма всех чисел: $total")
}
