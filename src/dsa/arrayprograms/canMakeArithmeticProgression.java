package dsa.arrayprograms;

import java.util.Arrays;

public class canMakeArithmeticProgression {

    public static void main(String[] args){

        int[] arr={3,5,1};

        System.out.println(makeArithmetic(arr));
    }

    public static boolean makeArithmetic(int[] arr){


        Arrays.sort(arr);
        int diff=arr[1]-arr[0];



        for(int i=2;i< arr.length;i++){

            if(arr[i]-arr[i-1]!=diff){

                return false;
            }


        }

        return true;
    }
}
