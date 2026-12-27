package com.rakshit.javagitpractice.practice;
import java.util.*;
public class ValidNumber {
    public static void main(String [] args){
       System.out.println("Enter the phone number to check wheather it is indian or not");
       Scanner sc = new Scanner (System.in);
       String number = sc.nextLine();
       String regex = "^(\\+91)?[6-9][0-9]{9}$";
// ^ represents the beginning of input.
// () is used to group a pattern , ? makes the group optional
// \\+ matches the literal + symbol.
// [] defines the allowed characters.
// [6-9] allows the first digit from 6 to 9.
// [0-9] allows any digit from 0 to 9.
// {9} specifies that the preceding pattern repeats exactly 9 times.
// $ represents the end of input
       if(number.matches(regex)){     // matches() is a predefined method of the String class
           System.out.println("It is an Indian phone number ");
       }
       else{
           System.out.println("It is not an Indian phone number ");
       }
    }
}
