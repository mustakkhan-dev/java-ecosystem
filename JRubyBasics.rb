# JRuby Basics: calling Java collections and System properties from Ruby
require 'java'

java_import java.util.TreeSet
java_import java.lang.System

set = TreeSet.new
%w[Scala Java Kotlin Groovy Clojure JRuby].each { |lang| set.add(lang) }

puts "JRuby on Java #{System.getProperty('java.version')}"
puts "Sorted Java TreeSet: #{set.to_a.join(', ')}"
