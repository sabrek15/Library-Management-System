public class Book {
    private String title;
    private String author;
    private boolean isBorrowed;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.isBorrowed = false;
    }

    public void borrow() {
        this.isBorrowed = true;
    }

    public void returnBook() {
        this.isBorrowed = false;
    }

    public boolean isBorrowed() {
        return this.isBorrowed;
    }

    public String getTitle() {
        return this.title;
    }

    @Override
    public String toString() {
        return "'" + this.title + "' by " + this.author;
    }
}