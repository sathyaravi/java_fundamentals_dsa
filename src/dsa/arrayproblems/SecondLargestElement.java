package dsa.arrayproblems;


public class SecondLargestElement {

    public static void main(String[] args){

    int[] arr={5,10,12,25,15};
   System.out.println(secondLargest(arr));

    System.out.println(secondLargest(new int[]{-1, -2, -3, 0}));

    System.out.println(secondLargest(new int[]{}));

    System.out.println(secondLargest(new int[]{20,10,40,30,35}));
    }

    public static int secondLargest(int[] arr){
        int first_max= Integer.MIN_VALUE;

        int second_max= Integer.MIN_VALUE;

        if(arr.length==0){

            return -1;
        }

        for(int i=0;i<arr.length;i++){

            if(arr[i]>first_max){

                second_max=first_max;



                first_max=arr[i];


            }
            else if (second_max<arr[i] && arr[i]!=first_max) {

                second_max=arr[i];

            }
        }

    return second_max;



    }
}
