data class Person(val name: String)

fun main() {
    val user1 = Person("Om")
    val user2 = Person("Om") // New object created in a different memory location
    val user3 = user1        // Points to the exact same object as user1

    // 1. Structural Equality (==) -> Checks the content ("Om")
    println(user1 == user2)  // true  (both have name = "Om")
    println(user1 == user3)  // true  (both have name = "Om")

    // 2. Referential Equality (===) -> Checks the memory address
    println(user1 === user2) // false (two separate objects in memory)
    println(user1 === user3) // true  (both point to the exact same object)
}

main()