package com.library.model;

import java.time.LocalDate;
import java.util.UUID;

public class Penalty {

    // Mã phiếu phạt
    public String penaltyId;

    // Mã phiếu mượn
    public String orderId;

    // Mã người dùng
    public String userId;

    // Số tiền phạt
    public double amount;

    // Lý do phạt
    public String reason;

    // Ngày lập phiếu
    public LocalDate createdDate;

    // Đã thanh toán hay chưa
    public boolean isPaid;

    // Constructor
    public Penalty(String orderId,
                   String userId,
                   double amount,
                   String reason) {

        this.penaltyId = UUID.randomUUID().toString().substring(0, 8);

        this.orderId = orderId;

        this.userId = userId;

        this.amount = amount;

        this.reason = reason;

        this.createdDate = LocalDate.now();

        this.isPaid = false;

    }

    // Thanh toán tiền phạt
    public void pay() {

        isPaid = true;

    }

    @Override
    public String toString() {

        return String.format(
                "%-10s %-8s %-8s %,.0f VNĐ %-20s %-12s %-8s",
                penaltyId,
                orderId,
                userId,
                amount,
                reason,
                createdDate,
                isPaid ? "Đã đóng" : "Chưa");

    }

}