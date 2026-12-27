package com.rakshit.javagitpractice.basics;
import java.util.*;
public class ReverseNumber {
    public static void main(String [] args){
        System.out.println("Enter the number to reverse ");
        Scanner sc = new Scanner (System.in);
        int number = sc.nextInt();
        int rem = 0;
        int reverse = 0;
        while(number != 0){
            rem = number % 10;
            reverse = reverse * 10 + rem;
            number = number /10 ;
        }
        System.out.println("The reverse number is :"+ reverse);
    }
}
