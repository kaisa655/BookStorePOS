package com.bookstore.model;

/** Representa un libro disponible en la librería. */
public class Book {
    private int id;
    private String isbn;
    private String title;
    private String author;
    private double price;
    private int stock;

    public Book(int id, String title, String author, double price, int stock) {
        this.id = id;
        //this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.price = price;
        this.stock = stock;
    }

    public Book(String title, String author, double price, int stock) {
        this(0, title, author, price, stock);
    }

    /*public Book(int id, String isbn, String title, String author, double price, int stock) {
        this.id = id;
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.price = price;
        this.stock = stock;
    }

    public Book(String isbn, String title, String author, double price, int stock) {
        this(0, isbn, title, author, price, stock);
    }*/
    
    public String generarIdentificador() {
        int n = 4;

        String tituloMayus = title.toUpperCase();
        String autorMayus = author.toUpperCase();

        String tituloParte = tituloMayus.length() >= n ? tituloMayus.substring(0, 4) : tituloMayus;
        String autorParte = autorMayus.length() >= n ? autorMayus.substring(0, 4) : autorMayus;

        int cerosTitulo = n - tituloParte.length();
        int cerosAutor = n - autorParte.length();

        String rellenoTitulo = "0".repeat(cerosTitulo);
        String rellenoAutor = "0".repeat(cerosAutor);

        return tituloParte + rellenoTitulo + "-" + autorParte + rellenoAutor;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getIsbn() { return generarIdentificador(); }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }

    @Override
    public String toString() {
        return String.format("ID: %d | ISBN: %s | %s | Autor: %s | $%.2f | Existencias: %d",
                id, generarIdentificador(), title, author, price, stock);
    }
}
