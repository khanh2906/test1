package com.library.service;

import java.time.LocalDate;
import java.util.Scanner;

import com.library.config.DatabaseContext;
import com.library.model.Book;
import com.library.model.BorrowOrder;
import com.library.model.Penalty;
import com.library.model.User;

public class LibraryService {

    private DatabaseContext db = DatabaseContext.getInstance();

    private Scanner scanner = new Scanner(System.in);

    // ============================
    // HIỂN THỊ DANH SÁCH SÁCH
    // ============================

    public void showBooks() {

        System.out.println("\n===================== DANH SÁCH SÁCH =====================");

        System.out.printf("%-6s %-22s %-15s %-12s %-8s %-8s %-8s %-10s\n",
                "Mã",
                "Tên sách",
                "Tác giả",
                "Thể loại",
                "Tổng",
                "Còn",
                "Kệ",
                "Trạng thái");

        System.out.println("-------------------------------------------------------------------------------");

        for (Book book : db.books.values()) {

            System.out.printf(
                    "%-6s %-22s %-15s %-12s %-8d %-8d %-8s %-10s\n",
                    book.id,
                    book.title,
                    book.author,
                    book.category,
                    book.totalQuantity,
                    book.availableQuantity,
                    book.shelfLocation,
                    book.getStatus());

        }

    }

    // ============================
    // THÊM SÁCH
    // ============================

    public void addBook() {

        System.out.println("\n========== THÊM SÁCH ==========");

        System.out.print("Mã sách: ");
        String id = scanner.nextLine();

        if (db.books.containsKey(id)) {

            System.out.println("Mã sách đã tồn tại.");

            return;

        }

        System.out.print("Tên sách: ");
        String title = scanner.nextLine();

        System.out.print("Tác giả: ");
        String author = scanner.nextLine();

        System.out.print("Thể loại: ");
        String category = scanner.nextLine();

        System.out.print("Nhà xuất bản: ");
        String publisher = scanner.nextLine();

        System.out.print("Năm xuất bản: ");
        int year = Integer.parseInt(scanner.nextLine());

        System.out.print("Tổng số lượng: ");
        int total = Integer.parseInt(scanner.nextLine());

        System.out.print("Vị trí kệ: ");
        String shelf = scanner.nextLine();

        Book book = new Book(
                id,
                title,
                author,
                category,
                publisher,
                year,
                total,
                total,
                shelf);

        db.books.put(id, book);

        System.out.println("\nThêm sách thành công.");

    }

    // ============================
    // SỬA SÁCH
    // ============================

    public void updateBook() {

        System.out.print("\nNhập mã sách: ");

        String id = scanner.nextLine();

        Book book = db.books.get(id);

        if (book == null) {

            System.out.println("Không tìm thấy sách.");

            return;

        }

        System.out.print("Tên mới: ");
        book.title = scanner.nextLine();

        System.out.print("Tác giả mới: ");
        book.author = scanner.nextLine();

        System.out.print("Thể loại mới: ");
        book.category = scanner.nextLine();

        System.out.print("Nhà xuất bản mới: ");
        book.publisher = scanner.nextLine();

        System.out.print("Năm xuất bản mới: ");
        book.publishYear = Integer.parseInt(scanner.nextLine());

        System.out.print("Tổng số lượng mới: ");
        book.totalQuantity = Integer.parseInt(scanner.nextLine());

        System.out.print("Số lượng còn: ");
        book.availableQuantity = Integer.parseInt(scanner.nextLine());

        System.out.print("Kệ sách: ");
        book.shelfLocation = scanner.nextLine();

        System.out.println("\nCập nhật thành công.");

    }

    // ============================
    // XÓA SÁCH
    // ============================

    public void deleteBook() {

        System.out.print("\nNhập mã sách: ");

        String id = scanner.nextLine();

        if (db.books.remove(id) != null) {

            System.out.println("Đã xóa sách.");

        } else {

            System.out.println("Không tìm thấy sách.");

        }

    }
    // ============================
    // HIỂN THỊ DANH SÁCH NGƯỜI DÙNG
    // ============================

    public void showUsers() {

        System.out.println("\n================ DANH SÁCH ĐỘC GIẢ ================");

        System.out.printf("%-6s %-25s %-10s %-25s %-12s %-10s\n",
                "Mã",
                "Họ tên",
                "Vai trò",
                "Email",
                "Điện thoại",
                "Trạng thái");

        System.out.println("---------------------------------------------------------------------------------------------");

        for (User user : db.users.values()) {

            System.out.println(user);

        }

    }

    // ============================
    // THÊM NGƯỜI DÙNG
    // ============================

    public void addUser() {

        System.out.println("\n========== THÊM ĐỘC GIẢ ==========");

        System.out.print("Mã độc giả: ");
        String id = scanner.nextLine();

        if (db.users.containsKey(id)) {

            System.out.println("Mã đã tồn tại.");

            return;

        }

        System.out.print("Họ tên: ");
        String name = scanner.nextLine();

        System.out.print("Vai trò (STUDENT/TEACHER): ");
        String role = scanner.nextLine().toUpperCase();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Điện thoại: ");
        String phone = scanner.nextLine();

        User user = new User(
                id,
                name,
                role,
                email,
                phone,
                "ACTIVE");

        db.users.put(id, user);

        System.out.println("\nThêm độc giả thành công.");

    }

    // ============================
    // KHÓA / MỞ KHÓA TÀI KHOẢN
    // ============================

    public void changeUserStatus() {

        System.out.print("\nNhập mã độc giả: ");

        String id = scanner.nextLine();

        User user = db.users.get(id);

        if (user == null) {

            System.out.println("Không tìm thấy.");

            return;

        }

        if (user.status.equals("ACTIVE")) {

            user.status = "LOCKED";

            System.out.println("Đã khóa tài khoản.");

        } else {

            user.status = "ACTIVE";

            System.out.println("Đã mở khóa tài khoản.");

        }

    }

    // ============================
    // TÌM KIẾM SÁCH
    // ============================

    public void searchBook() {

        System.out.println("\n========== TÌM KIẾM ==========");

        System.out.println("1. Theo tên");

        System.out.println("2. Theo tác giả");

        System.out.println("3. Theo thể loại");

        System.out.print("Lựa chọn: ");

        int choice = Integer.parseInt(scanner.nextLine());

        System.out.print("Từ khóa: ");

        String keyword = scanner.nextLine().toLowerCase();

        boolean found = false;

        for (Book book : db.books.values()) {

            boolean match = false;

            switch (choice) {

                case 1:

                    match = book.title.toLowerCase().contains(keyword);

                    break;

                case 2:

                    match = book.author.toLowerCase().contains(keyword);

                    break;

                case 3:

                    match = book.category.toLowerCase().contains(keyword);

                    break;

            }

            if (match) {

                found = true;

                System.out.println(book);

            }

        }

        if (!found) {

            System.out.println("Không tìm thấy sách.");

        }

    }
        // ============================
    // MƯỢN SÁCH
    // ============================

    public void borrowBook() {

        System.out.println("\n========== MƯỢN SÁCH ==========");

        System.out.print("Nhập mã độc giả: ");
        String userId = scanner.nextLine();

        User user = db.users.get(userId);

        if (user == null) {
            System.out.println("Không tìm thấy độc giả.");
            return;
        }

        if (!user.isActive()) {
            System.out.println("Tài khoản đã bị khóa.");
            return;
        }

        long borrowingCount = db.orders.stream()
                .filter(o -> o.userId.equals(userId) && o.isBorrowing())
                .count();

        if (borrowingCount >= user.getMaxBorrowBooks()) {
            System.out.println("Đã vượt số lượng sách được phép mượn.");
            return;
        }

        System.out.print("Nhập mã sách: ");
        String bookId = scanner.nextLine();

        Book book = db.books.get(bookId);

        if (book == null) {
            System.out.println("Không tìm thấy sách.");
            return;
        }

        if (!book.isAvailable()) {
            System.out.println("Sách đã hết.");
            return;
        }

        BorrowOrder order =
                new BorrowOrder(
                        userId,
                        bookId,
                        user.getMaxBorrowDays());

        db.orders.add(order);

        book.availableQuantity--;

        System.out.println("\n==============================");
        System.out.println("MƯỢN SÁCH THÀNH CÔNG");
        System.out.println("==============================");
        System.out.println("Phiếu mượn : " + order.orderId);
        System.out.println("Người mượn : " + user.fullName);
        System.out.println("Tên sách   : " + book.title);
        System.out.println("Ngày mượn  : " + order.borrowDate);
        System.out.println("Hạn trả    : " + order.dueDate);

    }

    // ============================
    // TRẢ SÁCH
    // ============================

    public void returnBook() {

        System.out.println("\n========== TRẢ SÁCH ==========");

        System.out.print("Mã độc giả: ");
        String userId = scanner.nextLine();

        System.out.print("Mã sách: ");
        String bookId = scanner.nextLine();

        BorrowOrder order = null;

        for (BorrowOrder o : db.orders) {

            if (o.userId.equals(userId)
                    && o.bookId.equals(bookId)
                    && o.isBorrowing()) {

                order = o;
                break;

            }

        }

        if (order == null) {

            System.out.println("Không tìm thấy phiếu mượn.");

            return;

        }

        Book book = db.books.get(bookId);

        User user = db.users.get(userId);

        LocalDate today = LocalDate.now();

        long overdueDays = 0;

        if (today.isAfter(order.dueDate)) {

            overdueDays =
                    java.time.temporal.ChronoUnit.DAYS
                            .between(order.dueDate, today);

        }

        double fine = 0;

        if (overdueDays > 0) {

            if (user.role.equalsIgnoreCase("TEACHER")) {

                fine = overdueDays * 2000;

            } else {

                fine = overdueDays * 5000;

            }

        }

        order.returnBook(
                today,
                fine,
                "GOOD",
                "");

        book.availableQuantity++;

        if (fine > 0) {

            Penalty penalty =
                    new Penalty(
                            order.orderId,
                            userId,
                            fine,
                            "Quá hạn " + overdueDays + " ngày");

            db.penalties.add(penalty);

        }

        System.out.println("\n==============================");
        System.out.println("TRẢ SÁCH THÀNH CÔNG");
        System.out.println("==============================");
        System.out.println("Người trả : " + user.fullName);
        System.out.println("Tên sách  : " + book.title);

        if (fine == 0) {

            System.out.println("Không bị phạt.");

        } else {

            System.out.println("Quá hạn : " + overdueDays + " ngày");
            System.out.printf("Tiền phạt : %,.0f VNĐ\n", fine);

        }

    }

    // ============================
    // HIỂN THỊ PHIẾU MƯỢN
    // ============================

    public void showOrders() {

        System.out.println("\n================ PHIẾU MƯỢN ================");

        System.out.printf("%-10s %-8s %-8s %-12s %-12s %-12s %-12s %-10s\n",
                "Mã PM",
                "ĐG",
                "Sách",
                "Mượn",
                "Hạn",
                "Trả",
                "Trạng thái",
                "Phạt");

        System.out.println("-------------------------------------------------------------------------------------");

        for (BorrowOrder order : db.orders) {

            System.out.println(order);

        }

    }
        // ============================
    // HIỂN THỊ PHIẾU PHẠT
    // ============================

    public void showPenalties() {

        System.out.println("\n================ DANH SÁCH PHIẾU PHẠT ================");

        if (db.penalties.isEmpty()) {

            System.out.println("Chưa có phiếu phạt.");

            return;

        }

        for (Penalty penalty : db.penalties) {

            System.out.println(penalty);

        }

    }

    // ============================
    // THỐNG KÊ
    // ============================

    public void statistics() {

        System.out.println("\n============== THỐNG KÊ ==============");

        System.out.println("Tổng đầu sách : " + db.books.size());

        System.out.println("Tổng độc giả : " + db.users.size());

        System.out.println("Tổng phiếu mượn : " + db.orders.size());

        System.out.println("Tổng phiếu phạt : " + db.penalties.size());

        double totalFine = 0;

        for (Penalty penalty : db.penalties) {

            totalFine += penalty.amount;

        }

        System.out.printf("Tổng tiền phạt : %,.0f VNĐ\n", totalFine);

    }

    // ============================
    // BÁO CÁO TOP SÁCH
    // ============================

    public void report() {

        System.out.println("\n============= BÁO CÁO =============");

        for (Book book : db.books.values()) {

            int borrowed =
                    book.totalQuantity - book.availableQuantity;

            System.out.printf("%-25s : %d lượt mượn\n",
                    book.title,
                    borrowed);

        }

    }

}