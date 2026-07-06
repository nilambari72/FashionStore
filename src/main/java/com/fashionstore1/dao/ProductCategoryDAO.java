package com.fashionstore1.dao;

import java.util.List;

import com.fashionstore1.model.ProductCategory;

public interface ProductCategoryDAO {

    // Get All Categories
    List<ProductCategory> getAllCategories();

    // Get Category By ID
    ProductCategory getCategoryById(int categoryId);
}