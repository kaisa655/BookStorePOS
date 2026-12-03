package com.bookstore;

import com.bookstore.database.Database;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class BookStoreApplication {
    public static void main(String[] args) { SpringApplication.run(BookStoreApplication.class, args); }
    @Bean CommandLineRunner initializeDatabase() {
        return args -> {
            Database.initialize();
            var encoder = new BCryptPasswordEncoder();
            try (var c = Database.getConnection(); var ps = c.prepareStatement(
                    "INSERT OR IGNORE INTO users(username,password_hash,role) VALUES(?,?,?)")) {
                ps.setString(1, "admin");
                ps.setString(2, encoder.encode("Admin123!"));
                ps.setString(3, "ADMIN");
                ps.executeUpdate();
            }
            /*try (var c = Database.getConnection(); var ps = c.prepareStatement(
                    "INSERT OR IGNORE INTO books(isbn,title,author,price,stock) VALUES(?,?,?,?,?)")) {
                String[][] samples = {
                    {"CIEN-GABR", "Cien años de soledad", "Gabriel García Márquez", "289.00", "12"},
                    {"EL0P-ANTO", "El principito", "Antoine de Saint-Exupéry", "159.50", "8"},
                    {"DON0-QUIJ", "Don Quijote de la Mancha", "Miguel de Cervantes", "320.00", "3"}
                };
                for (String[] book : samples) {
                    ps.setString(1, book[0]); ps.setString(2, book[1]); ps.setString(3, book[2]);
                    ps.setDouble(4, Double.parseDouble(book[3])); ps.setInt(5, Integer.parseInt(book[4]));
                    ps.addBatch();
                }
                ps.executeBatch();
            }*/
        };
    }
}
