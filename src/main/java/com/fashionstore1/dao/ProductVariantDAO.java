package com.fashionstore1.dao;

import java.util.List;

import com.fashionstore1.model.ProductVariant;

public interface ProductVariantDAO {

    // Add Variant
    boolean addVariant(ProductVariant variant);

    // Get Variants By Product ID
    List<ProductVariant> getVariantsByProductId(int productId);

    // Update Variant
    boolean updateVariant(ProductVariant variant);

    // Delete Variant
    boolean deleteVariant(int variantId);
}