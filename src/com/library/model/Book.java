package com.library.model;

public class Book {

    // Mã sách
    public String id;

    // Tên sách
    public String title;

    // Tác giả
    public String author;

    // Thể loại
    public String category;

    // Nhà xuất bản
    public String publisher;

    // Năm xuất bản
    public int publishYear;

    // Tổng số lượng sách
    public int totalQuantity;

    // Số lượng còn trên kệ
    public int availableQuantity;

    // Vị trí kệ sách
    public String shelfLocation;

    // Constructor
    public Book(String id,
                String title,
                String author,
                String category,
                String publisher,
                int publishYear,
                int totalQuantity,
                int availableQuantity,
                String shelfLocation) {

        this.id = id;
        this.title = title;
        this.author = author;
        this.category = category;
        this.publisher = publisher;
        this.publishYear = publishYear;
        this.totalQuantity = totalQuantity;
        this.availableQuantity = availableQuantity;
        this.shelfLocation = shelfLocation;
    }

    // Kiểm tra còn sách hay không
    public boolean isAvailable() {
        return availableQuantity > 0;
    }

    // Hiển thị trạng thái sách
    public String getStatus() {
        if (availableQuantity > 0) {
            return "Còn sách";
        }
        return "Hết sách";
    }

    // Hiển thị thông tin sách
    @Override
    public String toString() {
        return String.format(
                "%-6s %-25s %-20s %-15s %-15s %-6d %-5d %-5d %-5s %-10s",
                id,
                title,
                author,
                category,
                publisher,
                publishYear,
                totalQuantity,
                availableQuantity,
                shelfLocation,
                getStatus());
    }

}