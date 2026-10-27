package dsa.hashmap;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class SplitArray {

    public static void main(String[] args){

        int[] nums={1,1,2,2,3,4};



        HashMap<Integer,Integer> hashMap=new HashMap<>();

        for(int num:nums){

            hashMap.put(num, hashMap.getOrDefault(num,0)+1);
        }

        int total= Arrays.stream(nums).sum();

        System.out.println(hashMap);

        System.out.println(total);
        for(Map.Entry<Integer,Integer> entry:hashMap.entrySet()){
            if(entry.getValue()>=2){

                System.out.println("No distinct elements found");
            }

            else{
                System.out.println("Distinct elements found!!!");


            }
           }
        }





    }

