package com.tap.servlet;


import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.tap.dao.UserDAO;
import com.tap.daoimp.UserDAOImpl;
import com.tap.model.User;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private UserDAO userDAO;

    public void init() {
        try {
			userDAO = new UserDAOImpl();
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        try {
            // Get form data
            String fullname = request.getParameter("username");
            String email = request.getParameter("email");
            String password = request.getParameter("password");
            String address = request.getParameter("address");

            // Create User object
            User user = new User();
            user.setUsername(fullname);
            user.setEmail(email);
            user.setPassword(password);  // In real application, hash the password
            user.setAddress(address);
            user.setRole("CUSTOMER");  // Default role

            // Add user to database
            userDAO.addUser(user);

            // Redirect to login page with success message
            response.sendRedirect("login.html?registration=success");
            
        } catch (Exception e) {
            // Handle errors
            e.printStackTrace();
            response.sendRedirect("register.html?error=true");
        }
    }
}