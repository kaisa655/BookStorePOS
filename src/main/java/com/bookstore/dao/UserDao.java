package com.bookstore.dao;

import org.springframework.stereotype.Repository;
import com.bookstore.database.Database;
import java.sql.SQLException;
import java.util.Optional;

@Repository
public class UserDao {
    public record User(int id, String username, String passwordHash, String role) { }
    public Optional<User> findByUsername(String username) throws SQLException {
        String sql = "SELECT id,username,password_hash,role FROM users WHERE username=?";
        try (var c = Database.getConnection(); var ps = c.prepareStatement(sql)) {
            ps.setString(1, username);
            try (var rs = ps.executeQuery()) {
                if (!rs.next()) return Optional.empty();
                return Optional.of(new User(rs.getInt("id"), rs.getString("username"), rs.getString("password_hash"), rs.getString("role")));
            }
        }
    }
}
