import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.*;

class AuthorTest {

    private Author author;

    @BeforeEach
    void setUp() {
        author = new Author("George Orwell", 1903, "British");
    }

    @Test
    void getName_returnsCorrectName() {
        assertEquals("George Orwell", author.getName());
    }

    @Test
    void printInfo_containsName() {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
        author.printInfo();
        System.setOut(System.out);
        assertTrue(out.toString().contains("George Orwell"));
    }

    @Test
    void printInfo_containsBirthYear() {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
        author.printInfo();
        System.setOut(System.out);
        assertTrue(out.toString().contains("1903"));
    }

    @Test
    void printInfo_containsNationality() {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
        author.printInfo();
        System.setOut(System.out);
        assertTrue(out.toString().contains("British"));
    }
}
