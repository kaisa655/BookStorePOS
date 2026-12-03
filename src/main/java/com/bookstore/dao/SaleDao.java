
package com.bookstore.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Repository;

import com.bookstore.database.Database;
import com.bookstore.model.Sale;
import com.bookstore.model.SaleItem;

/** Guarda ventas y sus detalles usando transacciones JDBC. */
@Repository
public class SaleDao {

    public int saveSale(List<SaleItem> items, double total) throws SQLException {
        String saleSql = "INSERT INTO sales(total) VALUES(?)";
        String stockSql = "UPDATE books SET stock = stock - ? WHERE id = ? AND stock >= ?";
        String detailSql = """
                INSERT INTO sale_details(sale_id,book_id,quantity,unit_price,subtotal)
                VALUES(?,?,?,?,?)
                """;

        try (Connection c = Database.getConnection()) {
            c.setAutoCommit(false);

            try {
                int saleId;

                try (PreparedStatement ps = c.prepareStatement(
                        saleSql, Statement.RETURN_GENERATED_KEYS)) {
                    ps.setDouble(1, total);
                    ps.executeUpdate();

                    try (ResultSet keys = ps.getGeneratedKeys()) {
                        if (!keys.next()) {
                            throw new SQLException("No se generó el identificador de venta.");
                        }
                        saleId = keys.getInt(1);
                    }
                }

                try (PreparedStatement stock = c.prepareStatement(stockSql)) {
                    for (SaleItem item : items) {
                        stock.setInt(1, item.quantity());
                        stock.setInt(2, item.bookId());
                        stock.setInt(3, item.quantity());

                        if (stock.executeUpdate() != 1) {
                            throw new SQLException(
                                    "Existencias insuficientes o libro inexistente: "
                                            + item.title());
                        }
                    }
                }

                try (PreparedStatement ps = c.prepareStatement(detailSql)) {
                    for (SaleItem item : items) {
                        ps.setInt(1, saleId);
                        ps.setInt(2, item.bookId());
                        ps.setInt(3, item.quantity());
                        ps.setDouble(4, item.unitPrice());
                        ps.setDouble(5, item.subtotal());
                        ps.addBatch();
                    }
                    ps.executeBatch();
                }

                c.commit();
                return saleId;

            } catch (SQLException exception) {
                c.rollback();
                throw exception;
            } finally {
                c.setAutoCommit(true);
            }
        }
    }

    /** Recupera las ventas junto con los libros que contiene cada una. */
    public List<Sale> findSales() throws SQLException {
        Map<Integer, SaleData> salesMap = new LinkedHashMap<>();

        String sql = """
                SELECT
                    s.id AS sale_id,
                    s.sale_date,
                    s.total,
                    sd.book_id,
                    b.title,
                    sd.quantity,
                    sd.unit_price
                FROM sales s
                LEFT JOIN sale_details sd ON s.id = sd.sale_id
                LEFT JOIN books b ON sd.book_id = b.id
                ORDER BY s.id DESC, sd.book_id
                """;

        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int saleId = rs.getInt("sale_id");

                SaleData sale = salesMap.computeIfAbsent(
                        saleId,
                        id -> {
                            try {
                                return new SaleData(
                                        id,
                                        rs.getString("sale_date"),
                                        rs.getDouble("total")
                                );
                            } catch (SQLException e) {
                                throw new RuntimeException(e);
                            }
                        }
                );

                int bookId = rs.getInt("book_id");

                if (!rs.wasNull()) {
                    String title = rs.getString("title");

                    if (title == null) {
                        title = "Libro no disponible";
                    }

                    sale.items.add(new SaleItem(
                            bookId,
                            title,
                            rs.getInt("quantity"),
                            rs.getDouble("unit_price")
                    ));
                }
            }
        } catch (RuntimeException exception) {
            if (exception.getCause() instanceof SQLException sqlException) {
                throw sqlException;
            }
            throw exception;
        }

        List<Sale> result = new ArrayList<>();

        for (SaleData sale : salesMap.values()) {
            result.add(new Sale(
                    sale.id,
                    sale.saleDate,
                    sale.total,
                    sale.items
            ));
        }

        return result;
    }

    private static class SaleData {
        int id;
        String saleDate;
        double total;
        List<SaleItem> items = new ArrayList<>();

        SaleData(int id, String saleDate, double total) {
            this.id = id;
            this.saleDate = saleDate;
            this.total = total;
        }
    }
}
