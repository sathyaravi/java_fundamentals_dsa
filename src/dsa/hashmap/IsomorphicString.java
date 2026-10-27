package dsa.hashmap;

import java.util.HashMap;
import java.util.LinkedHashMap;

public class IsomorphicString {

    public static void main(String[] args){

        String s="egg";
        String t="add";

        System.out.println(isomorphic(s,t));

        System.out.println(isomorphic("f11","b23"));

        System.out.println(isomorphic("paper","title"));
        System.out.println(isomorphic("badc", "baba"));

    }


    public static boolean isomorphic(String s,String t){

            if(s.length()!=t.length()){

                 return false;

            }


            LinkedHashMap<Character,Character> hashMap1=new LinkedHashMap<>();

            LinkedHashMap<Character,Character> hashMap2=new LinkedHashMap<>();



                for(int i=0;i<s.length();i++) {

                    char a=s.charAt(i);
                    char b=t.charAt(i);

                    if(hashMap1.containsKey(a) && hashMap1.get(a)!=b) {

                        return false;
                    }
                    if(hashMap2.containsKey(b) && hashMap2.get(b)!=a) {

                        return false;
                    }

                    hashMap1.put(a,b);
                    hashMap2.put(b,a);

                }
               return true;
    }
}


