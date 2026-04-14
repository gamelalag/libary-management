package com.university.libarymanagement.filter;

import com.university.libarymanagement.model.User;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebFilter("/books") // Chặn các request gửi đến BookController
public class AuthorizationFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // Khởi tạo nếu cần
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;
        HttpSession session = req.getSession();

        // 1. Lấy đối tượng User đã lưu vào session khi đăng nhập thành công
        User user = (User) session.getAttribute("acc");

        // 2. Lấy hành động người dùng muốn thực hiện
        String action = req.getParameter("action");

        // 3. Kiểm tra phân quyền
        if (action != null && (action.equals("add") || action.equals("delete") || action.equals("edit"))) {
            // Nếu muốn can thiệp dữ liệu mà chưa đăng nhập hoặc không phải Admin (role=1)
            if (user == null || user.getRole()!=1) {
                // Chuyển hướng về trang login kèm thông báo lỗi
                req.setAttribute("error", "Bạn không có quyền thực hiện hành động này!");
                req.getRequestDispatcher("login.jsp").forward(req, res);
                return; // Dừng xử lý tại đây
            }
        }

        // Nếu hợp lệ hoặc chỉ xem danh sách thì cho đi tiếp
        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
        // Dọn dẹp tài nguyên
    }
}