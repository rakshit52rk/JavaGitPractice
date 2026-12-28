package com.rakshit.javagitpractice.collections.ArrayList;
import java.util.*;
public class reverseArrayList {
    public static void main(String [] args){
        System.out.println("enter the size of arraylist");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Integer>arr = new ArrayList<>(n);
        for(int i = 0 ; i < n ; i++){
            int num = sc.nextInt();
            arr.add(num);
        }
        System.out.println("Original ArrayList :"+ arr);
       // Collections.reverse(arr);
        ArrayList<Integer>nums = new ArrayList<>();
        for(int i=n-1;i>=0;i--){
            nums.add(arr.get(i));
        }
        System.out.println("Reversed arrayList :"+ nums);
    }
}
