// Groovy Basics on the JVM: closures, maps, and GStrings
def langs = [Java: 1995, Groovy: 2003, Scala: 2004, Clojure: 2007, Kotlin: 2011]

println "JVM Languages released after 2000:"
langs.findAll { name, year -> year > 2000 }
     .sort { a, b -> a.value <=> b.value }
     .each { name, year -> println "  $year - $name" }
