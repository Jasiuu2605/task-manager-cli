import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TaskManager taskManager = new TaskManager();

        boolean running = true;

        taskManager.addTask(
                new Task(
                        1,
                        "Learn Java",
                        "Practice Java basics",
                        TaskStatus.TODO,
                        TaskPriority.HIGH
                )
        );

        taskManager.addTask(
                new Task(
                        2,
                        "Learn SQL",
                        "Practice SQL queries",
                        TaskStatus.TODO,
                        TaskPriority.MEDIUM
                )
        );

        while (running) {
            System.out.println();
            System.out.println("TASK MANAGER");
            System.out.println("1. Show tasks");
            System.out.println("2. Add task");
            System.out.println("3. Exit");

            System.out.print("Choose option: ");

            int option = scanner.nextInt();

            switch (option) {
                case 1 -> System.out.println(taskManager.getTasks());
                case 2 -> {
                    System.out.println("ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.println("Title: ");
                    String title = scanner.nextLine();

                    System.out.println("Description: ");
                    String description = scanner.nextLine();

                    System.out.println("Priority: ");
                    System.out.println("1. LOW");
                    System.out.println("2. MEDIUM");
                    System.out.println("3. HIGH");

                    int priorityOption = scanner.nextInt();
                    scanner.nextLine();

                    TaskPriority priority = switch (priorityOption) {
                        case 1 -> TaskPriority.LOW;
                        case 2 -> TaskPriority.MEDIUM;
                        case 3 -> TaskPriority.HIGH;
                        default -> TaskPriority.MEDIUM;
                    };

                    Task task = new Task(id,
                            title,
                            description,
                            TaskStatus.TODO,
                            priority);

                    taskManager.addTask(task);
                    System.out.println("Task added");
                }
                case 3 -> {
                    System.out.println("Bye");
                    running = false;
                }
                default -> System.out.println("Invalid option");
            }
        }

        scanner.close();
    }
}