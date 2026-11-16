package dsa.strings;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import static java.util.Arrays.asList;

public class MergeStrings {
    public static void main(String[] args){

        String word1="abcdef";
        String word2="pq";

        StringBuilder newString=new StringBuilder();


        int i=0;

        while(i<word1.length()||i<word2.length()){

            if(i<word1.length()){
                newString.append(word1.charAt(i));
            }
            if(i<word2.length()){
                newString.append(word2.charAt(i));
            }

            i++;

        }





        System.out.println(newString.toString());
    }
}
