// Quick Sort in Kotlin
fun quickSort(list: List<Int>): List<Int> {
    if (list.size <= 1) return list
    val pivot = list[list.size / 2]
    val less = list.filter { it < pivot }
    val equal = list.filter { it == pivot }
    val greater = list.filter { it > pivot }
    return quickSort(less) + equal + quickSort(greater)
}

fun main() {
    val data = listOf(38, 27, 43, 3, 9, 82, 10)
    println("Original: $data")
    println("Sorted:   ${quickSort(data)}")
}
