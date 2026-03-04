import java.util.HashMap;

public class Library {
    private HashMap<String, Book> collection;
    private static final int MAX_BORROW_LIMIT = 2;

    private int borrowedCount = 0;

    public Library() {
        this.collection = new HashMap<>();
    }

    public void addBook(String isbn, Book newBook) {
        collection.put(isbn, newBook);
        System.out.println("Library added: " + newBook.getTitle());
    }

    public void borrowBook(String isbn) throws Exception {
        if (this.borrowedCount >= MAX_BORROW_LIMIT) {
            throw new Exception("Error: Limit Reached! You can only borrow " + MAX_BORROW_LIMIT + " books.");
        }

        if (!collection.containsKey(isbn)) {
            throw new Exception("Book with ISBN " + isbn + " not found!");
        }

        Book targetBook = collection.get(isbn);

        if (targetBook.isBorrowed()) {
            throw new Exception("Sorry, " + targetBook.getTitle() + " is already borrowed.");
        }

        targetBook.borrow();

        this.borrowedCount++;
        
        System.out.println("Success! You borrowed: " + targetBook);
    }

    public void returnBook(String isbn) throws Exception {
        if (!collection.containsKey(isbn)) {
            throw new Exception("Book with ISBN " + isbn + " not found!");
        }

        Book borrowedBook = collection.get(isbn);

        if (!borrowedBook.isBorrowed()) {
            throw new Exception("Error: '" + borrowedBook.getTitle() + "' is already in the library!");
        }

        borrowedBook.returnBook();

        this.borrowedCount--;
        System.out.println("Success! you returned: " + borrowedBook);
    }
}