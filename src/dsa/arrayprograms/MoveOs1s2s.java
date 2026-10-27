package dsa.arrayprograms;

import java.util.Arrays;

public class MoveOs1s2s {

    public static void main(String[] args){

        int[] nums = {2, 0, 1, 2, 1, 0, 0, 2, 1};

        int low=0;
        int mid=0;
        int high=nums.length-1;

        while(mid<=high){

            if(nums[mid]==0){
                int temp=nums[low];
                nums[low]=nums[mid];
                nums[mid]=temp;
                low++;
                mid++;
            }
            else if (nums[mid]==1){

                mid++;
            }

            else if(nums[mid]==2){

                int temp=nums[mid];

                nums[mid]=nums[high];

                nums[high]=temp;
                high--;
            }
        }

        System.out.println(Arrays.toString(nums));
    }
}
