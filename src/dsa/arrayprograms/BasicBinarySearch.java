package dsa.arrayprograms;

public class BasicBinarySearch {

    public static void main(String[] args){

        int[] nums = {1, 3, 5, 7, 9, 11};
        int target = 7;
        System.out.println(findIndex(nums,target));
// Expected output: 3
    }

    public static int findIndex(int[] nums,int target){

        int left=0;int right=nums.length-1;

        while(left<=right){
            int mid=left+(right-left)/2;
            if(nums[mid]<target){

                left=mid+1;

            }

            else if(nums[mid]==target){

               return mid;
            }

            else{

                right=mid-1;
            }
        }

    return -1;
    }
}
