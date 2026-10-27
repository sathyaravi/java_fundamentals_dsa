package dsa.arrayprograms;

import java.util.Arrays;
import java.util.HashMap;

public class TwoSumUsingHashMap {

    public static int[] twoSum(int[] nums, int target) {

        HashMap<Integer,Integer> hashMap=new HashMap<>();

        for (int i=0; i<nums.length;i++){

            int complement=target-nums[i];

            if(hashMap.containsKey(complement)){

                return new int[]{hashMap.get(complement),i};
            }
            hashMap.put(nums[i],i);
        }
    return new int[]{-1,-1};
    }

    public static void main(String[] args) {
        int[] nums = {2, 11, 7, 15};
        int target = 9;

        System.out.println(Arrays.toString(twoSum(nums, target)));
    }
}
