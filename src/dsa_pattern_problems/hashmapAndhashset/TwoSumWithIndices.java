package dsa_pattern_problems.hashmapAndhashset;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class TwoSumWithIndices {
    public static void main(String[] args) {

        int[] arr={2, 3, 4, 5, 6, 7, 11, 15};

        int target = 9;

        List<int[]> allPairs = pairs(arr, target);

        // Loop through and cleanly print every array pair found
        for (int[] pair : allPairs) {
            System.out.println(Arrays.toString(pair));
        }

    }

    public static List<int[]> pairs(int[]arr, int target){

        HashMap<Integer,Integer> map = new HashMap<>();

        List<int[]> result = new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            int complement=target-arr[i];
            if(map.containsKey(complement)){

                result.add(new int[]{map.get(complement),i});
            }

            map.put(arr[i],i);

        }
    return result;

    }
}
