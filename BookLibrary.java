class BookLibrary {
    private String title;
    private boolean isAvailable;

    // Constructor
    BookLibrary(String title) {
        this.title = title;
        this.isAvailable = true;
    }

    void borrowBook() {
        if (isAvailable) {
            isAvailable = false;
            System.out.println("Book '" + title + "' borrowed successfully");
        } else {
            System.out.println("Book '" + title + "' is not available");
        }
    }

    void returnBook() {
        if (!isAvailable) {
            isAvailable = true;
            System.out.println("Book '" + title + "' returned successfully");
        } else {
            System.out.println("Book '" + title + "' was not borrowed");
        }
    }

    public static void main(String[] args) {
        BookLibrary book = new BookLibrary("1984");
        book.borrowBook();
        book.borrowBook(); // should fail
        book.returnBook();
        book.returnBook(); // should fail
    }
}