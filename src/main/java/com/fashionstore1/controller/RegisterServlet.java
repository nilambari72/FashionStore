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

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher(
                "/WEB-INF/views/register.jsp")
                .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String fullName =
                request.getParameter("fullName");

        String email =
                request.getParameter("email");

        String phone =
                request.getParameter("phone");

        String password =
                request.getParameter("password");

        String confirmPassword =
                request.getParameter("confirmPassword");

        // PASSWORD CHECK
        if(!password.equals(confirmPassword)) {

            request.setAttribute(
                    "error",
                    "Passwords do not match");

            request.getRequestDispatcher(
                    "/WEB-INF/views/register.jsp")
                    .forward(request, response);

            return;
        }

        UserDAO dao =
                new UserDAOImpl();

        // EMAIL EXISTS
        if(dao.emailExists(email)) {

            request.setAttribute(
                    "error",
                    "Email already exists");

            request.getRequestDispatcher(
                    "/WEB-INF/views/register.jsp")
                    .forward(request, response);

            return;
        }

        User user =
                new User();

        user.setFullName(fullName);
        user.setEmail(email);
        user.setPhone(phone);
        user.setPassword(password);

        boolean status =
                dao.registerUser(user);

        if(status) {

            response.sendRedirect(
                    request.getContextPath()
                    + "/login");
        }
        else {

            request.setAttribute(
                    "error",
                    "Registration Failed");

            request.getRequestDispatcher(
                    "/WEB-INF/views/register.jsp")
                    .forward(request, response);
        }
    }
}