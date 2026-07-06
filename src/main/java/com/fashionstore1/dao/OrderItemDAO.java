package com.fashionstore1.dao;

import java.util.List;

import com.fashionstore1.model.OrderItem;

public interface OrderItemDAO {

    // Add Order Item
    boolean addOrderItem(OrderItem orderItem);

    // Get Order Items By Order ID
    List<OrderItem> getOrderItemsByOrderId(int orderId);
}