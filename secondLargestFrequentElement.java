package Leetcode;

import java.util.HashMap;

public class secondLargestFrequentElement {
    public static void main(String[] args) {
        int[] arr  = {2,3,4,5,2,3,1,3,3};

        //Using Hashmap.
        HashMap<Integer,Integer> map = new HashMap<>();

        //Adding elements in Hashmap.
        for(int num : arr){
            map.put(num,map.getOrDefault(num,0)+1);
        }

        // Assuming both max and second max = 0;
        int max = 0, secMax = 0;

        for(int freq : map.values()){
            if (freq > max){
                max = freq;
            }
        }

        for (int freq: map.values()){
            if (freq > secMax && freq < max){
                secMax = freq;
            }
        }

        int answer = 0;

        for (int key : map.keySet()){
            if (map.get(key) == secMax){
                answer = key;
            }
        }

        System.out.println(answer);


    }
}
