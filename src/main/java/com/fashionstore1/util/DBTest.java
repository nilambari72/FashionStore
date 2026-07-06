package com.fashionstore1.util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.fashionstore1.util.DBConnection;

public class DBTest {

    public static void main(String[] args) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT p.product_id, p.product_name, c.category_name, p.base_price " +
                           "FROM product p " +
                           "JOIN product_category c ON p.category_id = c.category_id";

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            System.out.println("PRODUCT LIST:");
            System.out.println("-----------------------------");

            while (rs.next()) {

                System.out.println(
                    rs.getInt("product_id") + " | " +
                    rs.getString("product_name") + " | " +
                    rs.getString("category_name") + " | " +
                    rs.getDouble("base_price")
                );
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}