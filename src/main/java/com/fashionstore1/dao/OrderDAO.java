package com.fashionstore1.dao;

import java.util.List;

import com.fashionstore1.model.CartItem;
import com.fashionstore1.model.Orders;

public interface OrderDAO {

    // =========================
    // PLACE ORDER (CART FLOW)
    // =========================
    int placeOrder(int userId, int addressId, String paymentMethod);

    // =========================
    // CLEAR CART AFTER ORDER
    // =========================
    boolean clearCart(int userId);

    // =========================
    // ORDER DETAILS (VIEW ITEMS)
    // =========================
    List<CartItem> getOrderItems(int orderId);

    // =========================
    // OPTIONAL FEATURES (FUTURE USE)
    // =========================
    List<Orders> getOrdersByUserId(int userId);

    Orders getOrderById(int orderId);

    boolean updateOrderStatus(int orderId, String status);

    // =========================
    // BUY NOW FLOW (SINGLE PRODUCT ORDER)
    // =========================
    int placeDirectOrder(int userId,
                         int addressId,
                         String paymentMethod,
                         int variantId);
    
    int saveAddress(int userId, String name, String phone, String address, String city, String pincode);
}