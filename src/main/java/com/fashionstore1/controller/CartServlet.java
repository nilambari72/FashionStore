package com.fashionstore1.controller;

import java.io.IOException;
import java.util.List;

import com.fashionstore1.dao.CartDAO;
import com.fashionstore1.daoimpl.CartDAOImpl;
import com.fashionstore1.model.User;
import com.fashionstore1.model.CartItem;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    CartDAO dao = new CartDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("loggedUser");

        // Not logged in — redirect to login servlet (not login.jsp)
        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String action = request.getParameter("action");

        // VIEW CART
        if (action == null || action.equals("view")) {

            List<CartItem> cartItems =
                    dao.getCartItems(user.getUserId());

            request.setAttribute("cartItems", cartItems);

            request.getRequestDispatcher("/WEB-INF/views/cart.jsp")
                   .forward(request, response);
            return;
        }

        // ADD TO CART
        if (action.equals("add")) {

            int variantId =
                Integer.parseInt(request.getParameter("variantId"));

            dao.addToCart(user.getUserId(), variantId, 1);

            response.sendRedirect("cart?action=view");
            return;
        }

        // INCREASE QTY
        if (action.equals("inc")) {

            int variantId =
                Integer.parseInt(request.getParameter("variantId"));

            dao.increaseQty(user.getUserId(), variantId);

            response.sendRedirect("cart?action=view");
            return;
        }

        // DECREASE QTY
        if (action.equals("dec")) {

            int variantId =
                Integer.parseInt(request.getParameter("variantId"));

            dao.decreaseQty(user.getUserId(), variantId);

            response.sendRedirect("cart?action=view");
            return;
        }

        // REMOVE ITEM
        if (action.equals("remove")) {

            int variantId =
                Integer.parseInt(request.getParameter("variantId"));

            dao.removeItem(user.getUserId(), variantId);

            response.sendRedirect("cart?action=view");
        }
    }
}
