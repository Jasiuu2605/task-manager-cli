import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TaskManager {
    private List<Task> tasks = new ArrayList<>();

    public void addTask(Task task) {
        tasks.add(task);
    }

    public List<Task> getTasks() {
        return tasks;
    }

    public Optional<Task> findTaskById(int id) {
        return tasks.stream().filter(task -> task.getId() == id).findFirst();
    }

    public void changeTaskStatus(int id, TaskStatus newStatus) {
        Optional<Task> task = findTaskById(id);

        task.ifPresent(foundTask -> {
            foundTask.changeStatus(newStatus);
        });
    }
}
