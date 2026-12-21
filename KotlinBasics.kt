// Kotlin Basics on the JVM: data classes, null safety, and collections
data class Language(val name: String, val year: Int, val note: String? = null)

fun main() {
    val langs = listOf(
        Language("Java", 1995, "Foundation of the JVM"),
        Language("Kotlin", 2011, "Modern & null-safe"),
        Language("Scala", 2004)
    )
    langs.sortedBy { it.year }.forEach {
        println("${it.year}: ${it.name} - ${it.note ?: "JVM language"}")
    }
}
