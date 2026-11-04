package com.bookstore.model;

/** Elemento de una venta: libro, cantidad y precio al momento de vender. */
public record SaleItem(int bookId, String title, int quantity, double unitPrice) {
    public double subtotal() {
        return quantity * unitPrice;
    }
}
