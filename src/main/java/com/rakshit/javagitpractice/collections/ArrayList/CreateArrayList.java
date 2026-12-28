package com.rakshit.javagitpractice.collections.ArrayList;
import java.util.*;
public class CreateArrayList {
    public static void main(String [] args){
        System.out.println("Enter the size of arrayList");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Integer>arr = new ArrayList<>(n);
        System.out.println("Enter the elements of arrayList");
        for(int i =0 ; i<n ; i++){
            int num = sc.nextInt();
            arr.add(num);
        }
        System.out.println("array is directly printed with brackets"+arr);
        for(int j=0 ; j<n ; j++){
            System.out.print(" " + arr.get(j));
        }
        System.out.println(arr.get(n-1));
        sc.close();
    }
}
