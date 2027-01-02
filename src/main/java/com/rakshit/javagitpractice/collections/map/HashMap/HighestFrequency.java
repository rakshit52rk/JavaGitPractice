package com.rakshit.javagitpractice.collections.map;
import java.util.HashMap;
import java.util.Map;

public class HighestFrequency {
    public int findHighestFrequency(Map<Integer,Integer>mpp) {
        int maxi = 0;
        int number = 0;
        for (Map.Entry<Integer, Integer> i: mpp.entrySet()) {
            if (i.getValue() > maxi) {
                maxi = i.getValue();
                number = i.getKey();
            }
        }
        System.out.println("Highest frequency number is " + number + " and its frequency is " + maxi);
        return number;
    }
}
//  Method	Purpose
//mpp.keySet()	  -   Access all keys
//mpp.values()	  -   Access all values
//mpp.entrySet()  -	  Access key-value pairs
//mpp.get(key)	  -   Get value using a key