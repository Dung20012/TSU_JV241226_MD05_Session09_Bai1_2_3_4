package com.example.role;

public enum ReservationStatus {
    PENDING,     // Đang chờ duyệt
    CONFIRMED,   // Đã được admin xác nhận
    CANCELLED,   // Đã hủy
    CHECKOUT     // Đã trả phòng
}
