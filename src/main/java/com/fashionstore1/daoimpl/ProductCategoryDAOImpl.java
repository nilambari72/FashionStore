package com.fashionstore1.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.fashionstore1.dao.ProductCategoryDAO;
import com.fashionstore1.model.ProductCategory;
import com.fashionstore1.util.DBConnection;

public class ProductCategoryDAOImpl implements ProductCategoryDAO {

    private Connection connection;

    public ProductCategoryDAOImpl() {
        connection = DBConnection.getConnection();
    }

    // Get All Categories
    @Override
    public List<ProductCategory> getAllCategories() {

        List<ProductCategory> categoryList = new ArrayList<>();

        String query = "SELECT * FROM product_category";

        try {

            PreparedStatement pstmt = connection.prepareStatement(query);

            ResultSet resultSet = pstmt.executeQuery();

            while(resultSet.next()) {

                ProductCategory category = new ProductCategory();

                category.setCategoryId(resultSet.getInt("category_id"));
                category.setCategoryName(resultSet.getString("category_name"));
                category.setCategoryImage(resultSet.getString("category_image"));

                categoryList.add(category);
            }

        } 
        catch (SQLException e) {
            e.printStackTrace();
        }

        return categoryList;
    }

    // Get Category By ID
    @Override
    public ProductCategory getCategoryById(int categoryId) {

        String query = "SELECT * FROM product_category WHERE category_id=?";

        try {

            PreparedStatement pstmt = connection.prepareStatement(query);

            pstmt.setInt(1, categoryId);

            ResultSet resultSet = pstmt.executeQuery();

            if(resultSet.next()) {

                ProductCategory category = new ProductCategory();

                category.setCategoryId(resultSet.getInt("category_id"));
                category.setCategoryName(resultSet.getString("category_name"));
                category.setCategoryImage(resultSet.getString("category_image"));

                return category;
            }

        } 
        catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
}