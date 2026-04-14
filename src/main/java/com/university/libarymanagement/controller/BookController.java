package com.university.libarymanagement.controller;

import com.university.libarymanagement.dao.BookDAOImpl;
import com.university.libarymanagement.dao.IBookDAO;
import com.university.libarymanagement.model.Book;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.File;
import java.io.IOException;
import java.util.List;

@MultipartConfig(
        fileSizeThreshold = 1024 * 1024 * 1, // 1 MB
        maxFileSize = 1024 * 1024 * 10,      // 10 MB
        maxRequestSize = 1024 * 1024 * 100   // 100 MB
)
@WebServlet("/books")
public class BookController extends HttpServlet {

    private IBookDAO bookDAO = new BookDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) {
            action = "list";
        }

        switch (action) {
            case "list":
                showList(request, response);
                break;
            case "add":
                request.getRequestDispatcher("/add-book.jsp").forward(request, response);
                break;
            case "delete":
                deleteBook(request, response);
                break;
            default:
                showList(request, response);
                break;
        }
    }

    private void showList(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Book> list = bookDAO.getAllBooks();
        request.setAttribute("listS", list);
        request.getRequestDispatcher("WEB-INF/list-book.jsp").forward(request, response);
    }

    private void deleteBook(HttpServletRequest request, HttpServletResponse response) throws IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        bookDAO.deleteBook(id);
        HttpSession session = request.getSession();
        session.setAttribute("message", "Đã xóa sách có ID: " + id + " thành công!");
        response.sendRedirect("books");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        try {
            String title = request.getParameter("title");
            String author = request.getParameter("author");
            String quantityStr = request.getParameter("quantity");
            int quantity = (quantityStr != null && !quantityStr.isEmpty()) ? Integer.parseInt(quantityStr) : 0;
            Part filePart = request.getPart("image");
            String fileName = filePart.getSubmittedFileName();
            // Xử lý lưu file
            String uploadPath = getServletContext().getRealPath("/uploads");
            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) uploadDir.mkdir();

            // Chỉ lưu file nếu người dùng có chọn ảnh
            if (fileName != null && !fileName.isEmpty()) {
                filePart.write(uploadPath + File.separator + fileName);
            } else {
                fileName = "default.png"; // Ảnh mặc định nếu không upload
            }

            Book book = new Book(0, title, author, quantity, fileName);
            bookDAO.addBook(book);

            response.sendRedirect("books");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("books?error=1");
        }
    }
}