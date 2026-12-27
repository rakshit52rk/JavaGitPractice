package com.rakshit.javagitpractice.basics;
import java.util.*;
public class reverseString {
    public static void main(String [] args){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the valid string");
    String s = sc.nextLine();
    char [] arr = s.toCharArray();// making character array because array string is
        // immutable but array is mutable and character array will directly change it into individual characters.
    int start=0;
    int end=s.length()-1;
    while(start<end){
        char temp = arr[start];
        arr[start] = arr[end];
        arr[end] = temp;
        start++;
        end--;
    }
    System.out.println(new String(arr)); //new String(arr) converts the character array back into a String.
    }
}
