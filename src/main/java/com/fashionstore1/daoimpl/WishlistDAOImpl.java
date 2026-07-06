package com.fashionstore1.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.fashionstore1.dao.WishlistDAO;
import com.fashionstore1.model.Wishlist;
import com.fashionstore1.util.DBConnection;

public class WishlistDAOImpl implements WishlistDAO {

    private Connection connection;

    public WishlistDAOImpl() {
        connection = DBConnection.getConnection();
    }

    // Add To Wishlist
    @Override
    public boolean addToWishlist(Wishlist wishlist) {

        String query = "INSERT INTO wishlist(user_id, variant_id) VALUES(?,?)";

        try {

            PreparedStatement pstmt = connection.prepareStatement(query);

            pstmt.setInt(1, wishlist.getUserId());
            pstmt.setInt(2, wishlist.getVariantId());

            int rowsAffected = pstmt.executeUpdate();

            return rowsAffected > 0;

        } 
        catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Remove From Wishlist
    @Override
    public boolean removeFromWishlist(int wishlistId) {

        String query = "DELETE FROM wishlist WHERE wishlist_id=?";

        try {

            PreparedStatement pstmt = connection.prepareStatement(query);

            pstmt.setInt(1, wishlistId);

            int rowsAffected = pstmt.executeUpdate();

            return rowsAffected > 0;

        } 
        catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Get Wishlist By User ID
    @Override
    public List<Wishlist> getWishlistByUserId(int userId) {

        List<Wishlist> wishlist = new ArrayList<>();

        String query = "SELECT * FROM wishlist WHERE user_id=?";

        try {

            PreparedStatement pstmt = connection.prepareStatement(query);

            pstmt.setInt(1, userId);

            ResultSet resultSet = pstmt.executeQuery();

            while(resultSet.next()) {

                Wishlist item = new Wishlist();

                item.setWishlistId(resultSet.getInt("wishlist_id"));
                item.setUserId(resultSet.getInt("user_id"));
                item.setVariantId(resultSet.getInt("variant_id"));

                wishlist.add(item);
            }

        } 
        catch (SQLException e) {
            e.printStackTrace();
        }

        return wishlist;
    }
}