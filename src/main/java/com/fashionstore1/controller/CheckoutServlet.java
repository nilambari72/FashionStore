package com.fashionstore1.controller;

import java.io.IOException;

import com.fashionstore1.dao.ProductDAO;
import com.fashionstore1.daoimpl.ProductDAOImpl;
import com.fashionstore1.model.ProductVariant;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        int variantId =
            Integer.parseInt(request.getParameter("variantId"));

        ProductDAO dao = new ProductDAOImpl();

        ProductVariant variant =
            dao.getVariantById(variantId);

        request.setAttribute("variant", variant);

        request.getRequestDispatcher("/WEB-INF/views/checkout.jsp")
               .forward(request, response);
    }
}