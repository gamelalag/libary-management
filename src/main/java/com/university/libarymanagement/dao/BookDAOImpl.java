package com.university.libarymanagement.dao;

import com.university.libarymanagement.config.DBContext;
import com.university.libarymanagement.model.Book;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class BookDAOImpl implements IBookDAO {
    DBContext dbContext = new DBContext();

    @Override
    public List<Book> getAllBooks() {
        List<Book> list = new ArrayList<>();
        String query = "SELECT id, title, author, quantity,image FROM books";
        try (Connection connection = dbContext.getConnection();
             PreparedStatement ps = connection.prepareStatement(query);
             ResultSet rs = ps.executeQuery();) {
            while (rs.next()) {
                int id = rs.getInt("id");
                String title = rs.getString("title");
                String author = rs.getString("author");
                int quantity = rs.getInt("quantity");
                String image = rs.getString("image");
                list.add(new Book(id, title, author, quantity, image));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public void addBook(Book book) {
        String query = "insert into books(title, author, quantity,image) values(?,?,?,?)";
        try (Connection connection = dbContext.getConnection();
             PreparedStatement ps = connection.prepareStatement(query);) {
            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setInt(3, book.getQuantity());
            ps.setString(4, book.getImage());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteBook(int id) {
        String query = "delete from books where id = ?";
        try (Connection connection = dbContext.getConnection();
             PreparedStatement ps = connection.prepareStatement(query)) {
            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void updateBook(Book book) {
    }
}
