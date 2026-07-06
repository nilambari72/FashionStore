
package com.fashionstore1.controller;

import java.io.IOException;
import java.util.List;

import com.fashionstore1.dao.OrderDAO;
import com.fashionstore1.daoimpl.OrderDAOImpl;
import com.fashionstore1.model.CartItem;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/order-details")
public class OrderDetailsServlet extends HttpServlet {

    OrderDAO dao = new OrderDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        int orderId =
            Integer.parseInt(request.getParameter("orderId"));

        List<CartItem> items =
            dao.getOrderItems(orderId);

        request.setAttribute("items", items);

        request.getRequestDispatcher(
            "/WEB-INF/views/order-details.jsp"
        ).forward(request, response);
    }
}

