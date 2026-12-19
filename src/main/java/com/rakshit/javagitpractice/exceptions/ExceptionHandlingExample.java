package com.rakshit.javagitpractice.exceptions;

public class ExceptionHandlingExample {
    public static void main(String[] args) {
        int availableStock = 15;
        int orderQuantity = 10;
        try {
            System.out.println("Welcome to Online Shopping");
            if (orderQuantity > availableStock) {
                throw new IllegalArgumentException(
                        "Sorry! Only " + availableStock + " items are available."
                );
            }
            availableStock = availableStock - orderQuantity;
            System.out.println("Order placed successfully");
            System.out.println("Remaining stock  : " + availableStock);
        }
        catch (IllegalArgumentException e) {
            System.out.println("Order Failed : " + e.getMessage());
        }
        finally {
            System.out.println("Thank you for shopping");
        }
    }
}
