public class Task {
    private final int id;
    private String title;
    private String description;
    private TaskStatus status;
    private TaskPriority priority;

    public Task(
            int id,
            String title,
            String description,
            TaskStatus status,
            TaskPriority priority
    ) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = status;
        this.priority = priority;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public TaskPriority getPriority() {
        return priority;
    }

    public void changeStatus(TaskStatus newStatus) {
        this.status = newStatus;
    }

    @Override
    public String toString() {
        return "[" + id + "] "
                + title
                + " | " + status
                + " | " + priority
                + " | " + description;
    }
}