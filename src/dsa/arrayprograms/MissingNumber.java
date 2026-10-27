package dsa.arrayprograms;

public class MissingNumber {

    public static void main(String[] args){

        int[] nums={3,0,1};



        int n= nums.length;

        int missingNumber=0;

        int actualSum=0;

        for(int i=0;i<nums.length;i++){

            actualSum+=nums[i];
        }


        int expectedSum=n*(n+1)/2;



        missingNumber=expectedSum-actualSum;

        System.out.println("Missing Number:"+missingNumber);




    }
}
