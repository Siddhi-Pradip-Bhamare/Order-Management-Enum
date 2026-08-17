package com.app.tester;

import com.app.core.Order;
import com.app.core.OrderStatus;

public class TestFunctionality {

    public static void main(String[] args) {

        Order ord1 = new Order(1, "sidd", 500.0, OrderStatus.SHIPPED);
        Order ord2 = new Order(2, "shreyaa", 750.0, OrderStatus.CONFIRMED);
        Order ord3 = new Order(3, "nidhii", 1200.0, OrderStatus.DELIVERED);

        processOrder(ord1);
        processOrder(ord2);
        processOrder(ord3);

        // values() - display all available order statuses
        System.out.println("\nAll Order Statuses:");

        for (OrderStatus status : OrderStatus.values()) {
            System.out.println(status);
        }

        // valueOf() - convert String into enum constant
        String statusName = "PENDING";
        OrderStatus status = OrderStatus.valueOf(statusName);

        System.out.println("\nConverted Status: " + status);
    }

    public static void processOrder(Order order) {

        System.out.println(order);

        switch (order.getStatus()) {

        case PENDING:
            System.out.println("Order is pending!!");
            break;

        case CONFIRMED:
            System.out.println("Order is confirmed!!");
            break;

        case SHIPPED:
            System.out.println("Order is shipped!!");
            break;

        case DELIVERED:
            System.out.println("Order is delivered!!");
            break;

        case CANCELLED:
            System.out.println("Order is cancelled!!");
            break;
        }

        System.out.println("----------------------");
    }
}