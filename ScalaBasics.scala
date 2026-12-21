// Scala 3 Basics on the JVM: case classes, pattern matching, and collections
case class Language(name: String, year: Int)

@main def runScalaBasics(): Unit =
  val langs = List(Language("Java", 1995), Language("Scala", 2004), Language("Kotlin", 2011))
  langs.foreach {
    case Language(name, year) if year >= 2000 => println(s"$name ($year) - modern JVM era")
    case Language(name, year)                 => println(s"$name ($year) - classic JVM era")
  }
