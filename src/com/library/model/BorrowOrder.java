package com.library.model;

import java.time.LocalDate;
import java.util.UUID;

public class BorrowOrder {

    // Mã phiếu mượn
    public String orderId;

    // Mã người mượn
    public String userId;

    // Mã sách
    public String bookId;

    // Ngày mượn
    public LocalDate borrowDate;

    // Hạn trả
    public LocalDate dueDate;

    // Ngày trả thực tế
    public LocalDate returnDate;

    // Trạng thái:
    // BORROWING
    // RETURNED
    // OVERDUE
    public String status;

    // Tiền phạt
    public double fine;

    // Tình trạng sách khi trả
    public String bookCondition;

    // Ghi chú
    public String note;

    // Constructor
    public BorrowOrder(String userId,
                       String bookId,
                       int borrowDays) {

        this.orderId = UUID.randomUUID().toString().substring(0, 8);

        this.userId = userId;

        this.bookId = bookId;

        this.borrowDate = LocalDate.now();

        this.dueDate = borrowDate.plusDays(borrowDays);

        this.returnDate = null;

        this.status = "BORROWING";

        this.fine = 0;

        this.bookCondition = "GOOD";

        this.note = "";
    }

    // Đánh dấu đã trả
    public void returnBook(LocalDate actualReturnDate,
                           double fine,
                           String condition,
                           String note) {

        this.returnDate = actualReturnDate;

        this.fine = fine;

        this.bookCondition = condition;

        this.note = note;

        if (actualReturnDate.isAfter(dueDate)) {

            this.status = "OVERDUE";

        } else {

            this.status = "RETURNED";

        }

    }

    // Kiểm tra đang mượn
    public boolean isBorrowing() {

        return status.equals("BORROWING");

    }

    @Override
    public String toString() {

        return String.format(
                "%-10s %-6s %-6s %-12s %-12s %-12s %-10s %,.0f",
                orderId,
                userId,
                bookId,
                borrowDate,
                dueDate,
                returnDate == null ? "-" : returnDate.toString(),
                status,
                fine);

    }

}