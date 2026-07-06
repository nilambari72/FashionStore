package com.fashionstore1.daoimpl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.fashionstore1.dao.OrderDAO;
import com.fashionstore1.model.CartItem;
import com.fashionstore1.model.Orders;
import com.fashionstore1.util.DBConnection;

public class OrderDAOImpl implements OrderDAO {

    private Connection connection;

    public OrderDAOImpl() {
        connection = DBConnection.getConnection();
    }

    // =========================
    // PLACE ORDER (CART FLOW)
    // =========================
    @Override
    public int placeOrder(int userId, int addressId, String paymentMethod) {

        int orderId = -1;

        try {

            connection.setAutoCommit(false);

            String totalQuery =
                "SELECT SUM(pv.variant_price * ci.quantity) AS total " +
                "FROM cart_item ci " +
                "JOIN product_variant pv ON ci.variant_id = pv.variant_id " +
                "JOIN cart c ON ci.cart_id = c.cart_id " +
                "WHERE c.user_id=?";

            PreparedStatement totalStmt = connection.prepareStatement(totalQuery);
            totalStmt.setInt(1, userId);

            ResultSet rs = totalStmt.executeQuery();

            double total = 0;
            if (rs.next()) {
                total = rs.getDouble("total");
            }

            String orderQuery =
                "INSERT INTO orders(user_id, address_id, total_amount, payment_method) " +
                "VALUES(?,?,?,?)";

            PreparedStatement orderStmt =
                connection.prepareStatement(orderQuery, Statement.RETURN_GENERATED_KEYS);

            orderStmt.setInt(1, userId);
            orderStmt.setInt(2, addressId);
            orderStmt.setDouble(3, total);
            orderStmt.setString(4, paymentMethod);
            orderStmt.executeUpdate();

            ResultSet keys = orderStmt.getGeneratedKeys();
            if (keys.next()) {
                orderId = keys.getInt(1);
            }

            String itemQuery =
                "INSERT INTO order_item(order_id, variant_id, quantity, price) " +
                "SELECT ?, ci.variant_id, ci.quantity, pv.variant_price " +
                "FROM cart_item ci " +
                "JOIN cart c ON ci.cart_id = c.cart_id " +
                "JOIN product_variant pv ON ci.variant_id = pv.variant_id " +
                "WHERE c.user_id=?";

            PreparedStatement itemStmt = connection.prepareStatement(itemQuery);
            itemStmt.setInt(1, orderId);
            itemStmt.setInt(2, userId);
            itemStmt.executeUpdate();

            String stockQuery =
                "UPDATE product_variant SET stock_quantity = stock_quantity - ? " +
                "WHERE variant_id=?";

            PreparedStatement stockStmt = connection.prepareStatement(stockQuery);

            String cartQuery =
                "SELECT ci.variant_id, ci.quantity " +
                "FROM cart_item ci " +
                "JOIN cart c ON ci.cart_id = c.cart_id " +
                "WHERE c.user_id=?";

            PreparedStatement cartStmt = connection.prepareStatement(cartQuery);
            cartStmt.setInt(1, userId);

            ResultSet cartRs = cartStmt.executeQuery();

            while (cartRs.next()) {
                int variantId = cartRs.getInt("variant_id");
                int qty = cartRs.getInt("quantity");
                stockStmt.setInt(1, qty);
                stockStmt.setInt(2, variantId);
                stockStmt.executeUpdate();
            }

            connection.commit();

        } catch (Exception e) {
            try {
                connection.rollback();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
        }

        return orderId;
    }

    // =========================
    // CLEAR CART
    // =========================
    @Override
    public boolean clearCart(int userId) {

        try {
            String query =
                "DELETE ci FROM cart_item ci " +
                "JOIN cart c ON ci.cart_id = c.cart_id " +
                "WHERE c.user_id=?";

            PreparedStatement ps = connection.prepareStatement(query);
            ps.setInt(1, userId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // =========================
    // ORDER ITEMS
    // =========================
    @Override
    public List<CartItem> getOrderItems(int orderId) {

        List<CartItem> list = new ArrayList<>();

        try {
            String query =
                "SELECT oi.quantity, oi.price, p.product_name, pv.size, p.main_image " +
                "FROM order_item oi " +
                "JOIN product_variant pv ON oi.variant_id = pv.variant_id " +
                "JOIN product p ON pv.product_id = p.product_id " +
                "WHERE oi.order_id=?";

            PreparedStatement ps = connection.prepareStatement(query);
            ps.setInt(1, orderId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                CartItem item = new CartItem();
                item.setProductName(rs.getString("product_name"));
                item.setSize(rs.getString("size"));
                item.setPrice(rs.getDouble("price"));
                item.setQuantity(rs.getInt("quantity"));
                item.setProductImage(rs.getString("main_image"));
                list.add(item);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // =========================
    // PLACE DIRECT ORDER
    // =========================
    @Override
    public int placeDirectOrder(int userId, int addressId, String paymentMethod, int variantId) {

        int orderId = -1;

        try {
            connection.setAutoCommit(false);

            String priceQuery =
                "SELECT variant_price FROM product_variant WHERE variant_id=?";

            PreparedStatement ps = connection.prepareStatement(priceQuery);
            ps.setInt(1, variantId);

            ResultSet rs = ps.executeQuery();

            double price = 0;
            if (rs.next()) {
                price = rs.getDouble("variant_price");
            }

            String orderQuery =
                "INSERT INTO orders(user_id, address_id, total_amount, payment_method) " +
                "VALUES(?,?,?,?)";

            PreparedStatement stmt =
                connection.prepareStatement(orderQuery, Statement.RETURN_GENERATED_KEYS);

            stmt.setInt(1, userId);
            stmt.setInt(2, addressId);
            stmt.setDouble(3, price);
            stmt.setString(4, paymentMethod);
            stmt.executeUpdate();

            ResultSet keys = stmt.getGeneratedKeys();
            if (keys.next()) {
                orderId = keys.getInt(1);
            }

            String itemQuery =
                "INSERT INTO order_item(order_id, variant_id, quantity, price) " +
                "VALUES(?,?,1,?)";

            PreparedStatement itemStmt = connection.prepareStatement(itemQuery);
            itemStmt.setInt(1, orderId);
            itemStmt.setInt(2, variantId);
            itemStmt.setDouble(3, price);
            itemStmt.executeUpdate();

            String stockQuery =
                "UPDATE product_variant SET stock_quantity = stock_quantity - 1 " +
                "WHERE variant_id=?";

            PreparedStatement stockStmt = connection.prepareStatement(stockQuery);
            stockStmt.setInt(1, variantId);
            stockStmt.executeUpdate();

            connection.commit();

        } catch (Exception e) {
            try { connection.rollback(); } catch (Exception ex) {}
            e.printStackTrace();
        }

        return orderId;
    }

    // =========================
    // SAVE ADDRESS
    // =========================
    @Override
    public int saveAddress(int userId, String name, String phone,
                           String address, String city, String pincode) {

        int addressId = -1;

        try {
            String query =
                "INSERT INTO address(user_id, name, phone, address, city, pincode) " +
                "VALUES(?,?,?,?,?,?)";

            PreparedStatement ps = connection.prepareStatement(
                query, java.sql.Statement.RETURN_GENERATED_KEYS);

            ps.setInt(1, userId);
            ps.setString(2, name);
            ps.setString(3, phone);
            ps.setString(4, address);
            ps.setString(5, city);
            ps.setString(6, pincode);
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                addressId = rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return addressId;
    }

    // =========================
    // GET ORDERS BY USER ID
    // =========================
    @Override
    public List<Orders> getOrdersByUserId(int userId) {

        List<Orders> orderList = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();
            String query =
                "SELECT o.order_id, o.total_amount, o.payment_method, o.ordered_at, " +
                "a.name, a.phone, a.address, a.city, a.pincode " +
                "FROM orders o " +
                "JOIN address a ON o.address_id = a.address_id " +
                "WHERE o.user_id = ? " +
                "ORDER BY o.ordered_at DESC";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Orders order = new Orders();
                order.setOrderId(rs.getInt("order_id"));
                order.setTotalAmount(rs.getDouble("total_amount"));
                order.setPaymentMethod(rs.getString("payment_method"));
                order.setOrderDate(rs.getString("ordered_at"));
                order.setName(rs.getString("name"));
                order.setPhone(rs.getString("phone"));
                order.setAddress(rs.getString("address"));
                order.setCity(rs.getString("city"));
                order.setPincode(rs.getString("pincode"));
                orderList.add(order);
            }
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return orderList;
    }

    // =========================
    // GET ORDER BY ID
    // =========================
    @Override
    public Orders getOrderById(int orderId) {
        return null;
    }

    // =========================
    // UPDATE ORDER STATUS
    // =========================
    @Override
    public boolean updateOrderStatus(int orderId, String status) {
        return false;
    }

    public int placeOrder(Orders order) {
        return -1;
    }
}