package com.fashionstore1.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.fashionstore1.dao.ProductDAO;
import com.fashionstore1.model.Product;
import com.fashionstore1.model.ProductVariant;
import com.fashionstore1.util.DBConnection;

public class ProductDAOImpl implements ProductDAO {
	private Connection connection = DBConnection.getConnection();

    // ====================================
    // ADD PRODUCT
    // ====================================

    @Override
    public boolean addProduct(Product product) {

        String query =
            "INSERT INTO product(category_id, product_name, brand, description, base_price, main_image) VALUES(?,?,?,?,?,?)";

        try {

            PreparedStatement pstmt =
                    connection.prepareStatement(query);

            pstmt.setInt(1, product.getCategoryId());
            pstmt.setString(2, product.getProductName());
            pstmt.setString(3, product.getBrand());
            pstmt.setString(4, product.getDescription());
            pstmt.setDouble(5, product.getBasePrice());
            pstmt.setString(6, product.getMainImage());

            return pstmt.executeUpdate() > 0;

        }
        catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // ====================================
    // GET ALL PRODUCTS
    // ====================================

    @Override
    public List<Product> getAllProducts() {

        List<Product> productList =
                new ArrayList<>();

        String query =
                "SELECT * FROM product";

        try {

            PreparedStatement pstmt =
                    connection.prepareStatement(query);

            ResultSet rs =
                    pstmt.executeQuery();

            while (rs.next()) {

                Product product =
                        new Product();

                product.setProductId(
                        rs.getInt("product_id"));

                product.setCategoryId(
                        rs.getInt("category_id"));

                product.setProductName(
                        rs.getString("product_name"));

                product.setBrand(
                        rs.getString("brand"));

                product.setDescription(
                        rs.getString("description"));

                product.setBasePrice(
                        rs.getDouble("base_price"));

                product.setMainImage(
                        rs.getString("main_image"));

                productList.add(product);
            }

        }
        catch (Exception e) {
            e.printStackTrace();
        }

        return productList;
    }

    // ====================================
    // GET PRODUCT BY ID
    // ====================================

    @Override
    public Product getProductById(int productId) {

        String query =
                "SELECT * FROM product WHERE product_id=?";

        try {

            PreparedStatement pstmt =
                    connection.prepareStatement(query);

            pstmt.setInt(1, productId);

            ResultSet rs =
                    pstmt.executeQuery();

            if (rs.next()) {

                Product product =
                        new Product();

                product.setProductId(
                        rs.getInt("product_id"));

                product.setCategoryId(
                        rs.getInt("category_id"));

                product.setProductName(
                        rs.getString("product_name"));

                product.setBrand(
                        rs.getString("brand"));

                product.setDescription(
                        rs.getString("description"));

                product.setBasePrice(
                        rs.getDouble("base_price"));

                product.setMainImage(
                        rs.getString("main_image"));

                return product;
            }

        }
        catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
    @Override
    public List<Product> filterProducts(String keyword,
                                        int categoryId,
                                        double minPrice,
                                        double maxPrice,
                                        String sort) {

        List<Product> productList =
                new ArrayList<>();

        String query =
            "SELECT * FROM product " +
            "WHERE product_name LIKE ? " +
            "AND base_price BETWEEN ? AND ?";

        if(categoryId > 0) {

            query += " AND category_id=" + categoryId;
        }

        if(sort != null) {

            if(sort.equals("low")) {

                query += " ORDER BY base_price ASC";
            }
            else if(sort.equals("high")) {

                query += " ORDER BY base_price DESC";
            }
        }

        try {

            PreparedStatement pstmt =
                    connection.prepareStatement(query);

            pstmt.setString(1,
                    "%" + keyword + "%");

            pstmt.setDouble(2, minPrice);

            pstmt.setDouble(3, maxPrice);

            ResultSet rs =
                    pstmt.executeQuery();

            while(rs.next()) {

                Product product =
                        new Product();

                product.setProductId(
                        rs.getInt("product_id"));

                product.setCategoryId(
                        rs.getInt("category_id"));

                product.setProductName(
                        rs.getString("product_name"));

                product.setBrand(
                        rs.getString("brand"));

                product.setDescription(
                        rs.getString("description"));

                product.setBasePrice(
                        rs.getDouble("base_price"));

                product.setMainImage(
                        rs.getString("main_image"));

                productList.add(product);
            }

        }
        catch(Exception e) {

            e.printStackTrace();
        }

        return productList;
    }
    // ====================================
    // GET PRODUCTS BY CATEGORY
    // ====================================

    @Override
    public List<Product> getProductsByCategory(int categoryId) {

        List<Product> productList =
                new ArrayList<>();

        String query =
                "SELECT * FROM product WHERE category_id=?";

        try {

            PreparedStatement pstmt =
                    connection.prepareStatement(query);

            pstmt.setInt(1, categoryId);

            ResultSet rs =
                    pstmt.executeQuery();

            while (rs.next()) {

                Product product =
                        new Product();

                product.setProductId(
                        rs.getInt("product_id"));

                product.setCategoryId(
                        rs.getInt("category_id"));

                product.setProductName(
                        rs.getString("product_name"));

                product.setBrand(
                        rs.getString("brand"));

                product.setDescription(
                        rs.getString("description"));

                product.setBasePrice(
                        rs.getDouble("base_price"));

                product.setMainImage(
                        rs.getString("main_image"));

                productList.add(product);
            }

        }
        catch (Exception e) {
            e.printStackTrace();
        }

        return productList;
    }

    // ====================================
    // SEARCH PRODUCTS
    // ====================================

    @Override
    public List<Product> searchProducts(String keyword) {

        List<Product> productList =
                new ArrayList<>();

        String query =
                "SELECT * FROM product WHERE product_name LIKE ?";

        try {

            PreparedStatement pstmt =
                    connection.prepareStatement(query);

            pstmt.setString(1,
                    "%" + keyword + "%");

            ResultSet rs =
                    pstmt.executeQuery();

            while (rs.next()) {

                Product product =
                        new Product();

                product.setProductId(
                        rs.getInt("product_id"));

                product.setCategoryId(
                        rs.getInt("category_id"));

                product.setProductName(
                        rs.getString("product_name"));

                product.setBrand(
                        rs.getString("brand"));

                product.setDescription(
                        rs.getString("description"));

                product.setBasePrice(
                        rs.getDouble("base_price"));

                product.setMainImage(
                        rs.getString("main_image"));

                productList.add(product);
            }

        }
        catch (Exception e) {
            e.printStackTrace();
        }

        return productList;
    }

    // ====================================
    // UPDATE PRODUCT
    // ====================================

    @Override
    public boolean updateProduct(Product product) {

        String query =
            "UPDATE product SET category_id=?, product_name=?, brand=?, description=?, base_price=?, main_image=? WHERE product_id=?";

        try {

            PreparedStatement pstmt =
                    connection.prepareStatement(query);

            pstmt.setInt(1, product.getCategoryId());
            pstmt.setString(2, product.getProductName());
            pstmt.setString(3, product.getBrand());
            pstmt.setString(4, product.getDescription());
            pstmt.setDouble(5, product.getBasePrice());
            pstmt.setString(6, product.getMainImage());
            pstmt.setInt(7, product.getProductId());

            return pstmt.executeUpdate() > 0;

        }
        catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // ====================================
    // DELETE PRODUCT
    // ====================================

    @Override
    public boolean deleteProduct(int productId) {

        String query =
                "DELETE FROM product WHERE product_id=?";

        try {

            PreparedStatement pstmt =
                    connection.prepareStatement(query);

            pstmt.setInt(1, productId);

            return pstmt.executeUpdate() > 0;

        }
        catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // ====================================
    // GET PRODUCT VARIANTS
    // ====================================

    @Override
    public List<ProductVariant> getVariantsByProductId(int productId) {

        List<ProductVariant> variantList =
                new ArrayList<>();

        String query =
                "SELECT * FROM product_variant WHERE product_id=?";

        try {

            PreparedStatement pstmt =
                    connection.prepareStatement(query);

            pstmt.setInt(1, productId);

            ResultSet rs =
                    pstmt.executeQuery();

            while(rs.next()) {

                ProductVariant variant =
                        new ProductVariant();

                variant.setVariantId(
                        rs.getInt("variant_id"));

                variant.setProductId(
                        rs.getInt("product_id"));

                variant.setSize(
                        rs.getString("size"));

                variant.setStockQuantity(
                        rs.getInt("stock_quantity"));

                variant.setVariantPrice(
                        rs.getDouble("variant_price"));

                variantList.add(variant);
            }

        }
        catch(Exception e) {

            e.printStackTrace();
        }

        return variantList;
    }
    @Override
    public ProductVariant getVariantById(int variantId) {
        ProductVariant variant = null;
        try {
            Connection con = DBConnection.getConnection();
            String query =
                "SELECT pv.variant_id, pv.size, pv.variant_price, pv.stock_quantity, " +
                "p.product_name, p.main_image " +
                "FROM product_variant pv " +
                "JOIN product p ON pv.product_id = p.product_id " +
                "WHERE pv.variant_id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, variantId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                variant = new ProductVariant();
                variant.setVariantId(rs.getInt("variant_id"));
                variant.setSize(rs.getString("size"));
                variant.setVariantPrice(rs.getDouble("variant_price"));
                variant.setStockQuantity(rs.getInt("stock_quantity"));
                variant.setProductName(rs.getString("product_name"));
                variant.setProductImage(rs.getString("main_image"));
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return variant;
    
    }
}