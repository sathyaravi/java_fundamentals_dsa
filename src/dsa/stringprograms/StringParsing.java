package dsa.stringprograms;

import static java.lang.Integer.parseInt;

public class StringParsing {

    public static void main(String[] args) {

        String text = "44 seats available";

        String textAfterSplit = text.replaceAll(" [a-zA-Z]+","");

        System.out.println(textAfterSplit+5);

        int textCount=parseInt(textAfterSplit);

        System.out.println(textCount+5);

    }
}
