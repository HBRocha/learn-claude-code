import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.*;

class BookTest {

    private Author author;
    private Book book;

    @BeforeEach
    void setUp() {
        author = new Author("George Orwell", 1903, "British");
        book = new Book("1984", 1949, "Dystopian Fiction", author);
    }

    @Test
    void getTitle_returnsCorrectTitle() {
        assertEquals("1984", book.getTitle());
    }

    @Test
    void printInfo_containsTitle() {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
        book.printInfo();
        System.setOut(System.out);
        assertTrue(out.toString().contains("1984"));
    }

    @Test
    void printInfo_containsYear() {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
        book.printInfo();
        System.setOut(System.out);
        assertTrue(out.toString().contains("1949"));
    }

    @Test
    void printInfo_containsGenre() {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
        book.printInfo();
        System.setOut(System.out);
        assertTrue(out.toString().contains("Dystopian Fiction"));
    }

    @Test
    void printInfo_containsAuthorName() {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
        book.printInfo();
        System.setOut(System.out);
        assertTrue(out.toString().contains("George Orwell"));
    }
}
