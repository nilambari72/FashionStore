package com.fashionstore1.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.fashionstore1.dao.CartItemDAO;
import com.fashionstore1.model.CartItem;
import com.fashionstore1.util.DBConnection;

public class CartItemDAOImpl implements CartItemDAO {

    private Connection connection;

    public CartItemDAOImpl() {
        connection = DBConnection.getConnection();
    }

    // Add Cart Item
    @Override
    public boolean addCartItem(CartItem cartItem) {

        String query = "INSERT INTO cart_item(cart_id, variant_id, quantity) VALUES(?,?,?)";

        try {

            PreparedStatement pstmt = connection.prepareStatement(query);

            pstmt.setInt(1, cartItem.getCartId());
            pstmt.setInt(2, cartItem.getVariantId());
            pstmt.setInt(3, cartItem.getQuantity());

            int rowsAffected = pstmt.executeUpdate();

            return rowsAffected > 0;

        } 
        catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Update Cart Item
    @Override
    public boolean updateCartItem(CartItem cartItem) {

        String query = "UPDATE cart_item SET quantity=? WHERE cart_item_id=?";

        try {

            PreparedStatement pstmt = connection.prepareStatement(query);

            pstmt.setInt(1, cartItem.getQuantity());
            pstmt.setInt(2, cartItem.getCartItemId());

            int rowsAffected = pstmt.executeUpdate();

            return rowsAffected > 0;

        } 
        catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Remove Cart Item
    @Override
    public boolean removeCartItem(int cartItemId) {

        String query = "DELETE FROM cart_item WHERE cart_item_id=?";

        try {

            PreparedStatement pstmt = connection.prepareStatement(query);

            pstmt.setInt(1, cartItemId);

            int rowsAffected = pstmt.executeUpdate();

            return rowsAffected > 0;

        } 
        catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Get Cart Items By Cart ID
    @Override
    public List<CartItem> getCartItemsByCartId(int cartId) {

        List<CartItem> cartItemList = new ArrayList<>();

        String query =
        	    "SELECT " +
        	    "c.cart_item_id, " +
        	    "c.cart_id, " +
        	    "c.variant_id, " +
        	    "c.quantity, " +
        	    "c.added_at, " +
        	    "p.product_name, " +
        	    "p.main_image, " +
        	    "pv.size, " +
        	    "pv.variant_price " +
        	    "FROM cart_item c " +
        	    "JOIN product_variant pv " +
        	    "ON c.variant_id = pv.variant_id " +
        	    "JOIN product p " +
        	    "ON pv.product_id = p.product_id " +
        	    "WHERE c.cart_id=?";

        try {

            PreparedStatement pstmt = connection.prepareStatement(query);

            pstmt.setInt(1, cartId);

            ResultSet resultSet = pstmt.executeQuery();

            while(resultSet.next()) {

                CartItem cartItem = new CartItem();

                cartItem.setCartItemId(
                        resultSet.getInt("cart_item_id"));

                cartItem.setCartId(
                        resultSet.getInt("cart_id"));

                cartItem.setVariantId(
                        resultSet.getInt("variant_id"));

                cartItem.setQuantity(
                        resultSet.getInt("quantity"));

                cartItem.setAddedAt(
                        resultSet.getTimestamp("added_at"));

                // PRODUCT DETAILS
                cartItem.setProductName(
                        resultSet.getString("product_name"));

                cartItem.setProductImage(
                        resultSet.getString("main_image"));

                cartItem.setSize(
                        resultSet.getString("size"));

                cartItem.setPrice(
                        resultSet.getDouble("variant_price"));

                cartItemList.add(cartItem);
            }

        } 
        catch (SQLException e) {
            e.printStackTrace();
        }

        return cartItemList;
    }

    // Clear Cart
    @Override
    public boolean clearCart(int cartId) {

        String query = "DELETE FROM cart_item WHERE cart_id=?";

        try {

            PreparedStatement pstmt = connection.prepareStatement(query);

            pstmt.setInt(1, cartId);

            int rowsAffected = pstmt.executeUpdate();

            return rowsAffected > 0;

        } 
        catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
}