
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Library library = new Library();
        Scanner sc = new Scanner(System.in);

        // Sample Data
        library.addBook(new Book(1, "Java Programming", "James Gosling"));
        library.addBook(new Book(2, "Effective Java", "Joshua Bloch"));
        library.addBook(new Book(3, "Clean Code", "Robert C. Martin"));

        library.addUser(new User(101, "Chandan"));
        library.addUser(new User(102, "Mehta"));

        boolean running = true;

        System.out.println("=== Library Management System ===");
        while (running) {
            System.out.println("\n1. Show Books");
            System.out.println("2. Issue Book");
            System.out.println("3. Return Book");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 ->
                    library.showBooks();
                case 2 -> {
                    System.out.print("Enter Book ID to issue: ");
                    int id = sc.nextInt();
                    library.issueBook(id);
                }
                case 3 -> {
                    System.out.print("Enter Book ID to return: ");
                    int id = sc.nextInt();
                    library.returnBook(id);
                }
                case 4 -> {
                    running = false;
                    System.out.println("Exiting... Goodbye!");
                }
                default ->
                    System.out.println("Invalid choice!");
            }
        }

        sc.close();
    }
}
