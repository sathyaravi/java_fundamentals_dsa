package dsa.stringprograms;

import java.util.Arrays;
import java.util.HashMap;

public class StringCompression {

    public static void main(String[] args){

        String str = "aaabbcccc";

        char[] ch=str.toCharArray();

        System.out.println(Arrays.toString(ch));

      int counter=1;

        StringBuilder newString = new StringBuilder();

        for(int i=0;i<ch.length-1;i++){

            if(ch[i]==ch[i+1]){

                counter++;
            }
            else{

                newString.append(ch[i]);
                newString.append(counter);


                counter=1;
            }


        }

        newString.append(ch[ch.length-1]);
        newString.append(counter);

        System.out.println(newString.toString());



    }
}
