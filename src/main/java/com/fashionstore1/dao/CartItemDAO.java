package com.fashionstore1.dao;

import java.util.List;

import com.fashionstore1.model.CartItem;

public interface CartItemDAO {

    // Add Cart Item
    boolean addCartItem(CartItem cartItem);

    // Update Cart Item
    boolean updateCartItem(CartItem cartItem);

    // Remove Cart Item
    boolean removeCartItem(int cartItemId);

    // Get Cart Items By Cart ID
    List<CartItem> getCartItemsByCartId(int cartId);

    // Clear Cart
    boolean clearCart(int cartId);
}