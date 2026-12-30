package com.rakshit.javagitpractice.collections.Set;
import java.util.Set;
import java.util.HashSet;
//     Your class name should follow PascalCase.
       class FindNumber{
           public void find(int [] arr, int n){
               Set<Integer>set = new HashSet<>();
               // add elements in the HashSet from array
               for(int i : arr){
                   set.add(i);
               }
               // find missing number
               for(int j=1 ;j<=n;j++){
                   if(!set.contains(j)){
                       System.out.println("Missing number is :" + j);
                    //   return ;
                   }
               }
           }
}
public class MissingNumber {
    public static void main(String [] args){
        int [] arr = {1,3,3,4,5,7,9,9};
        FindNumber f = new FindNumber();
        f.find(arr , 8);
    }
}
