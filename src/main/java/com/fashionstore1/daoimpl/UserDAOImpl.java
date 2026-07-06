package com.fashionstore1.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.fashionstore1.dao.UserDAO;
import com.fashionstore1.model.User;
import com.fashionstore1.util.DBConnection;

public class UserDAOImpl implements UserDAO {

    private Connection connection;

    public UserDAOImpl() {
        connection = DBConnection.getConnection();
    }

    // Register User
    @Override
    public boolean registerUser(User user) {

        String query = "INSERT INTO users(full_name, email, phone, password) VALUES(?,?,?,?)";

        try {

            PreparedStatement pstmt = connection.prepareStatement(query);

            pstmt.setString(1, user.getFullName());
            pstmt.setString(2, user.getEmail());
            pstmt.setString(3, user.getPhone());
            // NOTE: Password is stored as plain text.
            // To add hashing: replace with BCrypt.hashpw(user.getPassword(), BCrypt.gensalt())
            pstmt.setString(4, user.getPassword());

            int rowsAffected = pstmt.executeUpdate();

            return rowsAffected > 0;

        } 
        catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Login User
    @Override
    public User loginUser(String email, String password) {

        String query = "SELECT * FROM users WHERE email=? AND password=?";

        try {

            PreparedStatement pstmt = connection.prepareStatement(query);

            pstmt.setString(1, email);
            pstmt.setString(2, password);

            ResultSet resultSet = pstmt.executeQuery();

            if(resultSet.next()) {

                User user = new User();

                user.setUserId(resultSet.getInt("user_id"));
                user.setFullName(resultSet.getString("full_name"));
                user.setEmail(resultSet.getString("email"));
                user.setPhone(resultSet.getString("phone"));
                user.setPassword(resultSet.getString("password"));

                return user;
            }

        } 
        catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // Get User By ID
    @Override
    public User getUserById(int userId) {

        String query = "SELECT * FROM users WHERE user_id=?";

        try {

            PreparedStatement pstmt = connection.prepareStatement(query);

            pstmt.setInt(1, userId);

            ResultSet resultSet = pstmt.executeQuery();

            if(resultSet.next()) {

                User user = new User();

                user.setUserId(resultSet.getInt("user_id"));
                user.setFullName(resultSet.getString("full_name"));
                user.setEmail(resultSet.getString("email"));
                user.setPhone(resultSet.getString("phone"));
                user.setPassword(resultSet.getString("password"));

                return user;
            }

        } 
        catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // Update User
    @Override
    public boolean updateUser(User user) {

        String query = "UPDATE users SET full_name=?, email=?, phone=?, password=? WHERE user_id=?";

        try {

            PreparedStatement pstmt = connection.prepareStatement(query);

            pstmt.setString(1, user.getFullName());
            pstmt.setString(2, user.getEmail());
            pstmt.setString(3, user.getPhone());
            // NOTE: Password is stored as plain text.
            // To add hashing: replace with BCrypt.hashpw(user.getPassword(), BCrypt.gensalt())
            pstmt.setString(4, user.getPassword());
            pstmt.setInt(5, user.getUserId());

            int rowsAffected = pstmt.executeUpdate();

            return rowsAffected > 0;

        } 
        catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Delete User
    @Override
    public boolean deleteUser(int userId) {

        String query = "DELETE FROM users WHERE user_id=?";

        try {

            PreparedStatement pstmt = connection.prepareStatement(query);

            pstmt.setInt(1, userId);

            int rowsAffected = pstmt.executeUpdate();

            return rowsAffected > 0;

        } 
        catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
    @Override
    public boolean emailExists(String email) {

        String query =
                "SELECT * FROM users WHERE email=?";

        try {

            PreparedStatement pstmt =
                    connection.prepareStatement(query);

            pstmt.setString(1, email);

            ResultSet rs =
                    pstmt.executeQuery();

            return rs.next();
        }
        catch(Exception e) {

            e.printStackTrace();
        }

        return false;
    }
}





