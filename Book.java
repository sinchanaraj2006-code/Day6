class Book {
    String title;
    String author;
    double price;

    // Constructor
    Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    void displayDetails() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: $" + price);
    }

    public static void main(String[] args) {
        Book book1 = new Book("1984", "George Orwell", 15.99);
        Book book2 = new Book("To Kill a Mockingbird", "Harper Lee", 12.99);
        Book book3 = new Book("The Great Gatsby", "F. Scott Fitzgerald", 10.99);

        System.out.println("Book 1:");
        book1.displayDetails();
        System.out.println();
        System.out.println("Book 2:");
        book2.displayDetails();
        System.out.println();
        System.out.println("Book 3:");
        book3.displayDetails();
    }
}