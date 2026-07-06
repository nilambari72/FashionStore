package com.fashionstore1.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.fashionstore1.dao.ProductVariantDAO;
import com.fashionstore1.model.ProductVariant;
import com.fashionstore1.util.DBConnection;

public class ProductVariantDAOImpl implements ProductVariantDAO {

    private Connection connection;

    public ProductVariantDAOImpl() {
        connection = DBConnection.getConnection();
    }

    // Add Variant
    @Override
    public boolean addVariant(ProductVariant variant) {

        String query = "INSERT INTO product_variant(product_id, size, stock_quantity, variant_price) VALUES(?,?,?,?)";

        try {

            PreparedStatement pstmt = connection.prepareStatement(query);

            pstmt.setInt(1, variant.getProductId());
            pstmt.setString(2, variant.getSize());
            pstmt.setInt(3, variant.getStockQuantity());
            pstmt.setDouble(4, variant.getVariantPrice());

            int rowsAffected = pstmt.executeUpdate();

            return rowsAffected > 0;

        } 
        catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Get Variants By Product ID
    @Override
    public List<ProductVariant> getVariantsByProductId(int productId) {

        List<ProductVariant> variantList = new ArrayList<>();

        String query = "SELECT * FROM product_variant WHERE product_id=?";

        try {

            PreparedStatement pstmt = connection.prepareStatement(query);

            pstmt.setInt(1, productId);

            ResultSet resultSet = pstmt.executeQuery();

            while(resultSet.next()) {

                ProductVariant variant = new ProductVariant();

                variant.setVariantId(resultSet.getInt("variant_id"));
                variant.setProductId(resultSet.getInt("product_id"));
                variant.setSize(resultSet.getString("size"));
                variant.setStockQuantity(resultSet.getInt("stock_quantity"));
                variant.setVariantPrice(resultSet.getDouble("variant_price"));

                variantList.add(variant);
            }

        } 
        catch (SQLException e) {
            e.printStackTrace();
        }

        return variantList;
    }

    // Update Variant
    @Override
    public boolean updateVariant(ProductVariant variant) {

        String query = "UPDATE product_variant SET product_id=?, size=?, stock_quantity=?, variant_price=? WHERE variant_id=?";

        try {

            PreparedStatement pstmt = connection.prepareStatement(query);

            pstmt.setInt(1, variant.getProductId());
            pstmt.setString(2, variant.getSize());
            pstmt.setInt(3, variant.getStockQuantity());
            pstmt.setDouble(4, variant.getVariantPrice());
            pstmt.setInt(5, variant.getVariantId());

            int rowsAffected = pstmt.executeUpdate();

            return rowsAffected > 0;

        } 
        catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Delete Variant
    @Override
    public boolean deleteVariant(int variantId) {

        String query = "DELETE FROM product_variant WHERE variant_id=?";

        try {

            PreparedStatement pstmt = connection.prepareStatement(query);

            pstmt.setInt(1, variantId);

            int rowsAffected = pstmt.executeUpdate();

            return rowsAffected > 0;

        } 
        catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
}