import java.util.List;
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

        Task task3 = new Task(
                3,
                "Learn Mongo",
                "Practice Mongo queries",
                TaskStatus.TODO
        );

        Task task4 = new Task(
                4,
                "Learn Next",
                "Practice Next",
                TaskStatus.TODO
        );

        taskManager.addTask(task1);
        taskManager.addTask(task2);
        taskManager.addTask(task3);
        taskManager.addTask(task4);

        Optional<Task> foundTask = taskManager.findTaskById(2);

        foundTask.ifPresent(task -> {
            System.out.println(task.getTitle());
        });

        taskManager.changeTaskStatus(1, TaskStatus.IN_PROGRESS);

        taskManager.changeTaskStatus(1, TaskStatus.DONE);
//        taskManager.removeTask(2);


        List<Task> todoTasks = taskManager.getTasksByStatus(TaskStatus.TODO);
        List<Task> inProgressTasks = taskManager.getTasksByStatus(TaskStatus.IN_PROGRESS);

        System.out.println("TODO:");
        System.out.println(todoTasks);

        System.out.println("IN PROGRESS:");
        System.out.println(inProgressTasks);
    }
}