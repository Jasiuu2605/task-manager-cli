import java.util.Scanner;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TaskManager taskManager = new TaskManager();

        taskManager.addTask(
                "Learn Java",
                "Practice Java basics",
                TaskPriority.HIGH
        );

        taskManager.addTask(
                "Learn SQL",
                "Practice SQL queries",
                TaskPriority.MEDIUM
        );

        boolean running = true;

        while (running) {
            System.out.println();
            System.out.println("TASK MANAGER");
            System.out.println("1. Show tasks");
            System.out.println("2. Add task");
            System.out.println("3. Change Task");
            System.out.println("4. Remove Task");
            System.out.println("5. Filter task by status");
            System.out.println("6. Exit");

            System.out.print("Choose option: ");

            int option = readInt(scanner);

            switch (option) {
                case 1 -> {
                    if (taskManager.getTasks().isEmpty()) {
                        System.out.println("No tasks");
                    } else {
                        for (Task task : taskManager.getTasks()) {
                            System.out.println(task);
                        }
                    }
                }
                case 2 -> {

                    System.out.println("Title: ");
                    String title = scanner.nextLine();

                    System.out.println("Description: ");
                    String description = scanner.nextLine();

                    System.out.println("Priority: ");
                    System.out.println("1. LOW");
                    System.out.println("2. MEDIUM");
                    System.out.println("3. HIGH");

                    int priorityOption = readInt(scanner);

                    TaskPriority priority = switch (priorityOption) {
                        case 1 -> TaskPriority.LOW;
                        case 2 -> TaskPriority.MEDIUM;
                        case 3 -> TaskPriority.HIGH;
                        default -> TaskPriority.MEDIUM;
                    };

                    Task task = taskManager.addTask(title, description, priority);
                    System.out.println("Task added: " + task);
                }
                case 3 -> {
                    System.out.println("Task id: ");
                    int id = readInt(scanner);

                    System.out.println("New status");
                    System.out.println("1. TODO");
                    System.out.println("2. IN_PROGRESS");
                    System.out.println("3. DONE");

                    int statusOption = readInt(scanner);
                    TaskStatus newStatus = switch (statusOption) {
                        case 1 -> TaskStatus.TODO;
                        case 2 -> TaskStatus.IN_PROGRESS;
                        case 3 -> TaskStatus.DONE;
                        default -> TaskStatus.TODO;
                    };

                    try {
                        taskManager.changeTaskStatus(id, newStatus);
                        System.out.println("Status changed");
                    } catch (TaskNotFoundException e) {
                        System.out.println(e.getMessage());
                    }
                }
                case 4 -> {
                    System.out.println("Task id: ");
                    int id = readInt(scanner);

                    try {
                        taskManager.removeTask(id);
                        System.out.println("Task removed");
                    } catch (TaskNotFoundException e) {
                        System.out.println(e.getMessage());
                    }
                }
                case 5 -> {
                    System.out.println("Choose status:");
                    System.out.println("1. TODO");
                    System.out.println("2. IN_PROGRESS");
                    System.out.println("3. DONE");

                    int statusOption = readInt(scanner);

                    TaskStatus status = switch (statusOption) {
                        case 1 -> TaskStatus.TODO;
                        case 2 -> TaskStatus.IN_PROGRESS;
                        case 3 -> TaskStatus.DONE;
                        default -> null;
                    };

                    if (status == null) {
                        System.out.println("Invalid status");
                    } else {
                        List<Task> filteredTasks = taskManager.getTasksByStatus(status);

                        if (filteredTasks.isEmpty()) {
                            System.out.println("No tasks with status " + status);
                        } else {
                            for (Task task : filteredTasks) {
                                System.out.println(task);
                            }
                        }
                    }
                }
                case 6 -> {
                    System.out.println("Bye");
                    running = false;
                }
                default -> System.out.println("Invalid option");
            }
        }

        scanner.close();
    }

    private static int readInt(Scanner scanner) {
        while (true) {
            String input = scanner.nextLine();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid number: ");
            }
        }
    }
}