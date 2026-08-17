public class Main {
    public static void main(String[] args) {

        TaskManager taskManager = new TaskManager();

        Task task1 = new Task(
                1,
                "Learn Java",
                "Practice Java basics",
                TaskStatus.TODO,
                TaskPriority.HIGH
        );

        Task task2 = new Task(
                2,
                "Learn SQL",
                "Practice SQL queries",
                TaskStatus.TODO,
                TaskPriority.MEDIUM
        );

        Task task3 = new Task(
                3,
                "Clean code",
                "Read about clean code",
                TaskStatus.IN_PROGRESS,
                TaskPriority.LOW
        );

        taskManager.addTask(task1);
        taskManager.addTask(task2);
        taskManager.addTask(task3);

        System.out.println("ALL TASKS:");
        System.out.println(taskManager.getTasks());

        System.out.println();

        System.out.println("HIGH PRIORITY:");
        System.out.println(
                taskManager.getTasksByPriority(TaskPriority.HIGH)
        );

        System.out.println();

        System.out.println("SORTED BY PRIORITY:");
        System.out.println(
                taskManager.getTaskSortedByPriority()
        );
    }
}