package com.bookstore.service;

import com.bookstore.model.SaleItem;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

/** Pruebas unitarias de cálculo y validación de ventas. */
class SaleServiceTest {
    @Test
    void calculatesTotalForMultipleBooks() {
        List<SaleItem> items = List.of(
                new SaleItem(1, "Libro A", 2, 100.00),
                new SaleItem(2, "Libro B", 1, 59.90));
        assertEquals(259.90, SaleService.calculateTotal(items), 0.001);
    }

    @Test
    void rejectsEmptySale() {
        assertThrows(IllegalArgumentException.class,
                () -> SaleService.calculateTotal(List.of()));
    }

    @Test
    void rejectsZeroQuantity() {
        List<SaleItem> items = List.of(new SaleItem(1, "Libro A", 0, 100.00));
        assertThrows(IllegalArgumentException.class,
                () -> SaleService.calculateTotal(items));
    }

    @Test
    void rejectsNegativePrice() {
        List<SaleItem> items = List.of(new SaleItem(1, "Libro A", 1, -10.00));
        assertThrows(IllegalArgumentException.class,
                () -> SaleService.calculateTotal(items));
    }
}
