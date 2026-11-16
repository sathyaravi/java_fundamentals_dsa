package dsa.arrayprograms;

import java.util.Arrays;

public class BinarySearchFirstLastIndex {

    public static void main(String[] args){

        int[] nums = {1, 2, 2, 2, 3, 4, 5};
        int target = 2;

        System.out.println(Arrays.toString(firstLastIndex(nums, target)));

// Expected output: [1, 3]
    }

    public static int[] firstLastIndex(int[] nums,int target) {

        int firstIndex = findFirst(nums, target);
        int lastIndex = findLast(nums, target);

        return new int[]{firstIndex, lastIndex};

    }

    private static int findFirst(int[] nums,int target) {


        int left = 0;
        int right = nums.length - 1;
        int index = -1;
        //find first occurence
        while (left <= right) {

            int mid = left + (right - left) / 2;
            if (nums[mid] >= target) {

                if (nums[mid] == target) {
                    index = mid;

                }

                right = mid - 1;
            }

                else {
                    left = mid + 1;
                }
            }
        return index;
        }





    private static int findLast(int[] nums,int target){


            int left=0;int right=nums.length-1;
            int index=-1;
            //find last occurence
            while(left<=right){

                int mid=left+(right-left)/2;
                if(nums[mid]<=target) {

                    if (nums[mid] == target) {
                        index = mid;
                    }
                        left = mid + 1;


                    } else {
                        right = mid - 1;
                    }
                }
        return index;
            }



   }

