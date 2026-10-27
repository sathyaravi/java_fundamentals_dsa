package dsa.stringprograms;

import java.util.HashMap;

public class AnagramStrings {
    public static void main(String[] args) {

        String s1 = "hello";
        String s2 = "world";

        System.out.println(isAnagram(s1, s2));

        System.out.println(isAnagram("silent", "listen"));

        System.out.println(isAnagram("god", "dog"));

        System.out.println(isAnagram("lesson", "essonl"));

        System.out.println(isAnagram("test",""));

        System.out.println(isAnagram("aab","abb"));

    }


    public static boolean isAnagram(String s1, String s2) {

        if(s1.length()!=s2.length()){
            return false;
        }

        HashMap<Character, Integer> hashMap = new HashMap<>();

        for (char ch : s1.toCharArray()) {

            hashMap.put(ch, hashMap.getOrDefault(ch, 0) + 1);
        }

        for (char ch1 : s2.toCharArray()) {

            if (hashMap.containsKey(ch1)) {

                if(hashMap.get(ch1)!=0) {

                    hashMap.put(ch1, hashMap.getOrDefault(ch1, 0) - 1);

                }

                else{
                    return false;
                }
            }

            else{
                return false;
            }

        }





        return true;
    }
}