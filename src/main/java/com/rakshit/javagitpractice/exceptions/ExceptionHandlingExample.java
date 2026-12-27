package com.rakshit.javagitpractice.exceptions;
import java.util.Scanner;
public class ExceptionHandlingExample {
    public static void main(String[] args) {
        System.out.println("Enter the price of the product");
        Scanner sc = new Scanner(System.in);
        int price = sc.nextInt();
        if(price <0){
            throw new invalidPriceException("The price is invalid ");
        }
    }
    }
class invalidPriceException extends RuntimeException{
    public invalidPriceException (String message){
        super(message);
    }
}