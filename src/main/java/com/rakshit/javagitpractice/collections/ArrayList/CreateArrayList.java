package com.rakshit.javagitpractice.collections.ArrayList;
import java.util.*;
public class CreateArrayList {
    public static void main(String [] args){

        List<Integer>nums = new ArrayList<>();
        nums.add(11);
        nums.add(22);
        nums.add(33);
        nums.add(44);
        nums.add(55);
        System.out.println("Initially array nums is "+ nums);
        System.out.println("the size of ArrayList is "+ nums.size());
        nums.set(0,00);
        nums.remove(4);
        System.out.println("The updated nums ArrayList is "+ nums);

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
