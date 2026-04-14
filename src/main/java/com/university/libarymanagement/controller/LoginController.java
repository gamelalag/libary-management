package com.university.libarymanagement.controller;

import com.university.libarymanagement.dao.UserDAO;
import com.university.libarymanagement.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
@WebServlet("/login")
public class LoginController extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String user = request.getParameter("username");
        String pass = request.getParameter("password");

        UserDAO dao = new UserDAO();
        User account = dao.checkUser(user, pass); // Gọi hàm của bạn

        if (account != null) {
            // --- DÒNG KIỂM TRA (DEBUG) ---
            System.out.println("Dang nhap thanh cong!");
            System.out.println("Username: " + account.getUsername());
            System.out.println("Role lay tu DB: " + account.getRole());
            // -----------------------------

            HttpSession session = request.getSession();
            session.setAttribute("acc", account); // Đảm bảo tên là "acc"
            response.sendRedirect("books");
        } else {
            request.setAttribute("error", "Sai tài khoản!");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Trả về trang login.jsp để người dùng điền form
        request.getRequestDispatcher("login.jsp").forward(request, response);
    }
}
