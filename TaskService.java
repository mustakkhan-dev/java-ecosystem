import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TaskService {
    private final List<Task> tasks = new ArrayList<>();
    private int nextId = 1;

    public Task addTask(String title) {
        Task task = new Task(nextId++, title);
        tasks.add(task);
        return task;
    }

    public boolean completeTask(int id) {
        for (int i = 0; i < tasks.size(); i++) {
            Task current = tasks.get(i);
            if (current.id() == id) {
                tasks.set(i, current.markCompleted());
                return true;
            }
        }
        return false;
    }

    public Optional<Task> findById(int id) {
        return tasks.stream()
                .filter(t -> t.id() == id)
                .findFirst();
    }

    public List<Task> getAllTasks() {
        return List.copyOf(tasks);
    }
}