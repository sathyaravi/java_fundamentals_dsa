package dsa.stringprograms;

public class SubstringProgram {

    public static void main(String[] args) {

        String s = "ababab";

        System.out.println(findSubstringpattern(s));

    }

    public static boolean findSubstringpattern(String s){
        String doubled=s+s;


        if(doubled.substring(1,doubled.length()-1).contains(s)){

            return true;
        }
        return false;

    }




    }
