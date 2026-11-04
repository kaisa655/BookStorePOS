package com.bookstore;

import com.bookstore.dao.BookDao;
import com.bookstore.dao.SaleDao;
import com.bookstore.database.Database;
import com.bookstore.service.BookService;
import com.bookstore.service.SaleService;
import com.bookstore.ui.ConsoleMenu;

/** Punto de entrada de BookStore POS. */
public class Main {
    public static void main(String[] args) {
        Database.initialize();
        BookDao bookDao = new BookDao();
        SaleDao saleDao = new SaleDao();
        BookService bookService = new BookService(bookDao);
        SaleService saleService = new SaleService(bookDao, saleDao);
        new ConsoleMenu(bookService, saleService, bookDao, saleDao).start();
    }
}
