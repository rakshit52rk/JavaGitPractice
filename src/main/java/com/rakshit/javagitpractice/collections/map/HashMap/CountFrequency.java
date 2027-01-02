package com.rakshit.javagitpractice.collections.map;
import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;

class  Count{
    public Map<Integer,Integer> count(List<Integer> arr){
        Map<Integer,Integer>mpp = new HashMap<>();
        for(int i : arr){
            // Get the current frequency of i (0 if it is not present)
            // Increase the frequency by 1 and store it back in the map
            mpp.put(i , mpp.getOrDefault(i,0)+1);
        }
        //     System.out.println(mpp);
        return mpp;
    }
}
public class CountFrequency {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of arrayList");
        int n = sc.nextInt();
        List<Integer>arr = new ArrayList<>(n);
        System.out.println("Enter the elements in the arrayList");
        for (int i=0;i<n;i++){
            arr.add(sc.nextInt());
        }
        Count c = new Count();
        Map<Integer,Integer>result = c.count(arr);
        System.out.println(result);
        HighestFrequency f = new HighestFrequency();
        f.findHighestFrequency(result);
        sc.close();
    }
}
