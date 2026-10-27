package dsa.arrayprograms;

import java.util.HashSet;

public class FindDuplicates {

    public static boolean containsDuplicate(int[] nums) {

        HashSet<Integer> hashSet=new HashSet<>();

        for(int num:nums){
            if(!hashSet.contains(num)){
                hashSet.add(num);
            }
            else{
                return true;
            }
        }


        return false;

    }

    public static void main(String[] args){

        int[] nums = {1, 2, 3, 1};

        System.out.println(containsDuplicate(nums));


        System.out.println(containsDuplicate(new int[]{5, 5, 5, 5}));

        System.out.println(containsDuplicate(new int[]{1, 2, 3, 4}));


    }
}
