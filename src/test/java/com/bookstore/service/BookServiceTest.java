
package com.bookstore.service;

import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verifyNoInteractions;

import com.bookstore.dao.BookDao;
import com.bookstore.model.Book;

/** Comprueba las reglas de validación del catálogo sin depender de SQLite. */
class BookServiceTest {
    private BookDao bookDao;
    private BookService bookService;

    @BeforeEach
    void setUp() {
        bookDao = mock(BookDao.class);
        bookService = new BookService(bookDao);
    }

    @Test
    void rejectsNullBook() {
        assertThrows(IllegalArgumentException.class,
                () -> bookService.addBook(null));
        verifyNoInteractions(bookDao);
    }

    @Test
    void rejectsMissingRequiredFields() {
        Book book = new Book(0, "", "Título", 20.00, 3);

        assertThrows(IllegalArgumentException.class,
                () -> bookService.addBook(book));
        verifyNoInteractions(bookDao);
    }

    @Test
    void rejectsNegativePrice() {
        Book book = new Book(0, "ISBN-1", "Título", -1.00, 3);

        assertThrows(IllegalArgumentException.class,
                () -> bookService.addBook(book));
        verifyNoInteractions(bookDao);
    }

    @Test
    void rejectsNegativeStock() {
        Book book = new Book(0, "ISBN-1", "Título", 20.00, -1);

        assertThrows(IllegalArgumentException.class,
                () -> bookService.addBook(book));
        verifyNoInteractions(bookDao);
    }

    @Test
    void rejectsInvalidIdWhenDeleting() {
        assertThrows(IllegalArgumentException.class,
                () -> bookService.deleteBook(0));
        verifyNoInteractions(bookDao);
    }
}
