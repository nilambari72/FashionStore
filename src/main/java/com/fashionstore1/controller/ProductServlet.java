package com.fashionstore1.controller;

import java.io.IOException;
import java.util.List;

import com.fashionstore1.dao.ProductDAO;
import com.fashionstore1.daoimpl.ProductDAOImpl;
import com.fashionstore1.model.Product;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/products")
public class ProductServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        ProductDAO dao = new ProductDAOImpl();

        String keyword =
                request.getParameter("keyword");

        String category =
                request.getParameter("category");

        String min =
                request.getParameter("minPrice");

        String max =
                request.getParameter("maxPrice");

        String sort =
                request.getParameter("sort");

        if(keyword == null) keyword = "";

        int categoryId = 0;

        if(category != null && !category.isEmpty()) {
            categoryId = Integer.parseInt(category);
        }

        double minPrice = 0;
        double maxPrice = 100000;

        if(min != null && !min.isEmpty()) {
            minPrice = Double.parseDouble(min);
        }

        if(max != null && !max.isEmpty()) {
            maxPrice = Double.parseDouble(max);
        }

        List<Product> products =
                dao.filterProducts(keyword,
                                   categoryId,
                                   minPrice,
                                   maxPrice,
                                   sort);

        request.setAttribute("products", products);

        request.getRequestDispatcher(
                "/WEB-INF/views/products.jsp")
                .forward(request, response);
    }
}