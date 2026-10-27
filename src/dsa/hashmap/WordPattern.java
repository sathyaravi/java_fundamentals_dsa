package dsa.hashmap;

import java.util.*;

public class WordPattern {

    public static void main(String[] args) {

        String s = "dog cat cat dog";

        String pattern = "abba";

        System.out.println(patternCheck(pattern, s));

        System.out.println(patternCheck(pattern, "dog cat cat fish"));

        System.out.println(patternCheck("aaaa", "dog cat cat dog"));

        System.out.println(patternCheck("abba", "dog dog dog dog"));

        System.out.println(patternCheck("abc", "dog cat"));

    }


    public static boolean patternCheck(String pattern, String s) {
        HashMap<Character, String> hashmap = new HashMap<>();

        HashSet<String> hashSet=new HashSet<>();

        String[] words =s.split(" ");





        char[] ch1=pattern.toCharArray();

        if(words.length!=ch1.length){

            return false;
        }
        for(int i=0;i<words.length;i++){

            if(hashmap.containsKey(ch1[i])) {

                if (!Objects.equals(hashmap.get(ch1[i]), words[i])) {

                    return false;
                }
            }
            else{
                   if(hashSet.contains(words[i])){

                       return false;
                   }

                   hashmap.put(ch1[i],words[i]);

                   hashSet.add(words[i]);


                }



        }

        return true;



    }

}
