package dsa.arrayprograms;

public class SearchInSortedArray {

    public static void main(String[] args) {
        int[] nums = {4, 5, 6, 7, 0, 1, 2};
        int target = 0;

// Expected output: 4
        System.out.println(findIndex(nums, target));


    }

    public static int findIndex(int[] nums, int target) {

        int left = 0;
        int right = nums.length - 1;
        int indexFound = 0;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {

                return mid;
            }
            //to identify the left of the array is sorted

            if (nums[left] <= nums[mid]) {
                //check if the target lies within the sorted left half
                if (target >= nums[left] && target < nums[mid]) {
                    right = mid - 1;//search left
                } else {
                    left = mid + 1;//search right
                }
            }

            //to identify the right of the array is sorted

            else {
                //check if the target lies within the sorted right half
                if (target > nums[mid] && target <= nums[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }


        }

        return-1;

    }


}