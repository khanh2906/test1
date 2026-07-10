package com.library;

import java.util.Scanner;

import com.library.facade.LibraryFacade;

public class Main {

    public static void main(String[] args) {

        LibraryFacade library = new LibraryFacade();

        Scanner scanner = new Scanner(System.in);

        int choice;

        do {

            System.out.println();
            System.out.println("===========================================");
            System.out.println("      HỆ THỐNG QUẢN LÝ THƯ VIỆN");
            System.out.println("===========================================");

            System.out.println("===== QUẢN LÝ SÁCH =====");
            System.out.println("1. Hiển thị danh sách sách");
            System.out.println("2. Thêm sách");
            System.out.println("3. Sửa sách");
            System.out.println("4. Xóa sách");

            System.out.println();

            System.out.println("===== QUẢN LÝ ĐỘC GIẢ =====");
            System.out.println("5. Hiển thị danh sách độc giả");
            System.out.println("6. Thêm độc giả");
            System.out.println("7. Khóa/Mở khóa tài khoản");

            System.out.println();

            System.out.println("===== NGHIỆP VỤ =====");
            System.out.println("8. Mượn sách");
            System.out.println("9. Trả sách");
            System.out.println("10. Tìm kiếm sách");

            System.out.println();

            System.out.println("===== BÁO CÁO =====");
            System.out.println("11. Hiển thị phiếu mượn");
            System.out.println("12. Hiển thị phiếu phạt");
            System.out.println("13. Thống kê");
            System.out.println("14. Báo cáo");

            System.out.println();

            System.out.println("0. Thoát");

            System.out.println("===========================================");

            System.out.print("Nhập lựa chọn: ");

            try {

                choice = Integer.parseInt(scanner.nextLine());

            } catch (Exception e) {

                choice = -1;

            }

            switch (choice) {

                case 1:
                    library.showBooks();
                    break;

                case 2:
                    library.addBook();
                    break;

                case 3:
                    library.updateBook();
                    break;

                case 4:
                    library.deleteBook();
                    break;

                case 5:
                    library.showUsers();
                    break;

                case 6:
                    library.addUser();
                    break;

                case 7:
                    library.changeUserStatus();
                    break;

                case 8:
                    library.borrowBook();
                    break;

                case 9:
                    library.returnBook();
                    break;

                case 10:
                    library.searchBook();
                    break;

                case 11:
                    library.showOrders();
                    break;

                case 12:
                    library.showPenalties();
                    break;

                case 13:
                    library.statistics();
                    break;

                case 14:
                    library.report();
                    break;

                case 0:
                    System.out.println();
                    System.out.println("Cảm ơn bạn đã sử dụng hệ thống!");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ.");

            }

        } while (choice != 0);

        scanner.close();

    }

}