package com.library.model;

public class Book {
    public String id;
    public String title;
    public String author;
    public int availableQuantity;

    public Book(String id, String title, String author, int availableQuantity) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.availableQuantity = availableQuantity;
    }

    @Override
    public String toString() {
        return id + " - " + title + " - " + author + " (Còn: " + availableQuantity + ")";
    }
}