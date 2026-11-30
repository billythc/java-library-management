import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // We initialize the catalog to handle LibraryItem and its subclasses
        LibraryCatalog<LibraryItem> catalog = new LibraryCatalog<>();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("Welcome to the Generic Library Management System!");

        while (running) {
            System.out.println("\n1. Add Item | 2. Remove Item | 3. View Catalog | 4. Exit");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Enter Title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter Author/Director: ");
                    String author = scanner.nextLine();
                    System.out.print("Enter Item ID: ");
                    String id = scanner.nextLine();

                    catalog.addItem(new LibraryItem(title, author, id));
                    break;

                case "2":
                    System.out.print("Enter Item ID to remove: ");
                    String idToRemove = scanner.nextLine();
                    try {
                        catalog.removeItem(idToRemove);
                    } catch (Exception e) {
                        System.err.println(e.getMessage());
                    }
                    break;

                case "3":
                    catalog.displayCatalog();
                    break;

                case "4":
                    running = false;
                    System.out.println("Exiting system. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
        scanner.close();
    }
}