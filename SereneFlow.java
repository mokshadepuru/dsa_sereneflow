import java.util.*;

/**
 * SereneFlow Study Sanctuary - DSA Mapping
 * CO1: Searching/Sorting Analysis
 * CO2: List ADTs
 * CO3: Stacks/Queues/Heaps (Logic scalable for future expansion)
 * CO4: Hashing
 * CO5/CO6: Practical Application of Linear DS
 */

// CO2: Linked List implementation for task management
class TaskNode {
    String description;
    int priority;
    TaskNode next;

    public TaskNode(String description, int priority) {
        this.description = description;
        this.priority = priority;
        this.next = null;
    }
}

class TaskManager {
    private TaskNode head;

    // CO2: Linked list insert operation
    public void addTask(String desc, int priority) {
        TaskNode newNode = new TaskNode(desc, priority);
        if (head == null) head = newNode;
        else {
            TaskNode temp = head;
            while (temp.next != null) temp = temp.next;
            temp.next = newNode;
        }
    }

    public void displayTasks() {
        TaskNode temp = head;
        if (temp == null) System.out.println("No tasks to display.");
        while (temp != null) {
            System.out.println("[Priority " + temp.priority + "] " + temp.description);
            temp = temp.next;
        }
    }
}

public class SereneFlow {
    // CO4: Hashing for fast user lookup
    private static HashMap<String, String> userDb = new HashMap<>();

    public static void main(String[] args) {
        userDb.put("admin", "1234");
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- SereneFlow Authentication ---");
        System.out.print("Username: ");
        String user = scanner.nextLine();
        System.out.print("Password: ");
        String pass = scanner.nextLine();

        // CO4: O(1) lookup in HashMap
        if (userDb.containsKey(user) && userDb.get(user).equals(pass)) {
            System.out.println("Login Successful.");
            TaskManager myTasks = new TaskManager();

            // CO5/CO6: Practical application of Linear DS
            System.out.print("How many tasks would you like to add? ");
            int n = scanner.nextInt();
            scanner.nextLine(); 

            for (int i = 0; i < n; i++) {
                System.out.print("Description: ");
                String desc = scanner.nextLine();
                System.out.print("Priority (1=High, 2=Med, 3=Low): ");
                int prio = scanner.nextInt();
                scanner.nextLine();
                myTasks.addTask(desc, prio);
            }

            System.out.println("\n--- All tasks added! ---");
            myTasks.displayTasks();
            
        } else {
            System.out.println("Access Denied.");
        }
        scanner.close();
    }
}