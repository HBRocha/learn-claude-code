import java.util.ArrayList;
import java.util.List;

public class Reader {
    private String name;
    private int age;
    private List<Book> books;

    public Reader(String name, int age, List<Book> books) {
        this.name = name;
        this.age = age;
        this.books = new ArrayList<>(books);
    }

    public void borrowBook(Book book) {
        if (books.contains(book)) {
            System.out.println("  " + name + " already has \"" + book.getTitle() + "\".");
        } else {
            books.add(book);
            System.out.println("  " + name + " borrowed \"" + book.getTitle() + "\".");
        }
    }

    public void returnBook(Book book) {
        if (books.remove(book)) {
            System.out.println("  " + name + " returned \"" + book.getTitle() + "\".");
        } else {
            System.out.println("  " + name + " doesn't have \"" + book.getTitle() + "\".");
        }
    }

    public void printInfo() {
        System.out.println("  Name: " + name);
        System.out.println("  Age: " + age);
        System.out.println("  Books read (" + books.size() + "):");
        for (Book book : books) {
            System.out.println("    - " + book.getTitle());
        }
    }
}
