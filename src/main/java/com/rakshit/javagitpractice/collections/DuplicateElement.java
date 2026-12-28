package com.rakshit.javagitpractice.collections;
import java.util.*;
public class DuplicateElement {
    public static void main(String [] args){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter the size of arrayList ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter the elements of array");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        HashSet<Integer>set = new HashSet<>();
        System.out.print("Duplicate elements are : ");
        for(int i : arr){
            if(!set.add(i)){
                System.out.print("  "+ i);
            }
        }
        sc.close();
    }
}