package com.rakshit.javagitpractice.interfaces;

/**
 *
 */
public class InterfaceExample {
    public static void main(String[] args) {
        Order o = new OnlineOrder();
        o.placeOrder();
        o.cancelOrder();
        o.trackOrder();
    }
}
interface Order {
    void placeOrder();
    void cancelOrder();
    void trackOrder();
}
class OnlineOrder implements Order {
    @Override
    public void placeOrder() {
        System.out.println("Your food order has been placed");
    }
    @Override
    public void cancelOrder() {
        System.out.println("Your food order has been cancelled");
    }
    @Override
    public void trackOrder() {
        System.out.println("Your food is out for delivery");
    }
}
