package com.rakshit.javagitpractice.collections.ArrayList;
import java.util.*;
public class LargestNumber {
    public static void main(String [] args){
        System.out.println("enter the size of arraylist");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Integer>arr = new ArrayList<>();
        System.out.println("Enter the elements of arrayList");
        for (int i=0 ; i<n; i++){
            arr.add(sc.nextInt());
        }
        Collections.sort(arr);
        System.out.println(arr);
        //  .get is used to retrieve an element from an arraylist using its index
        System.out.println("Largest element in the ArrayList is : " + arr.get(arr.size()-1));
        System.out.println("Smallest element in the ArrayList is : " + arr.get(0));
    }
}
//add()	Add an element
//contains()	Check whether an element exists
//remove()	Remove an element
//size()	Get the number of elements
//get()	Access an element