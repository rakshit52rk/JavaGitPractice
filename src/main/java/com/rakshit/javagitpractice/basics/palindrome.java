package com.rakshit.javagitpractice.basics;
import java.util.*;
public class palindrome {
    public static void main(String[] args){
        System.out.println("Enter the name to check wheather it is palindrome or not");
        Scanner sc = new Scanner (System.in);
        String s = sc.nextLine();
        s=s.toLowerCase();
        int start = 0;
        int end = s.length()-1;
     //   char [] arr = s.toCharArray();
        while(start<end){
            if(s.charAt(start)!=s.charAt(end)){ // CharAt[] it is used to access a character at a particular index
                System.out.println("The string is not a palindrome ");
                return;
            }
            else{
                start++;
                end--;
            }
        }
        System.out.println("The string is a palindrome ");
    }
}
