import java.util.Optional;

public class Main {
    public static void main(String[] args) {

        TaskManager taskManager = new TaskManager();

        Task task1 = new Task(
                1,
                "Learn Java",
                "Practice Java basics",
                TaskStatus.TODO
        );

        Task task2 = new Task(
                2,
                "Learn SQL",
                "Practice SQL queries",
                TaskStatus.TODO
        );

        taskManager.addTask(task1);
        taskManager.addTask(task2);

        Optional<Task> foundTask = taskManager.findTaskById(2);

        foundTask.ifPresent(task -> {
            System.out.println(task.getTitle());
        });

        taskManager.changeTaskStatus(1, TaskStatus.IN_PROGRESS);
        System.out.println(taskManager.getTasks());
    }
}