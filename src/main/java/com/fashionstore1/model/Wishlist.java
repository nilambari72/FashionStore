package com.fashionstore1.model;

public class Wishlist {

    private int wishlistId;
    private int userId;
    private int variantId;

    // Default Constructor
    public Wishlist() {

    }

    // Parameterized Constructor
    public Wishlist(int wishlistId, int userId, int variantId) {
        this.wishlistId = wishlistId;
        this.userId = userId;
        this.variantId = variantId;
    }

    // Getters and Setters

    public int getWishlistId() {
        return wishlistId;
    }

    public void setWishlistId(int wishlistId) {
        this.wishlistId = wishlistId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getVariantId() {
        return variantId;
    }

    public void setVariantId(int variantId) {
        this.variantId = variantId;
    }
}