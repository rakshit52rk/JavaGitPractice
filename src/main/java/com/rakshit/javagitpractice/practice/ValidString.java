package com.rakshit.javagitpractice.practice;
import java.util.Scanner;
public class ValidString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        boolean found = false;
        try {
            for (int i =0;i<s.length();i++) {
                char ch=s.charAt(i);
                if (ch== 'a'|| ch == 'e' ||ch == 'i' || ch == 'o' || ch == 'u'
                        || ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') {
                    found =true;
                    break;
                }
            }
            if (!found) {
                throw new Exception("No vowel found");
            }
            System.out.println("it is a valid String");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
