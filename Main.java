public class Main {
    public static void main(String[] args) {
        Library lib = new Library();
        
        // Add 3 books
        lib.addBook("A", new Book("Book A", "Author A"));
        lib.addBook("B", new Book("Book B", "Author B"));
        lib.addBook("C", new Book("Book C", "Author C"));

        try {
            // 1. Borrow Book 1 (Count = 1) - OK
            lib.borrowBook("A");

            // 2. Borrow Book 2 (Count = 2) - OK
            lib.borrowBook("B");

            // 3. Borrow Book 3 (Count = 3) - SHOULD FAIL!
            // The limit is 2, so this throws an Exception
            System.out.println("Attempting to borrow 3rd book...");
            lib.borrowBook("C");

        } catch (Exception e) {
            System.out.println("⚠️ BLOCKED: " + e.getMessage());
        }
    }
}