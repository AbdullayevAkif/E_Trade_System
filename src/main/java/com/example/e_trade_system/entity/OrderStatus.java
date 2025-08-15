package com.example.e_trade_system.entity;

public enum OrderStatus {
    PENDING("Gözləyir"),
    CONFIRMED("Təsdiqləndi"),
    PROCESSING("İşlənir"),
    SHIPPED("Göndərildi"),
    DELIVERED("Çatdırıldı"),
    CANCELLED("Ləğv edildi");

    private String description;

    OrderStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
