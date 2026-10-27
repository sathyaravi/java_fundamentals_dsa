package dsa_pattern_problems.hashmapAndhashset;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class TwoSum {

    public static void main(String[] args) {

        int[] arr ={3, 3, 4, 5};

        int target = 8;

        Set<Integer> seen = new HashSet<>();
        LinkedHashSet<Integer> hashSet = new LinkedHashSet<>();

        for(int num:arr){
                int complement=target-num;
                if(seen.contains(complement)){
                    hashSet.add(num);
                    hashSet.add(complement);
                }
                seen.add(num);

            }
        System.out.println(hashSet);
        }

    }

