package dsa.hashmap;

import java.util.HashMap;

public class TwoSum {
    public static void main(String[] args){

        int[] nums={3,2,4};

        int target=6;

        HashMap<Integer,Integer> hashMap=new HashMap<>();

        for(int i=0;i<nums.length;i++){

            int complement=target-nums[i];

            if(hashMap.containsKey(complement)){

                System.out.println(hashMap.get(complement)+","+i);

            }
            hashMap.put(nums[i],i);
        }
    }
}
