package com.rakshit.javagitpractice.collections.Set;
import java.util.Scanner;
import java.util.Set;
import java.util.HashSet;
class Elements{
    public void elements(int arr[] ){
        Set<Integer>set = new HashSet<>();// if arr is a Collection, such as an ArrayList it can be directly written as  Set<Integer>set = new HashSet<>(arr);
        for(int i : arr){
            set.add(i);
        }
        System.out.println("Unique elements are : "+ set);
    }
}
public class AllUniqueElements {
    // It is done using HashSet
    public static void main(String [] args){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter the size of arrayList ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter the elements of array");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        Elements e = new Elements();
        e.elements(arr);
        sc.close();
    }
}
// intersection of 2 sets or arrayLists
//              list1.retainAll(list2);