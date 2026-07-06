package com.fashionstore1.dao;

import com.fashionstore1.model.User;

public interface UserDAO {

    // Register User
    boolean registerUser(User user);

    // Login User
    User loginUser(String email, String password);

    // Get User By ID
    User getUserById(int userId);

    // Update User
    boolean updateUser(User user);

    // Delete User
    boolean deleteUser(int userId);

	boolean emailExists(String email);
}