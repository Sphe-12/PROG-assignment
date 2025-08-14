import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class LibraryTest {
    private Library library;

    @BeforeEach
    public void setUp() {
        library = new Library();
    }

    @Test
    public void testAddBook() {
        Book book = new Book("Bad Liar", "Tami Hoag", "012345678");
        library.addBook(book);
        assertEquals(1, library.getBooksCount()); // Assuming you have a method to get the count of books
    }

    @Test
    public void testRemoveBook() {
        Book book = new Book("Bad Liar", "Tami Hoag", "012345678");
        library.addBook(book);
        library.removeBook("012345678");
        assertEquals(0, library.getBooksCount());
    }

    @Test
    public void testListBooks() {
        // You can implement a method to capture the output and validate it
    }
}