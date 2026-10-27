package dsa.stringprograms;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class FirstNonRepeating {

        public static char firstNonRepeating(String s) {

            LinkedHashMap<Character,Integer> hashMap=new LinkedHashMap<>();

            for(char ch:s.toCharArray()){

                hashMap.put(ch,hashMap.getOrDefault(ch,0)+1);
            }

            for(Map.Entry<Character,Integer> entry:hashMap.entrySet()){

                if(entry.getValue()==1){

                    return entry.getKey();


                }
            }

            return '#';
        }

        public static void main(String[] args) {
            System.out.println(firstNonRepeating("swiss"));
            System.out.println(firstNonRepeating("aabbc"));
            System.out.println(firstNonRepeating("aabb"));
        }
    }

