package dsa.arrayprograms;

public class RangeSum {

        public static int sumRange(int[] nums, int left, int right) {

          int sum=0;

          for(int i=left;i<=right;i++){

              sum+=nums[i];
          }
        return sum;
        }

        public static void main(String[] args) {

            int[] nums = {2, 4, 6, 8, 10};

            System.out.println(sumRange(nums, 1, 3));
            System.out.println(sumRange(nums, 0, 2));
            System.out.println(sumRange(nums, 2, 4));
        }
    }

