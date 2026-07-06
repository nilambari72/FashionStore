package com.fashionstore1.controller;

import java.io.IOException;

import com.fashionstore1.dao.OrderDAO;
import com.fashionstore1.daoimpl.OrderDAOImpl;
import com.fashionstore1.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/order")
public class OrderServlet extends HttpServlet {

    OrderDAO dao = new OrderDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("loggedUser");

        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        request.getRequestDispatcher("/WEB-INF/views/checkout.jsp")
               .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("loggedUser");

        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String name = request.getParameter("name");
        String phone = request.getParameter("phone");
        String address = request.getParameter("address");
        String city = request.getParameter("city");
        String pincode = request.getParameter("pincode");
        String payment = request.getParameter("payment");

        int addressId = dao.saveAddress(
                user.getUserId(), name, phone, address, city, pincode);

        String variantIdParam = request.getParameter("variantId");

        if (variantIdParam != null && !variantIdParam.isEmpty() &&
            !variantIdParam.equals("0")) {

            int variantId = Integer.parseInt(variantIdParam);

            dao.placeDirectOrder(
                    user.getUserId(), addressId, payment, variantId);

        } else {

            dao.placeOrder(user.getUserId(), addressId, payment);
            dao.clearCart(user.getUserId());
        }

        response.sendRedirect(request.getContextPath() + "/order-success");
    }
}
