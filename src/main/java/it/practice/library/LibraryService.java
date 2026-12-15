package it.practice.library;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class LibraryService {
    private final List<Book> books = new ArrayList<>();

    public Book addBook(String isbn, String title) {
        Book book = new Book(isbn, title);
        if (books.contains(book)) {
            throw new IllegalStateException("A book with this ISBN already exists");
        }
        books.add(book);
        return book;
    }

    public boolean removeBook(String isbn) {
        if (isbn == null || isbn.isBlank()) {
            throw new IllegalArgumentException("ISBN cannot be blank");
        }
        return books.removeIf(book -> book.getIsbn().equals(isbn.trim()));
    }

    public boolean borrowBook(String isbn) {
        Book book = findBook(isbn);
        if (book == null || book.isBorrowed()) {
            return false;
        }
        book.setBorrowed(true);
        return true;
    }

    public boolean returnBook(String isbn) {
        Book book = findBook(isbn);
        if (book == null || !book.isBorrowed()) {
            return false;
        }
        book.setBorrowed(false);
        return true;
    }

    public List<Book> searchByTitle(String query) {
        if (query == null) {
            query = "";
        }
        String normalized = query.trim().toLowerCase(Locale.ROOT);
        return books.stream()
                .filter(book -> book.getTitle().toLowerCase(Locale.ROOT).contains(normalized))
                .toList();
    }

    public List<Book> getAllBooks() {
        return List.copyOf(books);
    }

    private Book findBook(String isbn) {
        if (isbn == null || isbn.isBlank()) {
            throw new IllegalArgumentException("ISBN cannot be blank");
        }
        String normalized = isbn.trim();
        return books.stream()
                .filter(book -> book.getIsbn().equals(normalized))
                .findFirst()
                .orElse(null);
    }
}
