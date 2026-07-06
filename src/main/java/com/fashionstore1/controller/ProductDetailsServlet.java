package com.fashionstore1.controller;

import java.io.IOException;
import java.util.List;

import com.fashionstore1.dao.ProductDAO;
import com.fashionstore1.daoimpl.ProductDAOImpl;
import com.fashionstore1.model.Product;
import com.fashionstore1.model.ProductVariant;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/product-details")
public class ProductDetailsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        int productId =
                Integer.parseInt(
                        request.getParameter("id"));

        ProductDAO dao =
                new ProductDAOImpl();

        // PRODUCT
        Product product =
                dao.getProductById(productId);

        // VARIANTS
        List<ProductVariant> variants =
                dao.getVariantsByProductId(productId);

        request.setAttribute("product", product);

        request.setAttribute("variants", variants);

        request.getRequestDispatcher(
                "/WEB-INF/views/product-details.jsp")
                .forward(request, response);
    }
}