package com.library.model;

public class User {

    // Mã sinh viên hoặc mã cán bộ
    public String id;

    // Họ và tên
    public String fullName;

    // Vai trò: STUDENT hoặc TEACHER
    public String role;

    // Email
    public String email;

    // Số điện thoại
    public String phone;

    // Trạng thái tài khoản
    // ACTIVE hoặc LOCKED
    public String status;

    // Constructor
    public User(String id,
                String fullName,
                String role,
                String email,
                String phone,
                String status) {

        this.id = id;
        this.fullName = fullName;
        this.role = role;
        this.email = email;
        this.phone = phone;
        this.status = status;
    }

    // Kiểm tra tài khoản có hoạt động không
    public boolean isActive() {
        return status.equalsIgnoreCase("ACTIVE");
    }

    // Sinh viên được mượn tối đa 3 cuốn
    // Giảng viên được mượn tối đa 10 cuốn
    public int getMaxBorrowBooks() {

        if (role.equalsIgnoreCase("TEACHER")) {
            return 10;
        }

        return 3;
    }

    // Thời gian mượn
    public int getMaxBorrowDays() {

        if (role.equalsIgnoreCase("TEACHER")) {
            return 30;
        }

        return 7;
    }

    @Override
    public String toString() {

        return String.format(
                "%-6s %-25s %-10s %-25s %-12s %-8s",
                id,
                fullName,
                role,
                email,
                phone,
                status);

    }

}