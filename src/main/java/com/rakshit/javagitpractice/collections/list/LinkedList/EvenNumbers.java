package com.rakshit.javagitpractice.collections.list.LinkedList;
import java.util.List;
import java.util.LinkedList;
import java.util.Scanner;
public class EvenNumbers {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements ");
        int n= sc.nextInt();
        System.out.println("Enter the elements in the linkedlist ");
    List<Integer>ll = new LinkedList<>();
    for(int i=0 ;i<n;i++){
        ll.add(sc.nextInt());
    }
        System.out.println("LinkedList :"+ll);
    int i=0;
    while(i<ll.size()){
        if(ll.get(i)%2==0){
            ll.remove(i);
        }
        else{
            i++;
        }
    }
    System.out.println("LinkedList after removing of even numbers :"+ll);
    }
}