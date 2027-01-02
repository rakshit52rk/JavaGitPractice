package com.rakshit.javagitpractice.collections.list;
import java.util.ArrayList;
import java.util.Scanner;
public class reverseArrayList {
    public static void main(String [] args){
        System.out.println("enter the size of arraylist");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println("enter the elements of arraylist");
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
        int s=0;
        int e=n-1;
        while(s<e){
            int temp = arr.get(s);
            arr.set(s,arr.get(e));
            arr.set(e,temp);
            s++;
            e--;
        }
        System.out.println("Reversed new arrayList :"+ nums);
        System.out.println("Reversed arr arrayList :"+ arr);
    }
}
