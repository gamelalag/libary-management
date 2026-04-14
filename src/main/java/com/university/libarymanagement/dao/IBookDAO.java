package com.university.libarymanagement.dao;

import com.university.libarymanagement.model.Book;

import java.util.List;

public interface IBookDAO {
    List<Book> getAllBooks();
    void addBook(Book book);
    void deleteBook(int id);
    void updateBook(Book book);

}
