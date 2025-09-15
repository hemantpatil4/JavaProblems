//1. Longest Substring Without Repeating Characters
//Problem:
//Find the longest substring without repeating characters. Return [startingIndex, length].
//
//Example:
//Input: "abcabcbb"
//Output: [0, 3]
//Explanation: "abc" is the longest without repeating.


import java.util.ArrayList;
import java.util.*;

public class Main {
    public static int[] LongestSubString(String s){
        int[]output=new int[2];
        char current;
        List temp=new ArrayList<>();
        int startIndex=0;
        int Length=0;
        if(s.length()==0){

        }
        else{
            boolean flag=true;
            for (int i = 0; i < s.length(); i++) {
                if(flag){
                    startIndex=i;
                    flag=false;
                }
                if(!temp.contains(s.charAt(i))){
                    temp.add(s.charAt(i));
                }
                else{
                    flag=true;
                    if(temp.size()>=Length){
                        output[0]=startIndex;
                        Length=temp.size();
                    }
                    temp.clear();
                    temp.add(s.charAt(i));
                }
                if( s.length()-1==i){
                    if(temp.size()>=Length){
                        output[0]=startIndex;
                        Length=temp.size();
                    }
                }
            }
        }
        //output[0]=startIndex;
        output[1]=Length;
        return output;
    }

//    public static int[] longestSubstringBetter(String s) {
//        Map<Character, Integer> map = new HashMap<>();
//        int maxLen = 0;
//        int start = 0;
//        int maxStart = 0;
//
//        for (int end = 0; end < s.length(); end++) {
//            char c = s.charAt(end);
//
//            if (map.containsKey(c) && map.get(c) >= start) {
//                start = map.get(c) + 1; // move start after last occurrence
//            }
//
//            map.put(c, end);
//
//            if (end - start + 1 > maxLen) {
//                maxLen = end - start + 1;
//                maxStart = start;
//            }
//        }
//
//        return new int[]{maxStart, maxLen};
//    }

    public static int[] longestSubstringBetter(String input){
        int[] output=new int [2];
        Map<Character,Integer> map=new HashMap<Character,Integer>();
        int start=0;
        int maxLength=0;
        for (int i = 0; i < input.length(); i++) {
            Character temp=input.charAt(i);
            if(map.containsKey(temp)){
                start=map.get(temp)+1;
            }
            map.put(temp,i);
            if(i-start+1>maxLength){
                maxLength=i-start+1;
                output[0]=start;
                output[1]=maxLength;
            }

        }

        return output;
    }

    public static void main(String[] args) {
//        int[]res=LongestSubString("1vd snvdanbcefgvvrjvndvsvsv");
//        System.out.println(res[0]);
//        System.out.println(res[1]);


        int[]resBetter=longestSubstringBetter("1vdabce");
        System.out.println(resBetter[0]);
        System.out.println(resBetter[1]);
    }
}