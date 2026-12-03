package com.bookstore.service;

import com.bookstore.dao.BookDao;
import com.bookstore.dao.SaleDao;
import com.bookstore.model.Book;
import com.bookstore.model.SaleItem;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

/** Aplica las reglas de negocio para registrar ventas. */
@Service
public class SaleService {
    private final BookDao bookDao;
    private final SaleDao saleDao;

    public SaleService(BookDao bookDao, SaleDao saleDao) {
        this.bookDao = bookDao;
        this.saleDao = saleDao;
    }

    /** Calcula el total y valida que cada concepto tenga datos permitidos. */
    public static double calculateTotal(List<SaleItem> items) {
        validateSaleItems(items);

        BigDecimal total = BigDecimal.ZERO;
        for (SaleItem item : items) {
            BigDecimal subtotal = BigDecimal.valueOf(item.unitPrice())
                    .multiply(BigDecimal.valueOf(item.quantity()));
            total = total.add(subtotal);
        }
        return total.setScale(2, RoundingMode.HALF_UP).doubleValue();
    }

    /** Registra la venta después de comprobar libros y existencias disponibles. */
    public int registerSale(List<SaleItem> items) throws SQLException {
        double total = calculateTotal(items);
        validateStock(items);
        // SaleDao guarda encabezado, detalles y existencias en una transacción.
        return saleDao.saveSale(items, total);
    }

    private void validateStock(List<SaleItem> items) throws SQLException {
        // Si el mismo libro aparece en más de una fila, se valida la cantidad acumulada.
        Map<Integer, Integer> quantitiesByBook = new HashMap<>();
        for (SaleItem item : items) {
            quantitiesByBook.merge(item.bookId(), item.quantity(), Integer::sum);
        }

        for (Map.Entry<Integer, Integer> entry : quantitiesByBook.entrySet()) {
            Book book = bookDao.findById(entry.getKey())
                    .orElseThrow(() -> new IllegalArgumentException(
                            "No existe el libro ID " + entry.getKey()));

            if (book.getStock() < entry.getValue()) {
                throw new IllegalArgumentException(
                        "Existencias insuficientes para: " + book.getTitle());
            }
        }
    }

    private static void validateSaleItems(List<SaleItem> items) {
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("La venta debe contener al menos un producto.");
        }

        for (SaleItem item : items) {
            if (item == null) {
                throw new IllegalArgumentException("La venta contiene un producto vacío.");
            }
            if (item.bookId() <= 0) {
                throw new IllegalArgumentException("El identificador del libro debe ser válido.");
            }
            if (item.quantity() <= 0) {
                throw new IllegalArgumentException("La cantidad debe ser mayor que cero.");
            }
            if (!Double.isFinite(item.unitPrice()) || item.unitPrice() < 0) {
                throw new IllegalArgumentException("El precio debe ser un número válido y no negativo.");
            }
        }
    }
}
