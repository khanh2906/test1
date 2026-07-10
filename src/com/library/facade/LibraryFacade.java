package com.library.facade;

import com.library.service.LibraryService;

public class LibraryFacade {

    private LibraryService service = new LibraryService();

    // =========================
    // QUẢN LÝ SÁCH
    // =========================

    public void showBooks() {
        service.showBooks();
    }

    public void addBook() {
        service.addBook();
    }

    public void updateBook() {
        service.updateBook();
    }

    public void deleteBook() {
        service.deleteBook();
    }

    // =========================
    // QUẢN LÝ ĐỘC GIẢ
    // =========================

    public void showUsers() {
        service.showUsers();
    }

    public void addUser() {
        service.addUser();
    }

    public void changeUserStatus() {
        service.changeUserStatus();
    }

    // =========================
    // NGHIỆP VỤ
    // =========================

    public void borrowBook() {
        service.borrowBook();
    }

    public void returnBook() {
        service.returnBook();
    }

    public void searchBook() {
        service.searchBook();
    }

    public void showOrders() {
        service.showOrders();
    }

    public void showPenalties() {
        service.showPenalties();
    }

    // =========================
    // THỐNG KÊ
    // =========================

    public void statistics() {
        service.statistics();
    }

    public void report() {
        service.report();
    }

}