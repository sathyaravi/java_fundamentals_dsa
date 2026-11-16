package dsa.arrayprograms;

public class SearchInArrayWithDuplicates {
    public static void main(String[] args){
        int[] nums = {2, 5, 6, 1 , 0, 1, 2};
        int target = 0;

// Expected output: true

        System.out.println(findTarget(nums,target));
    }

    private static boolean findTarget(int[] nums,int target){
        int left=0;
        int right=nums.length-1;
        while(left<=right){

            int mid=left+(right-left)/2;
            if (nums[left] == nums[mid] && nums[mid] == nums[right]) {
                left++;
                right--;
            }
            if(nums[mid]==target){

                return true;
            }
            //to identify the left of the array is sorted

            else if(nums[left]<=nums[mid]){
                //check if the target lies within the sorted left half
                if(target >= nums[left] && target < nums[mid]){
                    right=mid-1;
                }
                else{
                    left=mid+1;
                }
            }

            //to identify the right of the array is sorted

            else {
                //check if the target lies within the sorted right half
                if (target > nums[mid] && target <= nums[right]) {

                        left=mid+1;

                } else {

                        right=mid-1;
                }
            }

        }


        return false;
    }
}
