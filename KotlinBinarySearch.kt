// Binary Search in Kotlin
fun binarySearch(arr: IntArray, target: Int): Int {
    var low = 0
    var high = arr.lastIndex
    while (low <= high) {
        val mid = low + (high - low) / 2
        when {
            arr[mid] == target -> return mid
            arr[mid] < target -> low = mid + 1
            else -> high = mid - 1
        }
    }
    return -1
}

fun main() {
    val nums = intArrayOf(5, 12, 23, 34, 45, 67, 89)
    val target = 45
    println("Array: ${nums.joinToString()}")
    println("Index of $target: ${binarySearch(nums, target)}")
}
