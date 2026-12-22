fun main() {
    val taskService = TaskService()

    // Adding tasks using the Java service
    taskService.addTask("Set up Java environment")
    taskService.addTask("Write a Kotlin entry point")
    taskService.addTask("Compile and run on the JVM")

    // Marking the first task as complete
    taskService.completeTask(1)

    println("=== Current Tasks ===")
    taskService.allTasks.forEach { task ->
        println(task)
    }
}