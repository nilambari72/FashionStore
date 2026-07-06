package com.fashionstore1.daoimpl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.fashionstore1.dao.CartDAO;
import com.fashionstore1.model.CartItem;
import com.fashionstore1.util.DBConnection;

public class CartDAOImpl implements CartDAO {

    private Connection connection;

    public CartDAOImpl() {
        connection = DBConnection.getConnection();
    }

    // =========================
    // ADD TO CART
    // =========================
    @Override
    public boolean addToCart(int userId, int variantId, int quantity) {

        try {

            // STEP 1: get cart id
            String cartQuery =
                "SELECT cart_id FROM cart WHERE user_id=?";

            PreparedStatement cartStmt =
                connection.prepareStatement(cartQuery);

            cartStmt.setInt(1, userId);

            ResultSet rs = cartStmt.executeQuery();

            int cartId = -1;

            if (rs.next()) {
                cartId = rs.getInt("cart_id");
            }

            // if cart not exist create one
            if (cartId == -1) {

                String createCart =
                    "INSERT INTO cart(user_id) VALUES(?)";

                PreparedStatement createStmt =
                    connection.prepareStatement(createCart,
                    Statement.RETURN_GENERATED_KEYS);

                createStmt.setInt(1, userId);

                createStmt.executeUpdate();

                ResultSet keys = createStmt.getGeneratedKeys();

                if (keys.next()) {
                    cartId = keys.getInt(1);
                }
            }

            // STEP 2: insert or update cart item
            String check =
                "SELECT * FROM cart_item WHERE cart_id=? AND variant_id=?";

            PreparedStatement checkStmt =
                connection.prepareStatement(check);

            checkStmt.setInt(1, cartId);
            checkStmt.setInt(2, variantId);

            ResultSet crs = checkStmt.executeQuery();

            if (crs.next()) {

                String update =
                    "UPDATE cart_item SET quantity = quantity + ? " +
                    "WHERE cart_id=? AND variant_id=?";

                PreparedStatement ups =
                    connection.prepareStatement(update);

                ups.setInt(1, quantity);
                ups.setInt(2, cartId);
                ups.setInt(3, variantId);

                return ups.executeUpdate() > 0;

            } else {

                String insert =
                    "INSERT INTO cart_item(cart_id, variant_id, quantity) VALUES(?,?,?)";

                PreparedStatement ins =
                    connection.prepareStatement(insert);

                ins.setInt(1, cartId);
                ins.setInt(2, variantId);
                ins.setInt(3, quantity);

                return ins.executeUpdate() > 0;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // =========================
    // INCREASE QTY
    // =========================
    @Override
    public boolean increaseQty(int userId, int variantId) {

        try {

            String query =
                "UPDATE cart_item ci " +
                "JOIN cart c ON ci.cart_id = c.cart_id " +
                "SET ci.quantity = ci.quantity + 1 " +
                "WHERE c.user_id=? AND ci.variant_id=?";

            PreparedStatement ps =
                connection.prepareStatement(query);

            ps.setInt(1, userId);
            ps.setInt(2, variantId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // =========================
    // DECREASE QTY
    // =========================
    @Override
    public boolean decreaseQty(int userId, int variantId) {

        try {

            String query =
                "UPDATE cart_item ci " +
                "JOIN cart c ON ci.cart_id = c.cart_id " +
                "SET ci.quantity = ci.quantity - 1 " +
                "WHERE c.user_id=? AND ci.variant_id=? AND ci.quantity > 1";

            PreparedStatement ps =
                connection.prepareStatement(query);

            ps.setInt(1, userId);
            ps.setInt(2, variantId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // =========================
    // REMOVE ITEM
    // =========================
    @Override
    public boolean removeItem(int userId, int variantId) {

        try {

            String query =
                "DELETE ci FROM cart_item ci " +
                "JOIN cart c ON ci.cart_id = c.cart_id " +
                "WHERE c.user_id=? AND ci.variant_id=?";

            PreparedStatement ps =
                connection.prepareStatement(query);

            ps.setInt(1, userId);
            ps.setInt(2, variantId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // =========================
    // GET CART ITEMS
    // =========================
    @Override
    public List<CartItem> getCartItems(int userId) {

        List<CartItem> list = new ArrayList<>();

        try {

            String query =
                "SELECT ci.variant_id, ci.quantity, pv.variant_price, pv.size, p.product_name, p.main_image " +
                "FROM cart_item ci " +
                "JOIN cart c ON ci.cart_id = c.cart_id " +
                "JOIN product_variant pv ON ci.variant_id = pv.variant_id " +
                "JOIN product p ON pv.product_id = p.product_id " +
                "WHERE c.user_id=?";

            PreparedStatement ps =
                connection.prepareStatement(query);

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                CartItem item = new CartItem();

                item.setVariantId(rs.getInt("variant_id"));
                item.setQuantity(rs.getInt("quantity"));
                item.setPrice(rs.getDouble("variant_price"));
                item.setSize(rs.getString("size"));
                item.setProductName(rs.getString("product_name"));
                item.setProductImage(rs.getString("main_image"));

                list.add(item);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}