package org.example.DataBase.dao;


import org.example.models.User;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class UserDAO extends BaseDAO<User> {

    @Override
    public List<User> findAll() throws SQLException {
        String sql = "SELECT * FROM users ORDER BY username";
        return executeQuery(sql);
    }

    @Override
    public User findById(int id) throws SQLException {
        String sql = "SELECT * FROM users WHERE id = ?";
        List<User> results = executeQuery(sql, id);
        return results.isEmpty() ? null : results.get(0);
    }

    public User findByUsername(String username) throws SQLException {
        String sql = "SELECT * FROM users WHERE email = ?";
        List<User> results = executeQuery(sql, username);
        return results.isEmpty() ? null : results.get(0);
    }

    @Override
    public int create(User user) throws SQLException {
        String sql = "INSERT INTO users (username, password_hash) VALUES (?, ?)";
        return executeUpdate(sql, user.getusername(), user.getPasswordHash());
    }

    @Override
    public int update(User user) throws SQLException {
        String sql = "UPDATE users SET username = ?, password_hash = ? WHERE id = ?";
        return executeUpdate(sql, user.getusername(), user.getPasswordHash(), user.getId());
    }

    @Override
    public int delete(int id) throws SQLException {
        String sql = "DELETE FROM users WHERE id = ?";
        return executeUpdate(sql, id);
    }
    @Override
    protected User mapResultSetToEntity(ResultSet rs) throws SQLException {
        User user = new User();
        user.setId(rs.getInt("id"));
        user.setusername(rs.getString("username"));
        user.setPasswordHash(rs.getString("password_hash"));
        return user;
    }
}