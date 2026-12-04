fun main() {
    val level = 1
    val label = when (level) {
        1 -> "Beginner"
        2, 3 -> "Intermediate"
        else -> "Advanced"
    }
    println(label)
}
main()