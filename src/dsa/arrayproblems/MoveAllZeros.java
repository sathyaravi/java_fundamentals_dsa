package dsa.arrayproblems;


import java.util.Arrays;

public class MoveAllZeros {

    public static void main(String[] args){

        int[] arr={2,0,3,0,4,12,0,5};


    System.out.println(Arrays.toString(moveZero(arr)));

    System.out.println(Arrays.toString(moveZero(new int[]{0,1,3,0,-1,5})));

    System.out.println(Arrays.toString(moveZero(new int[]{})));

    System.out.println(Arrays.toString(moveZero(new int[]{0,1,0})));

    System.out.println(Arrays.toString(moveZero(new int[]{1, 2, 0, 3})));

    System.out.println(Arrays.toString(moveZero(new int[]{0,1,2,3})));

        System.out.println(Arrays.toString(moveZero(new int[]{0,0,1})));


    }


    public static int[] moveZero(int[] arr){

        if(arr==null || arr.length<=1){

            return arr;
        }

        int left=0;

        int right=0;

        while(right<arr.length){

            if( arr[right]!=0){

                if(left!=right) {

                    int temp = arr[right];

                    arr[right] = arr[left];

                    arr[left] = temp;
                }
                left++;

            }

                right++;
            }



    return arr;
    }
}
