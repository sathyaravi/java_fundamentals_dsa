package dsa.arrayprograms;

public class MinPositiveSumSubArray {

    public static void main(String[] args){

        int[] nums={1,2,3,4};
        int l=2;
        int r=4;


        int minPositivesum= Integer.MAX_VALUE;


        for(int k=l;k<=r;k++){

            int windowSum=0;

            for(int j=0;j<=k-1;j++){

                windowSum+=nums[j];
            }

            if(windowSum>0){

                minPositivesum=Math.min(minPositivesum,windowSum);
            }

        for(int i=k;i<nums.length;i++){

            windowSum+=nums[i]-nums[i-k];

            if(windowSum>0){

                minPositivesum=Math.min(minPositivesum,windowSum);
            }

        }

        }

    if(minPositivesum == Integer.MAX_VALUE){

        System.out.println(-1);
    }
    else {

        System.out.println(minPositivesum);
    }



    }
}
