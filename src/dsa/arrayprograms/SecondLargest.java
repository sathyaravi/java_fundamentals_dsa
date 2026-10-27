package dsa.arrayprograms;

public class SecondLargest {
    public static int secondLargest(int[] nums) {
       int largest= Integer.MIN_VALUE;

       int secondLargest=Integer.MIN_VALUE;

       for(int i=0;i<nums.length;i++){

           if(nums[i]>largest){

               secondLargest=largest;

               largest=nums[i];
           } else if (nums[i]>secondLargest && nums[i]!=largest) {

               secondLargest=nums[i];
           }
       }

       return secondLargest;
    }

    public static void main(String[] args){

        System.out.println(secondLargest(new int[]{12, 35, 1, 10, 34, 1}));

        System.out.println(secondLargest(new int[]{15, 25, 15, 10, 24, 30}));
    }
}
