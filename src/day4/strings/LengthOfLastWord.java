package day4.strings;

import java.util.ArrayList;
import java.util.Arrays;

public class LengthOfLastWord {

    public static void main(String[] args){

        String s1="luffy is still joyboy";


        System.out.println(lastWordlength(s1));

        System.out.println(lastWordlength("   fly me   to   the moon  "));


        System.out.println(lastWordlength("Hello World"));
    }

    public static int lastWordlength(String s1){

        ArrayList<String> wordList=new ArrayList<>();

        wordList.addAll(Arrays.asList(s1.split("\\s+")));


        return wordList.getLast().length();

    }
}
