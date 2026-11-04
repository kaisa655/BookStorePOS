package com.bookstore.service;

import com.bookstore.dao.BookDao;
import com.bookstore.model.Book;
import java.sql.SQLException;
import java.util.List;

/** Valida las reglas de negocio relacionadas con libros. */
public class BookService {
    private final BookDao bookDao;

    public BookService(BookDao bookDao) { this.bookDao = bookDao; }

    public int addBook(Book book) throws SQLException {
        validate(book);
        return bookDao.insert(book);
    }

    public List<Book> getAllBooks() throws SQLException { return bookDao.findAll(); }
    public List<Book> searchBooks(String term) throws SQLException { return bookDao.search(term); }

    public boolean updateBook(Book book) throws SQLException {
        validate(book);
        if (book.getId() <= 0) throw new IllegalArgumentException("El ID debe ser válido.");
        return bookDao.update(book);
    }

    public boolean deleteBook(int id) throws SQLException {
        if (id <= 0) throw new IllegalArgumentException("El ID debe ser positivo.");
        return bookDao.delete(id);
    }

    private void validate(Book book) {
        if (book == null) throw new IllegalArgumentException("El libro es obligatorio.");
        if (blank(book.getIsbn()) || blank(book.getTitle()) || blank(book.getAuthor()))
            throw new IllegalArgumentException("ISBN, título y autor son obligatorios.");
        if (book.getPrice() < 0) throw new IllegalArgumentException("El precio no puede ser negativo.");
        if (book.getStock() < 0) throw new IllegalArgumentException("Las existencias no pueden ser negativas.");
    }

    private boolean blank(String value) { return value == null || value.isBlank(); }
}
