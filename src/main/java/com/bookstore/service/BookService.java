package com.bookstore.service;

import com.bookstore.dao.BookDao;
import com.bookstore.model.Book;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;

/** Contiene las reglas de negocio para administrar el catálogo de libros. */
@Service
public class BookService {
    private final BookDao bookDao;

    public BookService(BookDao bookDao) {
        this.bookDao = bookDao;
    }

    public int addBook(Book book) throws SQLException {
        validateBook(book);
        return bookDao.insert(book);
    }

    public List<Book> getAllBooks() throws SQLException {
        return bookDao.findAll();
    }

    public List<Book> searchBooks(String term) throws SQLException {
        return bookDao.search(term == null ? "" : term.trim());
    }

    public boolean updateBook(Book book) throws SQLException {
        validateBook(book);
        if (book.getId() <= 0) {
            throw new IllegalArgumentException("El ID del libro debe ser válido.");
        }
        return bookDao.update(book);
    }

    public boolean deleteBook(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("El ID debe ser positivo.");
        }
        return bookDao.delete(id);
    }

    private void validateBook(Book book) {
        if (book == null) {
            throw new IllegalArgumentException("El libro es obligatorio.");
        }
        if (isBlank(book.getIsbn()) || isBlank(book.getTitle()) || isBlank(book.getAuthor())) {
            throw new IllegalArgumentException("ISBN, título y autor son obligatorios.");
        }
        if (!Double.isFinite(book.getPrice()) || book.getPrice() < 0) {
            throw new IllegalArgumentException("El precio debe ser válido y no negativo.");
        }
        if (book.getStock() < 0) {
            throw new IllegalArgumentException("Las existencias no pueden ser negativas.");
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
