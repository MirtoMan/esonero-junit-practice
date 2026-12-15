package it.practice.library;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

public class LibraryServiceTest {
    private LibraryService libraryService;


    @BeforeEach
    void setUp() {
        libraryService = new LibraryService();
        libraryService.addBook("0005", "il signore degli anelli");
    }


    @Test
    void testAddBookSuccessfully() {
        Book book1 = new Book("0001", "Harry Potter");
        Book book = libraryService.addBook("0001", "Harry Potter");
        assertNotNull(book);
        assertEquals(book.getIsbn(), book1.getIsbn());
        assertTrue(libraryService.getAllBooks().contains(book));


    }

    @Test
    void testNotValidIsbn() {
        Book book = libraryService.addBook("0005", "il signore degli anelli");
        assertNull(book);

    }

}
