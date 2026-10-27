package dsa.arrayprograms;

import java.util.Arrays;

public class UniqueElements {

    public static void main(String[] args){

        int[] nums =  {7, 7, 7, 7};

        int i=0;


        for(int j=1;j< nums.length;j++){

            if(nums[j]!=nums[i]){
                i++;
                nums[i]=nums[j];
            }

        }
        i++;

        System.out.println("New length = " +i);
        for (int k = 0; k <i; k++) {
            System.out.print(nums[k] + " ");
        }
    }
}
