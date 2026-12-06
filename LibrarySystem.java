import java.util.Scanner;
import java.util.ArrayList;

public class LibrarySystem {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Inventory inventory = new Inventory();

        boolean running = true;

        System.out.println("Welcome to the Library System!");

        while (running) {

            displayMenu();

            try {

                System.out.print("Select an option: ");

                int choice = Integer.parseInt(
                        input.nextLine().trim());

                switch (choice) {

                    case 1:
                        addBook(input, inventory);
                        break;

                    case 2:
                        System.out.print(
                                "Enter book ID to borrow: ");

                        int borrowId = Integer.parseInt(
                                input.nextLine().trim());

                        System.out.println(
                                inventory.borrowBook(borrowId));

                        break;

                    case 3:
                        System.out.print(
                                "Enter book ID to return: ");

                        int returnId = Integer.parseInt(
                                input.nextLine().trim());

                        System.out.println(
                                inventory.returnBook(returnId));

                        break;

                    case 4:
                        searchBooks(input, inventory);
                        break;

                    case 5:
                        inventory.printAll();
                        break;

                    case 6:
                        running = false;

                        System.out.println(
                                "Exiting the program. Goodbye!");

                        break;

                    default:
                        System.out.println(
                                "Invalid option. Select 1-6.");
                }

            } catch (NumberFormatException error) {

                System.out.println(
                        "Invalid input. Please enter a valid whole number.");
            }
        }

        input.close();
    }

    // Display the main menu
    public static void displayMenu() {

        System.out.println();
        System.out.println("==========================");
        System.out.println("       LIBRARY MENU");
        System.out.println("==========================");
        System.out.println("1. Add Book");
        System.out.println("2. Borrow Book");
        System.out.println("3. Return Book");
        System.out.println("4. Search by Title");
        System.out.println("5. Print All Books");
        System.out.println("6. Exit");
        System.out.println("==========================");
    }

    // Collect information for a new book
    public static void addBook(Scanner input,
                               Inventory inventory) {

        System.out.print("Enter book ID: ");
        int id = Integer.parseInt(input.nextLine().trim());

        System.out.print("Enter book title: ");
        String title = input.nextLine().trim();

        System.out.print("Enter author: ");
        String author = input.nextLine().trim();

        System.out.print("Enter ISBN: ");
        String isbn = input.nextLine().trim();

        System.out.print("Enter number of pages: ");
        int pages = Integer.parseInt(input.nextLine().trim());

        System.out.println(
                inventory.addBook(id, title, author, isbn, pages));
    }

    // Collect search input and display matching books
    public static void searchBooks(Scanner input,
                                   Inventory inventory) {

        System.out.print("Enter full or partial book title: ");

        String title = input.nextLine().trim();

        if (title.isEmpty()) {

            System.out.println("Please enter a book title.");
            return;
        }

        ArrayList<Book> results =
                inventory.searchByTitle(title);

        if (results.isEmpty()) {

            System.out.println("No matching book found.");

        } else {

            System.out.println("Matching books:");

            inventory.printBooks(results);
        }
    }
}