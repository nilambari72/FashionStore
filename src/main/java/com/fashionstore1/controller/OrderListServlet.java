package com.fashionstore1.controller;

import java.io.IOException;
import java.util.List;

import com.fashionstore1.dao.OrderDAO;
import com.fashionstore1.daoimpl.OrderDAOImpl;
import com.fashionstore1.model.Orders;
import com.fashionstore1.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/my-orders")
public class OrderListServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    OrderDAO dao = new OrderDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // =========================
        // SESSION CHECK
        // =========================
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("loggedUser");

        if (user == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        // =========================
        // FETCH ORDERS
        // =========================
        List<Orders> orders = dao.getOrdersByUserId(user.getUserId());

        // =========================
        // SEND TO JSP
        // =========================
        request.setAttribute("orders", orders);

        request.getRequestDispatcher("/WEB-INF/views/my-orders.jsp")
               .forward(request, response);
    }
}