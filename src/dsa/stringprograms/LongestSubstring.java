package dsa.stringprograms;

import java.util.HashSet;

public class LongestSubstring {

    public static void main(String[] args){

        String s="abcabcbb";
        System.out.println(subString(s));
    }

    public static int subString(String s){

        int maxLength=0;

        int left=0;int right=0;

        HashSet<Character> hashSet=new HashSet<>();

       while(right<s.length()){

           if(!hashSet.contains(s.charAt(right))){

               hashSet.add(s.charAt(right));
               int windowLength=right-left+1;
               maxLength=Math.max(maxLength,windowLength);
               right++;
           }


           else{
               hashSet.remove(s.charAt(left));

               left++;
           }


       }


        return maxLength;
    }
}
