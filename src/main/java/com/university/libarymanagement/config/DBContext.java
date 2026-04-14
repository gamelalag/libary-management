package com.university.libarymanagement.config;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBContext {
    public Connection getConnection() throws Exception {
        String url = "jdbc:mysql://localhost:3306/library_db?useUnicode=yes&characterEncoding=UTF-8";
        String username = "root";
        String password = "23042003";
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(url, username, password);
    }
}
