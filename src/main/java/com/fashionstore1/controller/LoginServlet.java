package com.fashionstore1.controller;

import java.io.IOException;

import com.fashionstore1.dao.UserDAO;
import com.fashionstore1.daoimpl.UserDAOImpl;
import com.fashionstore1.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher(
                "/WEB-INF/views/login.jsp")
                .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String email =
                request.getParameter("email");

        String password =
                request.getParameter("password");

        UserDAO dao =
                new UserDAOImpl();

        User user =
                dao.loginUser(email, password);

        if(user != null) {

            HttpSession session =
                    request.getSession();

            session.setAttribute("loggedUser", user);

            response.sendRedirect(
                    request.getContextPath() + "/home");
        }
        else {

            request.setAttribute(
                    "error",
                    "Invalid Email or Password");

            request.getRequestDispatcher(
                    "/WEB-INF/views/login.jsp")
                    .forward(request, response);
        }
    }
}