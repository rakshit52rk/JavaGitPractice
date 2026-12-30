package com.rakshit.javagitpractice.collections.Set;
import java.util.List;
import java.util.Set;
import java.util.HashSet;
class  dsf{
    public void foundDuplicate(int[] arr){
        Set<Integer> set = new HashSet<>();
        for(int i : arr){
            if(!set.add(i)){
                System.out.println("Found duplicate :" + i);
                return;
            }
        }
    }
}
public class FirstRepeatedElement {
    public static void main(String [] args){
        int arr[] = {10,20,30,40,50,60, 20 ,70,80,100,80,100};
        dsf d = new dsf();
        d.foundDuplicate(arr);
    }
}
