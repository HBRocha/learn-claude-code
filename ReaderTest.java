import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ReaderTest {

    private Author author;
    private Book book1;
    private Book book2;
    private Reader reader;

    @BeforeEach
    void setUp() {
        author = new Author("George Orwell", 1903, "British");
        book1 = new Book("1984", 1949, "Dystopian Fiction", author);
        book2 = new Book("Animal Farm", 1945, "Political Satire", author);
        reader = new Reader("Alice", 28, List.of(book1));
    }

    @Test
    void printInfo_containsName() {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
        reader.printInfo();
        System.setOut(System.out);
        assertTrue(out.toString().contains("Alice"));
    }

    @Test
    void printInfo_containsAge() {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
        reader.printInfo();
        System.setOut(System.out);
        assertTrue(out.toString().contains("28"));
    }

    @Test
    void borrowBook_addsNewBook() {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
        reader.borrowBook(book2);
        System.setOut(System.out);
        assertTrue(out.toString().contains("borrowed"));
        assertTrue(out.toString().contains("Animal Farm"));
    }

    @Test
    void borrowBook_duplicateIsRejected() {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
        reader.borrowBook(book1);
        System.setOut(System.out);
        assertTrue(out.toString().contains("already has"));
    }

    @Test
    void returnBook_removesExistingBook() {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
        reader.returnBook(book1);
        System.setOut(System.out);
        assertTrue(out.toString().contains("returned"));
    }

    @Test
    void returnBook_notOwnedBook() {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
        reader.returnBook(book2);
        System.setOut(System.out);
        assertTrue(out.toString().contains("doesn't have"));
    }

    @Test
    void borrowThenReturn_bookCountIsRestored() {
        reader.borrowBook(book2);
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
        reader.printInfo();
        System.setOut(System.out);
        assertTrue(out.toString().contains("Books read (2)"));

        reader.returnBook(book2);
        out.reset();
        System.setOut(new PrintStream(out));
        reader.printInfo();
        System.setOut(System.out);
        assertTrue(out.toString().contains("Books read (1)"));
    }
}
