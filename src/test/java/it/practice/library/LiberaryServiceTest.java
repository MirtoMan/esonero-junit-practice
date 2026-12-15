package it.practice.library;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


public class LiberaryServiceTest {
    private LibraryService libraryService;
    @BeforeEach
    public void setUp() {
        libraryService = new LibraryService();
    }
    @Test
    public void testAddBookSuccess() {
        Book book = libraryService.addBook("001","Harry Potter");
        assertNotNull(book);
        assertTrue(libraryService.getAllBooks().contains(book));

    }
}
