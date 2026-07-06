package com.fashionstore1.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.fashionstore1.dao.ShippingAddressDAO;
import com.fashionstore1.model.ShippingAddress;
import com.fashionstore1.util.DBConnection;

public class ShippingAddressDAOImpl implements ShippingAddressDAO {

    private Connection connection;

    public ShippingAddressDAOImpl() {
        connection = DBConnection.getConnection();
    }

    // Add Address
    @Override
    public boolean addAddress(ShippingAddress address) {

        String query = "INSERT INTO shipping_address(user_id, full_name, phone, address_line1, address_line2, city, state, postal_code, country, is_default) VALUES(?,?,?,?,?,?,?,?,?,?)";

        try {

            PreparedStatement pstmt = connection.prepareStatement(query);

            pstmt.setInt(1, address.getUserId());
            pstmt.setString(2, address.getFullName());
            pstmt.setString(3, address.getPhone());
            pstmt.setString(4, address.getAddressLine1());
            pstmt.setString(5, address.getAddressLine2());
            pstmt.setString(6, address.getCity());
            pstmt.setString(7, address.getState());
            pstmt.setString(8, address.getPostalCode());
            pstmt.setString(9, address.getCountry());
            pstmt.setBoolean(10, address.isDefault());

            int rowsAffected = pstmt.executeUpdate();

            return rowsAffected > 0;

        } 
        catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Get Addresses By User ID
    @Override
    public List<ShippingAddress> getAddressesByUserId(int userId) {

        List<ShippingAddress> addressList = new ArrayList<>();

        String query = "SELECT * FROM shipping_address WHERE user_id=?";

        try {

            PreparedStatement pstmt = connection.prepareStatement(query);

            pstmt.setInt(1, userId);

            ResultSet resultSet = pstmt.executeQuery();

            while(resultSet.next()) {

                ShippingAddress address = new ShippingAddress();

                address.setAddressId(resultSet.getInt("address_id"));
                address.setUserId(resultSet.getInt("user_id"));
                address.setFullName(resultSet.getString("full_name"));
                address.setPhone(resultSet.getString("phone"));
                address.setAddressLine1(resultSet.getString("address_line1"));
                address.setAddressLine2(resultSet.getString("address_line2"));
                address.setCity(resultSet.getString("city"));
                address.setState(resultSet.getString("state"));
                address.setPostalCode(resultSet.getString("postal_code"));
                address.setCountry(resultSet.getString("country"));
                address.setDefault(resultSet.getBoolean("is_default"));

                addressList.add(address);
            }

        } 
        catch (SQLException e) {
            e.printStackTrace();
        }

        return addressList;
    }

    // Update Address
    @Override
    public boolean updateAddress(ShippingAddress address) {

        String query = "UPDATE shipping_address SET full_name=?, phone=?, address_line1=?, address_line2=?, city=?, state=?, postal_code=?, country=?, is_default=? WHERE address_id=?";

        try {

            PreparedStatement pstmt = connection.prepareStatement(query);

            pstmt.setString(1, address.getFullName());
            pstmt.setString(2, address.getPhone());
            pstmt.setString(3, address.getAddressLine1());
            pstmt.setString(4, address.getAddressLine2());
            pstmt.setString(5, address.getCity());
            pstmt.setString(6, address.getState());
            pstmt.setString(7, address.getPostalCode());
            pstmt.setString(8, address.getCountry());
            pstmt.setBoolean(9, address.isDefault());
            pstmt.setInt(10, address.getAddressId());

            int rowsAffected = pstmt.executeUpdate();

            return rowsAffected > 0;

        } 
        catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Delete Address
    @Override
    public boolean deleteAddress(int addressId) {

        String query = "DELETE FROM shipping_address WHERE address_id=?";

        try {

            PreparedStatement pstmt = connection.prepareStatement(query);

            pstmt.setInt(1, addressId);

            int rowsAffected = pstmt.executeUpdate();

            return rowsAffected > 0;

        } 
        catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
}