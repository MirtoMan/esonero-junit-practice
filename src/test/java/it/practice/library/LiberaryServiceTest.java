package it.practice.library;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


public class LiberaryServiceTest {
    private LibraryService libraryService;
    @BeforeEach
    public void setUp() {
        libraryService = new LibraryService();
        libraryService.addBook("002","Harry Potter 2");
        libraryService.addBook("003","Blue lock");


    }
    @Test
    public void testAddBookSuccess() {
        Book book = libraryService.addBook("001","Harry Potter");
        assertNotNull(book);
        assertTrue(libraryService.getAllBooks().contains(book));

    }

    @Test
    public void removeBookSucces(){
        assertTrue(libraryService.removeBook("002"));
        assertFalse(libraryService.getAllBooks().contains(new Book("002","Harry Potter 2")));
    }

    @Test
    public void removeBookNotValid(){
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,()->libraryService.removeBook(""));
        assertEquals("ISBN cannot be blank",exception.getMessage());

    }

    @Test
     public void removeBookNotExist(){
        assertFalse(libraryService.removeBook("005"));
        assertFalse(libraryService.getAllBooks().contains(new Book("005","Harry Potter 2")));
    }

    @Test
    public void testParametriNotSucces(){
        assertThrows(IllegalArgumentException.class,()-> libraryService.addBook("",""));
        IllegalArgumentException text = assertThrows(IllegalArgumentException.class,()->libraryService.addBook("",""));

        IllegalArgumentException text0 = assertThrows(IllegalArgumentException.class,()-> libraryService.addBook("00",""));
        assertEquals("Title cannot be blank",text.getMessage());

        assertThrows(IllegalArgumentException.class,()-> libraryService.addBook("","00"));



    }

    @Test
    public void borrowSucces(){
        assertTrue(libraryService.borrowBook("002"));
        boolean prestato = false;
        for( Book b : libraryService.getAllBooks()){
            if(b.getIsbn().equals("002") && b.isBorrowed()) {
                prestato = true;
                break;
            }
        }
        assertTrue(prestato);


    }

    @Test

    public void borrowNotSucces(){
        assertFalse(libraryService.borrowBook("003"));
        boolean prestato = true;
        for( Book b : libraryService.getAllBooks()){
            if(b.getIsbn().equals("00") && b.isBorrowed()) {
                prestato = false;
                break;
            }
        }
        assertTrue(prestato);

    }

    @Test

    public void borrowtwice(){
        assertTrue(libraryService.borrowBook("002"));
        assertFalse(libraryService.borrowBook("002"));
    }

    @Test
    public void returnBookSuccess(){
        assertTrue(libraryService.borrowBook("003"));
        assertTrue(libraryService.returnBook("003"));
        assertTrue(libraryService.borrowBook("003"));

    }



}


