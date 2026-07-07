package com.library.model;

import java.time.LocalDate;
import java.util.UUID;

public class BorrowOrder {

    public String orderId;
    public String userId;
    public String bookId;

    public LocalDate borrowDate;
    public LocalDate dueDate;
    public LocalDate returnDate;

    public boolean isReturned = false;

    public BorrowOrder(String userId, String bookId, int borrowDays) {

        this.orderId = UUID.randomUUID().toString().substring(0, 8);

        this.userId = userId;
        this.bookId = bookId;

        this.borrowDate = LocalDate.now();
        this.dueDate = borrowDate.plusDays(borrowDays);
    }
}