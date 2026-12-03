package com.bookstore.model;

import java.util.List;

/** Representa una venta con todos sus libros. */
public record Sale(
        int id,
        String saleDate,
        double total,
        List<SaleItem> items
) {
}