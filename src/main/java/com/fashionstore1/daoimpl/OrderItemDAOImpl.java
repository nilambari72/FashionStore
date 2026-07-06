package com.fashionstore1.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.fashionstore1.dao.OrderItemDAO;
import com.fashionstore1.model.OrderItem;
import com.fashionstore1.util.DBConnection;

public class OrderItemDAOImpl implements OrderItemDAO {

    private Connection connection;

    public OrderItemDAOImpl() {
        connection = DBConnection.getConnection();
    }

    // Add Order Item
    @Override
    public boolean addOrderItem(OrderItem orderItem) {

        String query = "INSERT INTO order_item(order_id, variant_id, quantity, price) VALUES(?,?,?,?)";

        try {

            PreparedStatement pstmt = connection.prepareStatement(query);

            pstmt.setInt(1, orderItem.getOrderId());
            pstmt.setInt(2, orderItem.getVariantId());
            pstmt.setInt(3, orderItem.getQuantity());
            pstmt.setDouble(4, orderItem.getPrice());

            int rowsAffected = pstmt.executeUpdate();

            return rowsAffected > 0;

        } 
        catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Get Order Items By Order ID
    @Override
    public List<OrderItem> getOrderItemsByOrderId(int orderId) {

        List<OrderItem> orderItemList = new ArrayList<>();

        String query = "SELECT * FROM order_item WHERE order_id=?";

        try {

            PreparedStatement pstmt = connection.prepareStatement(query);

            pstmt.setInt(1, orderId);

            ResultSet resultSet = pstmt.executeQuery();

            while(resultSet.next()) {

                OrderItem orderItem = new OrderItem();

                orderItem.setOrderItemId(resultSet.getInt("order_item_id"));
                orderItem.setOrderId(resultSet.getInt("order_id"));
                orderItem.setVariantId(resultSet.getInt("variant_id"));
                orderItem.setQuantity(resultSet.getInt("quantity"));
                orderItem.setPrice(resultSet.getDouble("price"));

                orderItemList.add(orderItem);
            }

        } 
        catch (SQLException e) {
            e.printStackTrace();
        }

        return orderItemList;
    }
}