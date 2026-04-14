package Leetcode;

import java.util.HashMap;

public class IntegerFrequency {
    public static void main(String[] args) {
        int[] arr  = {23,43,56,23,56,33,43};
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int num : arr){
            map.put(num,map.getOrDefault(num, 0)+1);
        }

        System.out.println(map);

        int maxFreq = 0;
        int minFreq = Integer.MAX_VALUE;

        int most =0;
        int least = 0;

        for (int key : map.keySet()){
            int freq = map.get(key);

            if(freq > maxFreq){
                maxFreq = freq;
                most = key;
            }
            if (freq < minFreq ) {
                minFreq = freq;
                least = key;
            }
        }


        System.out.println("Most Frequent: " + most);
        System.out.println("Least Frequent: " + least);
    }
}
