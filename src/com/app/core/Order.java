package com.app.core;

public class Order {

    private int orderId;
    private String customerName;
    private double amount;
    private OrderStatus status;

    public Order(int orderId, String customerName, double amount, OrderStatus status) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.amount = amount;
        this.status = status;
    }

    public OrderStatus getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return "Order [orderId=" + orderId
                + ", customerName=" + customerName
                + ", amount=" + amount
                + ", status=" + status + "]";
    }
}