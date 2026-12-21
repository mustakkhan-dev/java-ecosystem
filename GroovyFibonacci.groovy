// Fibonacci Series in Groovy
def fibonacci(int n) {
    def a = 0G, b = 1G
    def seq = []
    n.times {
        seq << a
        def next = a + b
        a = b
        b = next
    }
    return seq
}

println "First 12 Fibonacci numbers: ${fibonacci(12)}"
