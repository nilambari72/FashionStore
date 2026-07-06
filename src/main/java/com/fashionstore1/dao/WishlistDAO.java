package com.fashionstore1.dao;

import java.util.List;

import com.fashionstore1.model.Wishlist;

public interface WishlistDAO {

    // Add To Wishlist
    boolean addToWishlist(Wishlist wishlist);

    // Remove From Wishlist
    boolean removeFromWishlist(int wishlistId);

    // Get Wishlist By User ID
    List<Wishlist> getWishlistByUserId(int userId);
}