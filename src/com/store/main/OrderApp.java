package com.store.main;

import com.store.order.*;
import java.util.ArrayList;
import java.util.Iterator;

public class OrderApp {

    public static void main(String[] args) {

        ArrayList<Order> orders = new ArrayList<>();

        orders.add(new OnlineOrder(101, 250.50));
        orders.add(new OnlineOrder(102, 499.99));
        orders.add(new OnlineOrder(103, 120.00));

        // Simulate order processing and payment
        for (Order order : orders) {
            order.processOrder();
            if (order instanceof OnlineOrder) {
                ((OnlineOrder) order).pay();
            }
        }

        // Iterator traversal
        Iterator<Order> iterator = orders.iterator();

        while (iterator.hasNext()) {
            Order order = iterator.next();
            System.out.println(order.getOrderSummary());

            if (order.getStatus() == OrderStatus.CANCELLED) {
                iterator.remove();
            }
        }
    }
}
