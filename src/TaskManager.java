import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Comparator;

public class TaskManager {
    private List<Task> tasks = new ArrayList<>();
    private int nextId = 1;

    public void addTask(Task task) {
        tasks.add(task);
    }

    public Task addTask(
            String title,
            String description,
            TaskPriority priority
    ) {
        Task task = new Task(
                nextId,
                title,
                description,
                TaskStatus.TODO,
                priority
        );

        tasks.add(task);
        nextId++;

        return task;
    }

    public List<Task> getTasks() {
        return tasks;
    }

    public Optional<Task> findTaskById(int id) {
        return tasks.stream().filter(task -> task.getId() == id).findFirst();
    }

    public void changeTaskStatus(int id, TaskStatus newStatus) {
        Task task = findTaskById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));

        task.changeStatus(newStatus);
    }

    public void removeTask(int id) {
        Task task = findTaskById(id).orElseThrow(() -> new TaskNotFoundException(id));

        tasks.remove(task);
    }

    public List<Task> getTasksByStatus(TaskStatus status) {
        return tasks.stream().filter(task -> task.getStatus() == status).toList();
    }

    public List<Task> getTasksByPriority(TaskPriority priority) {
        return tasks.stream()
                .filter(task -> task.getPriority() == priority)
                .toList();
    }

    public List<Task> getTaskSortedByPriority() {
        return tasks.stream()
                .sorted(Comparator.comparing(Task::getPriority).reversed())
                .toList();
    }


    }

