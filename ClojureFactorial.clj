;; Factorial using tail recursion (loop/recur) in Clojure
(defn factorial [n]
  (loop [i n acc 1N]
    (if (<= i 1)
      acc
      (recur (dec i) (* acc i)))))

(doseq [n [0 1 5 10 20]]
  (println (str n "! = " (factorial n))))
