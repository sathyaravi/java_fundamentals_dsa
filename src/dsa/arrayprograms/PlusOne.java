package dsa.arrayprograms;

import java.util.Arrays;

public class PlusOne {

    public static void main(String[] args){

        int[] digits={9};


        for(int i= digits.length-1;i>=0;i--){
            if(digits[i]+1!=10){

                digits[i]+=1;

                System.out.println(Arrays.toString(digits));

                break;

            }

            digits[i]=0;
        }

        int[] newdigit=new int[digits.length+1];

        newdigit[0]=1;


        System.out.println(Arrays.toString(newdigit));

    }
}
