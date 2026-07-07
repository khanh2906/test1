package com.library.service;

import com.library.config.DatabaseContext;
import com.library.model.Book;
import com.library.model.BorrowOrder;

public class LibraryService {

    private DatabaseContext db = DatabaseContext.getInstance();

    public void updateBookStock(String bookId, int amount) {

        Book book = db.books.get(bookId);

        if (book != null) {
            book.availableQuantity += amount;
        }
    }

    public BorrowOrder createOrder(String userId, String bookId, int days) {

        BorrowOrder order = new BorrowOrder(userId, bookId, days);

        db.orders.add(order);

        return order;
    }

    public BorrowOrder findActiveOrder(String userId, String bookId) {

        for (BorrowOrder order : db.orders) {

            if (order.userId.equals(userId)
                    && order.bookId.equals(bookId)
                    && !order.isReturned) {

                return order;
            }
        }

        return null;
    }
}