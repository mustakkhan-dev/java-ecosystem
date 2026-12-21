;; Clojure Basics on the JVM: immutable vectors, maps, and threading macros
(def languages
  [{:name "Java"    :year 1995}
   {:name "Groovy"  :year 2003}
   {:name "Scala"   :year 2004}
   {:name "Clojure" :year 2007}
   {:name "Kotlin"  :year 2011}])

(println "Languages sorted by name:"
         (->> languages
              (sort-by :name)
              (map :name)
              vec))
