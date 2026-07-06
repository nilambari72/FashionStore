package com.fashionstore1.dao;

import java.util.List;

import com.fashionstore1.model.Product;
import com.fashionstore1.model.ProductVariant;

public interface ProductDAO {

    // Add Product
    boolean addProduct(Product product);

    // Get All Products
    List<Product> getAllProducts();

    // Get Product By ID
    Product getProductById(int productId);

    // Get Products By Category
    List<Product> getProductsByCategory(int categoryId);

    // Search Products
    List<Product> searchProducts(String keyword);

    // Update Product
    boolean updateProduct(Product product);

    // Delete Product
    boolean deleteProduct(int productId);

    // =========================
    // PRODUCT VARIANTS
    // =========================

    List<ProductVariant> getVariantsByProductId(int productId);
    ProductVariant getVariantById(int variantId);
    List<Product> filterProducts(String keyword,
            int categoryId,
            double minPrice,
            double maxPrice,
            String sort);
}