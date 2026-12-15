package it.practice.library;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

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
    void testnotvalidTitleIsbn() {
        IllegalArgumentException titleException = assertThrows(IllegalArgumentException.class, () -> libraryService.addBook("0002", ""));
        assertEquals("Title cannot be blank", titleException.getMessage());
        IllegalArgumentException isbnException = assertThrows(IllegalArgumentException.class, () -> libraryService.addBook("", "sgfd"));
        assertEquals("ISBN cannot be blank", isbnException.getMessage());
    }

    @Test
    void testDuplicateIsbn() {
        assertThrows(IllegalStateException.class,() -> libraryService.addBook("0005", "il signore degli anelli"));
        var found = libraryService.getAllBooks().stream().filter(b -> b.getIsbn().equals("0005")).count();
        assertNotEquals(2, found);
    }

    @Test
    void removeBookSuccessfully() {
        assertTrue(libraryService.removeBook("0005"));
        assertFalse(libraryService.getAllBooks().contains(new Book("0005", "ads")));
    }


    @Test
    void removeBookNotExistent() {
        assertFalse(libraryService.removeBook("0002"));
        assertFalse(libraryService.getAllBooks().contains(new Book("0002","as")));

    }

    @Test
    void removeBookWithIsbnBlankOrNull() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> libraryService.removeBook(""));
        assertEquals("ISBN cannot be blank", exception.getMessage());
        IllegalArgumentException exception1 = assertThrows(IllegalArgumentException.class, () -> libraryService.removeBook(null));
        assertEquals("ISBN cannot be blank", exception1.getMessage());
    }

    @Test
    void testBorrowBookSuccessfully() {
        assertTrue(libraryService.borrowBook("0005"));
        assertTrue(libraryService.getAllBooks().stream().filter(b -> b.getIsbn().equals("0005")).findFirst().get().isBorrowed());
    }

    @Test
    void testBorrowTwice() {
        assertTrue(libraryService.borrowBook("0005"));
        assertFalse(libraryService.borrowBook("0005"));
        assertTrue(libraryService.getAllBooks().stream().filter(b -> b.getIsbn().equals("0005")).findFirst().get().isBorrowed());
    }

    @Test
    void borrowUnexistantBook() {
        assertFalse(libraryService.borrowBook("0003"));
    }

    @Test
    void testReturnBookSuccessfully() {
        testBorrowBookSuccessfully();
        assertTrue(libraryService.returnBook("0005"));
        assertFalse(libraryService.getAllBooks().stream().filter(b -> b.getIsbn().equals("0005")).findFirst().get().isBorrowed());

    }

    @Test
    void testReturnNotBorrowedBook() {
        assertFalse(libraryService.returnBook("0005"));
        assertFalse(libraryService.getAllBooks().stream().filter(b -> b.getIsbn().equals("0005")).findFirst().get().isBorrowed());
    }
    @Test
    void testReturnUnexixstantBook() {
        assertFalse(libraryService.returnBook("0000"));
    }

    @Test
    void testPartialResearch() {
        assertIterableEquals(List.of(new Book("0005", "il signore degli anelli")), libraryService.searchByTitle("signore"));
    }

    @Test
    void testCaseInsensitiveResearch() {
        assertIterableEquals(List.of(new Book("0005", "il signore degli anelli")), libraryService.searchByTitle("SIGNORE"));
    }

    @Test
    void testEmptyAndNullResearch() {
        assertIterableEquals(new ArrayList<Book>(), libraryService.searchByTitle("cazzidentroalculo"));
        assertIterableEquals(libraryService.getAllBooks(), libraryService.searchByTitle(null));
    }

    @Test
    void testAllBooksNotSame() {
        List<Book> books = libraryService.getAllBooks();
        assertNotSame(books, libraryService.getAllBooks());
        assertThrows(UnsupportedOperationException.class,() -> books.add(new Book("0003", "ladro")));

    }

    @Test
    void testEmptyList() {
        libraryService.removeBook("0005");
        assertIterableEquals(new ArrayList<Book>(), libraryService.getAllBooks());
    }





}
