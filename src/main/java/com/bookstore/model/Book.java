package com.bookstore.model;

/** Representa un libro disponible en la librería. */
public class Book {
    private int id;
    private String isbn;
    private String title;
    private String author;
    private double price;
    private int stock;

    public Book(int id, String isbn, String title, String author, double price, int stock) {
        this.id = id;
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.price = price;
        this.stock = stock;
    }

    public Book(String isbn, String title, String author, double price, int stock) {
        this(0, isbn, title, author, price, stock);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }

    @Override
    public String toString() {
        return String.format("ID: %d | ISBN: %s | %s | Autor: %s | $%.2f | Existencias: %d",
                id, isbn, title, author, price, stock);
    }
}
