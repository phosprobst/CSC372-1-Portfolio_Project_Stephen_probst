import java.util.ArrayList;
import java.util.Locale;

public class Inventory {

    private final ArrayList<Book> mainInventory =
            new ArrayList<>();

    private final ArrayList<Book> lendingInventory =
            new ArrayList<>();

    // Add a new book
    public String addBook(int id, String title, String author,
                          String isbn, int numberOfPages) {

        // Prevent duplicate book IDs
        if (findBook(mainInventory, id) != null ||
            findBook(lendingInventory, id) != null) {

            return "A book with this ID already exists.";
        }

        // Validate book information
        if (id <= 0 || numberOfPages <= 0 ||
            title.isBlank() || author.isBlank() ||
            isbn.isBlank()) {

            return "Invalid book information.";
        }

        Book newBook = new Book(
                id, title, author, isbn, numberOfPages);

        mainInventory.add(newBook);

        return "Book added to the library.";
    }

    // Borrow a book
    public String borrowBook(int id) {

        Book book = findBook(mainInventory, id);

        if (book != null) {

            mainInventory.remove(book);
            lendingInventory.add(book);

            return "Book successfully borrowed."
                    + "\nAvailable copies: "
                    + getAvailableQuantity(book.getIsbn());
        }

        if (findBook(lendingInventory, id) != null) {

            return "This book is already borrowed.";
        }

        return "Book not found.";
    }

    // Return a borrowed book
    public String returnBook(int id) {

        Book book = findBook(lendingInventory, id);

        if (book != null) {

            lendingInventory.remove(book);
            mainInventory.add(book);

            return "Book successfully returned."
                    + "\nAvailable copies: "
                    + getAvailableQuantity(book.getIsbn());
        }

        return "This book is not currently borrowed.";
    }

    // Display all available books
    public void printAll() {

        if (mainInventory.isEmpty()) {

            System.out.println("No books currently available.");

        } else {

            printBooks(mainInventory);
        }

        System.out.println("Total available books: "
                + getMainInventoryCount());

        System.out.println("Total borrowed books: "
                + lendingInventory.size());

        System.out.println("Total books in library: "
                + getTotalInventoryCount());
    }

    // Search for full or partial book titles
    public ArrayList<Book> searchByTitle(String title) {

        ArrayList<Book> matchingBooks = new ArrayList<>();

        String searchTitle = title.toLowerCase(Locale.ROOT);

        for (Book book : mainInventory) {

            if (book.getTitle().toLowerCase(Locale.ROOT)
                    .contains(searchTitle)) {

                matchingBooks.add(book);
            }
        }

        return matchingBooks;
    }

    // Helper method to find a book by ID
    private Book findBook(ArrayList<Book> books, int id) {

        for (Book book : books) {

            if (book.getId() == id) {
                return book;
            }
        }

        return null;
    }

    // Display a collection of books
    public void printBooks(ArrayList<Book> books) {

        for (Book book : books) {

            book.printBookInfo();

            System.out.println("Available Copies: "
                    + getAvailableQuantity(book.getIsbn()));

            System.out.println("-------------------------");
        }
    }

    // Count available copies with the same ISBN
    public int getAvailableQuantity(String isbn) {

        int quantity = 0;

        for (Book book : mainInventory) {

            if (book.getIsbn().equals(isbn)) {
                quantity++;
            }
        }

        return quantity;
    }

    // Return number of available books
    public int getMainInventoryCount() {

        return mainInventory.size();
    }

    // Return total number of books
    public int getTotalInventoryCount() {

        return mainInventory.size()
                + lendingInventory.size();
    }
}