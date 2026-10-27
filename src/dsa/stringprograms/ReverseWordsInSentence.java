package dsa.stringprograms;

public class ReverseWordsInSentence {

    public static void main(String[] args){

        String str="Java is fun";

        String[] wordList=str.split(" ");
        StringBuilder newString=new StringBuilder();

        for(int i= wordList.length-1;i>=0;i--){

            newString.append(wordList[i]+" ");
        }

        System.out.println(newString.toString());
    }
}
