package com.library.facade;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import com.library.config.DatabaseContext;
import com.library.model.Book;
import com.library.model.BorrowOrder;
import com.library.model.User;
import com.library.service.LibraryService;
import com.library.strategy.PenaltyStrategy;
import com.library.strategy.PenaltyStrategyFactory;

public class LibraryFacade {

    private DatabaseContext db = DatabaseContext.getInstance();
    private LibraryService libraryService = new LibraryService();

    // Mượn sách
    public boolean borrowBook(String userId, String bookId, int days) {

        User user = db.users.get(userId);
        Book book = db.books.get(bookId);

        if (user == null || book == null) {

            System.out.println("Thông tin người dùng hoặc sách không tồn tại.");
            return false;

        }

        if (book.availableQuantity <= 0) {

            System.out.println("Sách đã hết.");
            return false;

        }

        libraryService.createOrder(userId, bookId, days);
        libraryService.updateBookStock(bookId, -1);

        System.out.println("----------------------------------");
        System.out.println("Mượn sách thành công");
        System.out.println("Người mượn : " + user.fullName);
        System.out.println("Tên sách   : " + book.title);
        System.out.println("Hạn trả    : " + LocalDate.now().plusDays(days));

        return true;
    }

    // Trả sách
    public void returnBook(String userId,
                           String bookId,
                           LocalDate actualReturnDate) {

        BorrowOrder order =
                libraryService.findActiveOrder(userId, bookId);

        if (order == null) {

            System.out.println("Không tìm thấy phiếu mượn.");
            return;

        }

        order.returnDate = actualReturnDate;
        order.isReturned = true;

        libraryService.updateBookStock(bookId, 1);

        System.out.println("----------------------------------");
        System.out.println("Trả sách thành công");

        if (actualReturnDate.isAfter(order.dueDate)) {

            long overdue =
                    ChronoUnit.DAYS.between(order.dueDate,
                                            actualReturnDate);

            User user = db.users.get(userId);

            PenaltyStrategy strategy =
                    PenaltyStrategyFactory.getStrategy(user.role);

            double fine =
                    strategy.calculatePenalty(overdue);

            System.out.println("Quá hạn : " + overdue + " ngày");
            System.out.println("Tiền phạt : "
                    + String.format("%,.0f", fine)
                    + " VNĐ");

        } else {

            System.out.println("Không bị phạt.");

        }

    }

}