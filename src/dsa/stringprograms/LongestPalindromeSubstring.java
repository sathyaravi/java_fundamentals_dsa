package dsa.stringprograms;

public class LongestPalindromeSubstring {
    public static void main(String[] args){

        String s="racecar";

        int left=3;int right=3;

        System.out.println(expandAroundCenter(s,left,right));

        System.out.println(expandAroundCenter("abc",1,1));

        System.out.println(longestPalindrome(s));
        System.out.println(longestPalindrome("babad"));

        System.out.println(longestPalindrome("cbbd"));

        System.out.println(longestPalindrome("abcdef"));

        System.out.println(longestPalindrome("abacdfgdcaba"));
        System.out.println(longestPalindrome("aacabdkacaa"));
        System.out.println(longestPalindrome("abba"));



    }

    public static String longestPalindrome(String s){

        int start=0;int maxLength=0;

        for(int i=0;i<s.length();i++){

            int oddLen=expandAroundCenter(s,i,i);

            int evenLen=expandAroundCenter(s,i,i+1);

            int len=Math.max(oddLen,evenLen);

            if(len>maxLength){
                maxLength=len;
                start=i - (maxLength - 1) / 2;

            }






        }
        return s.substring(start, start + maxLength);
    }

    public static int expandAroundCenter(String s, int left, int right){

        int length=0;
        while(left>=0 && right<s.length() && (s.charAt(left)==s.charAt(right))){

                left--;
                right++;


        }


        length=right-left-1;

    return length;
    }
}
