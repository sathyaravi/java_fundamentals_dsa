package dsa.arrayprograms;

import java.util.Arrays;

public class MoveNegativeNumbers {
    public static void main(String[] args){

        int[] nums = {3, -1, 4, -5, 2, -8, 6};

        int left=0;int right=nums.length-1;

        while(left<=right){

            if(nums[left]<0){

                left++;
            }
            else if(nums[right]>=0){
                right--;
            }

            else{

                int temp=nums[left];

                nums[left]=nums[right];

                nums[right]=temp;

                left++;right--;



            }
            }

        System.out.println(Arrays.toString(nums));
    }
}
