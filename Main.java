import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Authors
        Author orwell = new Author("George Orwell", 1903, "British");
        Author tolkien = new Author("J.R.R. Tolkien", 1892, "British");

        // Books
        Book book1 = new Book("1984", 1949, "Dystopian Fiction", orwell);
        Book book2 = new Book("Animal Farm", 1945, "Political Satire", orwell);
        Book book3 = new Book("The Lord of the Rings", 1954, "Fantasy", tolkien);

        // Readers
        Reader alice = new Reader("Alice", 28, List.of(book1, book3));
        Reader bob   = new Reader("Bob",   35, List.of(book1, book2, book3));

        // Print everything
        System.out.println("=== BOOKS ===");
        for (Book book : List.of(book1, book2, book3)) {
            System.out.println("---");
            book.printInfo();
        }

        System.out.println("\n=== BORROWING ===");
        alice.borrowBook(book2);        // new book
        alice.borrowBook(book1);        // already has it

        System.out.println("\n=== RETURNING ===");
        alice.returnBook(book1);   // has it
        alice.returnBook(book2);   // just borrowed, now returns
        bob.returnBook(book3);     // has it
        bob.returnBook(book2);     // doesn't have it

        System.out.println("\n=== READERS ===");
        for (Reader reader : List.of(alice, bob)) {
            System.out.println("---");
            reader.printInfo();
        }
    }
}
