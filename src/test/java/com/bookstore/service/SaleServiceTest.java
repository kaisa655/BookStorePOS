
package com.bookstore.service;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.ArgumentMatchers.anyDouble;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import com.bookstore.dao.BookDao;
import com.bookstore.dao.SaleDao;
import com.bookstore.model.Book;
import com.bookstore.model.SaleItem;

/** Pruebas unitarias de cálculo, validación de existencias y registro de ventas. */
class SaleServiceTest {
    private BookDao bookDao;
    private SaleDao saleDao;
    private SaleService saleService;

    @BeforeEach
    void setUp() {
        bookDao = mock(BookDao.class);
        saleDao = mock(SaleDao.class);
        saleService = new SaleService(bookDao, saleDao);
    }

    @Test
    void calculatesTotalForOneBook() {
        assertEquals(100.00, SaleService.calculateTotal(
                List.of(new SaleItem(1, "Libro A", 1, 100.00))), 0.001);
    }

    @Test
    void calculatesTotalForMultipleBooks() {
        List<SaleItem> items = List.of(
                new SaleItem(1, "Libro A", 2, 100.00),
                new SaleItem(2, "Libro B", 1, 59.90));

        assertEquals(259.90, SaleService.calculateTotal(items), 0.001);
    }

    @Test
    void roundsMoneyToTwoDecimalPlaces() {
        assertEquals(10.01, SaleService.calculateTotal(
                List.of(new SaleItem(1, "Libro A", 3, 3.336))), 0.001);
    }

    @Test
    void rejectsEmptySale() {
        assertThrows(IllegalArgumentException.class,
                () -> SaleService.calculateTotal(List.of()));
    }

    @Test
    void rejectsNullSale() {
        assertThrows(IllegalArgumentException.class,
                () -> SaleService.calculateTotal(null));
    }

    @Test
    void rejectsNullItem() {
        assertThrows(IllegalArgumentException.class,
                () -> SaleService.calculateTotal(
                        java.util.Arrays.asList((SaleItem) null)));
    }

    @Test
    void rejectsInvalidBookId() {
        assertThrows(IllegalArgumentException.class,
                () -> SaleService.calculateTotal(
                        List.of(new SaleItem(0, "Libro A", 1, 10.00))));
    }

    @Test
    void rejectsZeroOrNegativeQuantity() {
        assertThrows(IllegalArgumentException.class,
                () -> SaleService.calculateTotal(
                        List.of(new SaleItem(1, "Libro A", 0, 10.00))));

        assertThrows(IllegalArgumentException.class,
                () -> SaleService.calculateTotal(
                        List.of(new SaleItem(1, "Libro A", -1, 10.00))));
    }

    @Test
    void rejectsNegativeOrNonFinitePrice() {
        assertThrows(IllegalArgumentException.class,
                () -> SaleService.calculateTotal(
                        List.of(new SaleItem(1, "Libro A", 1, -10.00))));

        assertThrows(IllegalArgumentException.class,
                () -> SaleService.calculateTotal(
                        List.of(new SaleItem(1, "Libro A", 1, Double.NaN))));
    }

    @Test
    void rejectsSaleWhenBookDoesNotExist() throws SQLException {
        when(bookDao.findById(9)).thenReturn(Optional.empty());

        List<SaleItem> items = List.of(
                new SaleItem(9, "Libro inexistente", 1, 50.00));

        assertThrows(IllegalArgumentException.class,
                () -> saleService.registerSale(items));

        verifyNoInteractions(saleDao);
    }

    @Test
    void rejectsSaleWhenStockIsInsufficient() throws SQLException {
        when(bookDao.findById(1)).thenReturn(Optional.of(
                new Book(1, "ISBN-1", "Libro A", 50.00, 2)));

        List<SaleItem> items = List.of(
                new SaleItem(1, "Libro A", 3, 50.00));

        assertThrows(IllegalArgumentException.class,
                () -> saleService.registerSale(items));

        verifyNoInteractions(saleDao);
    }

    @Test
    void savesSaleWithMultipleDifferentBooks() throws SQLException {
        when(bookDao.findById(1)).thenReturn(Optional.of(
                new Book(1, "ISBN-1", "Libro A", 40.00, 5)));

        when(bookDao.findById(2)).thenReturn(Optional.of(
                new Book(2, "ISBN-2", "Libro B", 25.00, 4)));

        List<SaleItem> items = List.of(
                new SaleItem(1, "Libro A", 2, 40.00),
                new SaleItem(2, "Libro B", 1, 25.00));

        when(saleDao.saveSale(anyList(), eq(105.00))).thenReturn(26);

        int saleId = saleService.registerSale(items);

        assertEquals(26, saleId);
        verify(saleDao).saveSale(items, 105.00);
    }

    @Test
    void validatesAccumulatedQuantityWhenBookIsRepeated() throws SQLException {
        when(bookDao.findById(1)).thenReturn(Optional.of(
                new Book(1, "ISBN-1", "Libro A", 40.00, 3)));

        List<SaleItem> items = List.of(
                new SaleItem(1, "Libro A", 2, 40.00),
                new SaleItem(1, "Libro A", 2, 40.00));

        assertThrows(IllegalArgumentException.class,
                () -> saleService.registerSale(items));

        verify(saleDao, never()).saveSale(anyList(), anyDouble());
    }

    @Test
    void savesSaleWhenStockIsAvailable() throws SQLException {
        when(bookDao.findById(1)).thenReturn(Optional.of(
                new Book(1, "ISBN-1", "Libro A", 50.00, 5)));

        when(saleDao.saveSale(anyList(), eq(100.00))).thenReturn(25);

        List<SaleItem> items = List.of(
                new SaleItem(1, "Libro A", 2, 50.00));

        int saleId = saleService.registerSale(items);

        assertEquals(25, saleId);
        verify(saleDao).saveSale(items, 100.00);
    }
}
