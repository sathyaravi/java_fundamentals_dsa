package dsa.stringprograms;

import java.util.HashMap;
import java.util.Map;

public class MaxBalloons {

    public static void main(String[] args){

        System.out.println(maxNumberOfBalloons("nlaebolko"));

        System.out.println(maxNumberOfBalloons("loonbalxballpoon"));

        System.out.println(maxNumberOfBalloons("leetcode"));

    }
    public static int maxNumberOfBalloons(String text) {


        HashMap<Character,Integer> hashMap=new HashMap<>();

        for(char ch:text.toCharArray()){

            hashMap.put(ch,hashMap.getOrDefault(ch,0)+1);


        }


        int b=hashMap.getOrDefault('b',0);

        int a=hashMap.getOrDefault('a',0);

        int l=hashMap.getOrDefault('l',0)/2;

        int o=hashMap.getOrDefault('o',0)/2;

        int n=hashMap.getOrDefault('n',0);





        return Math.min(b,Math.min(a,Math.min(l,Math.min(o,n))));





    }


}
