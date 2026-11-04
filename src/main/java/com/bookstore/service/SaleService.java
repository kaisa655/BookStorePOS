package com.bookstore.service;

import com.bookstore.dao.BookDao;
import com.bookstore.dao.SaleDao;
import com.bookstore.model.Book;
import com.bookstore.model.SaleItem;
import java.sql.SQLException;
import java.util.List;

/** Aplica las reglas de venta y actualiza existencias. */
public class SaleService {
    private final BookDao bookDao;
    private final SaleDao saleDao;

    public SaleService(BookDao bookDao, SaleDao saleDao) {
        this.bookDao = bookDao;
        this.saleDao = saleDao;
    }

    public static double calculateTotal(List<SaleItem> items) {
        if (items == null || items.isEmpty()) throw new IllegalArgumentException("La venta no tiene productos.");
        double total = 0;
        for (SaleItem item : items) {
            if (item.quantity() <= 0 || item.unitPrice() < 0)
                throw new IllegalArgumentException("Cantidad o precio inválido.");
            total += item.subtotal();
        }
        return Math.round(total * 100.0) / 100.0;
    }

    public int registerSale(List<SaleItem> items) throws SQLException {
        double total = calculateTotal(items);
        // Validar existencias antes de registrar la venta.
        for (SaleItem item : items) {
            Book book = bookDao.findById(item.bookId())
                    .orElseThrow(() -> new IllegalArgumentException("No existe el libro ID " + item.bookId()));
            if (book.getStock() < item.quantity())
                throw new IllegalArgumentException("Existencias insuficientes para: " + book.getTitle());
        }

        // Guardar la venta y sus detalles.
        int saleId = saleDao.saveSale(items, total);

        // Descontar inventario después de guardar la venta.
        for (SaleItem item : items) {
            Book book = bookDao.findById(item.bookId()).orElseThrow();
            Book updated = new Book(book.getId(), book.getIsbn(), book.getTitle(), book.getAuthor(),
                    book.getPrice(), book.getStock() - item.quantity());
            bookDao.update(updated);
        }
        return saleId;
    }
}
