package com.bookstore.database;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/** Administra la conexión SQLite y crea el esquema inicial. */
public final class Database {
    private static final String DB_DIRECTORY = "database";
    private static final String DB_URL = "jdbc:sqlite:" + DB_DIRECTORY + "/bookstore.db";

    private Database() { }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }

    public static void initialize() {
        try {
            Files.createDirectories(Path.of(DB_DIRECTORY));
        } catch (IOException exception) {
            throw new IllegalStateException("No se pudo crear la carpeta de la base de datos.", exception);
        }

        String books = """
                CREATE TABLE IF NOT EXISTS books (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    isbn TEXT NOT NULL UNIQUE,
                    title TEXT NOT NULL,
                    author TEXT NOT NULL,
                    price REAL NOT NULL CHECK(price >= 0),
                    stock INTEGER NOT NULL CHECK(stock >= 0)
                )
                """;
        String sales = """
                CREATE TABLE IF NOT EXISTS sales (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    sale_date TEXT NOT NULL DEFAULT CURRENT_TIMESTAMP,
                    total REAL NOT NULL CHECK(total >= 0)
                )
                """;
        String details = """
                CREATE TABLE IF NOT EXISTS sale_details (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    sale_id INTEGER NOT NULL,
                    book_id INTEGER NOT NULL,
                    quantity INTEGER NOT NULL CHECK(quantity > 0),
                    unit_price REAL NOT NULL CHECK(unit_price >= 0),
                    subtotal REAL NOT NULL CHECK(subtotal >= 0),
                    FOREIGN KEY(sale_id) REFERENCES sales(id),
                    FOREIGN KEY(book_id) REFERENCES books(id)
                )
                """;

        try (Connection connection = getConnection();
             Statement statement = connection.createStatement()) {
            statement.execute("PRAGMA foreign_keys = ON");
            statement.execute(books);
            statement.execute(sales);
            statement.execute(details);
        } catch (SQLException exception) {
            throw new IllegalStateException("No se pudo inicializar la base de datos.", exception);
        }
    }
}
