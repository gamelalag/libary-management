package com.university.libarymanagement.model;

public class Book {
    private int id;
    private String title;
    private String author;
    private int quantity;
    private String image;
    public Book(int id, String title, String author, int quantity, String image) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.quantity = quantity;
        this.image = image;
    }
    public Book(){}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    public String getImage() {
        return image;
    }
    public void setImage(String image) {
        this.image = image;
    }
}
