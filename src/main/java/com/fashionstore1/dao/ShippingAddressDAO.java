package com.fashionstore1.dao;

import java.util.List;

import com.fashionstore1.model.ShippingAddress;

public interface ShippingAddressDAO {

    // Add Address
    boolean addAddress(ShippingAddress address);

    // Get All Addresses By User ID
    List<ShippingAddress> getAddressesByUserId(int userId);

    // Update Address
    boolean updateAddress(ShippingAddress address);

    // Delete Address
    boolean deleteAddress(int addressId);
}