package com.fashionstore1.dao;

import java.util.List;
import com.fashionstore1.model.CartItem;

public interface CartDAO {

    // Add product to cart
    boolean addToCart(int userId, int variantId, int quantity);

    // Increase quantity
    boolean increaseQty(int userId, int variantId);

    // Decrease quantity
    boolean decreaseQty(int userId, int variantId);

    // Remove item from cart
    boolean removeItem(int userId, int variantId);

    // Get all cart items
    List<CartItem> getCartItems(int userId);
}