package com.example.db;

import com.example.model.User;

import java.sql.*;
import java.time.LocalDate;

public class UserDAO {

    public void createTableIfNotExists() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS app_user (" +
                "id SERIAL PRIMARY KEY," +
                "first_name VARCHAR(100) NOT NULL," +
                "last_name VARCHAR(100) NOT NULL," +
                "email VARCHAR(255) NOT NULL UNIQUE," +
                "username VARCHAR(100) NOT NULL UNIQUE," +
                "password_hash VARCHAR(100) NOT NULL," +
                "role VARCHAR(100) NOT NULL," +
                "birth_date DATE NOT NULL," +
                "country VARCHAR(100) NOT NULL," +
                "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
                ")";
        try (Connection c = DB.getConnection(); Statement st = c.createStatement()) {
            st.execute(sql);
        }
    }

    public long insert(User u) throws SQLException {
        String sql = "INSERT INTO app_user (first_name, last_name, email, username, password_hash, role, birth_date, country) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?) RETURNING id";
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, u.firstName);
            ps.setString(2, u.lastName);
            ps.setString(3, u.email);
            ps.setString(4, u.username);
            ps.setString(5, u.passwordHash);
            ps.setString(6, u.role);
            ps.setDate(7, Date.valueOf(u.birthDate));
            ps.setString(8, u.country);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getLong(1);
            throw new SQLException("Insert failed");
        }
    }

    public User findByUsername(String username) throws SQLException {
        String sql = "SELECT * FROM app_user WHERE username = ?";
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();
            if (!rs.next()) return null;
            return map(rs);
        }
    }

    public User findById(long id) throws SQLException {
        String sql = "SELECT * FROM app_user WHERE id = ?";
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, id);
            ResultSet rs = ps.executeQuery();
            if (!rs.next()) return null;
            return map(rs);
        }
    }

    private User map(ResultSet rs) throws SQLException {
        User u = new User();
        u.id = rs.getLong("id");
        u.firstName = rs.getString("first_name");
        u.lastName = rs.getString("last_name");
        u.email = rs.getString("email");
        u.username = rs.getString("username");
        u.passwordHash = rs.getString("password_hash");
        u.role = rs.getString("role");
        u.birthDate = rs.getDate("birth_date").toLocalDate();
        u.country = rs.getString("country");
        return u;
    }
}
