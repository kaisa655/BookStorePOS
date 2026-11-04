package com.bookstore.dao;

import com.bookstore.database.Database;
import com.bookstore.model.SaleItem;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/** Guarda ventas y sus detalles usando transacciones JDBC. */
public class SaleDao {
    public int saveSale(List<SaleItem> items, double total) throws SQLException {
        String saleSql = "INSERT INTO sales(total) VALUES(?)";
        String detailSql = """
                INSERT INTO sale_details(sale_id,book_id,quantity,unit_price,subtotal)
                VALUES(?,?,?,?,?)
                """;
        try (Connection c = Database.getConnection()) {
            c.setAutoCommit(false);
            try {
                int saleId;
                try (PreparedStatement ps = c.prepareStatement(saleSql, Statement.RETURN_GENERATED_KEYS)) {
                    ps.setDouble(1, total);
                    ps.executeUpdate();
                    try (ResultSet keys = ps.getGeneratedKeys()) {
                        if (!keys.next()) throw new SQLException("No se generó el identificador de venta.");
                        saleId = keys.getInt(1);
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

    public List<String> findSales() throws SQLException {
        List<String> rows = new ArrayList<>();
        String sql = "SELECT id, sale_date, total FROM sales ORDER BY id DESC";
        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                rows.add(String.format("Venta #%d | %s | Total: $%.2f",
                        rs.getInt("id"), rs.getString("sale_date"), rs.getDouble("total")));
            }
        }
        return rows;
    }
}
