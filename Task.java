import java.time.LocalDateTime;

public record Task(int id, String title, boolean completed, LocalDateTime createdAt) {
    public Task(int id, String title) {
        this(id, title, false, LocalDateTime.now());
    }

    public Task markCompleted() {
        return new Task(this.id, this.title, true, this.createdAt);
    }

    @Override
    public String toString() {
        String status = completed ? "[X]" : "[ ]";
        return String.format("%d. %s %s", id, status, title);
    }
}