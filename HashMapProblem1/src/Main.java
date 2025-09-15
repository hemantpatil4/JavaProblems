//Two Sum

import javax.swing.*;
import java.util.*;

public class Main {
    public static String oddLengthPalindromicCheck(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        // When the while loop ends, left and right are one position beyond the palindrome boundaries
        int start = left + 1;
        int end = right - 1;
        return s.substring(start, end + 1);

    }

    public static String evenLengthPalindromicCheck(String s, int left, int right) {
        left--;
        right++;
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        // When the while loop ends, left and right are one position beyond the palindrome boundaries
        int start = left + 1;
        int end = right - 1;
        if(start+1!=end){
            return s.substring(start, end + 1);
        }
        else{
            if(s.charAt(start+1)==s.charAt(end-1))
                return s.substring(start+1, end );
            else
                return "";
        }
    }

    public static void main(String[] args) {

        //-------------------------------TWO SUM--------------------------------------------------
//        int []nums={2,11,15,7};
//        int target=9;
//        int []result=new int[2];
//        Map<Integer,Integer> m=new HashMap<Integer,Integer>();
//        for (int i = 0; i < nums.length; i++) {
//            m.put(nums[i],i);
//            int numberToBeChecked=target-nums[i];
//            if(m.containsKey(numberToBeChecked)){
//                result[0]=m.get(numberToBeChecked);
//                result[1]=i;
//                break;
//            }
//        }
//        System.out.println(result[0]+"---"+"---"+result[1]);

        //---------------------------------------------------------------------------------


        //--------------------------------CONTAINS DUPLICATE-------------------------------------------------

//        int[] nums = {1, 2, 3, 22};
//        Set<Integer> s = new HashSet<>();
//        boolean flag = false;
//        for (int i = 0; i < nums.length; i++) {
//            if (!s.add(nums[i])) {
//                flag = false;
//                break;
//            }
//            flag = true;
//        }
//        System.out.print(flag);
        //--------------------------------CONTAINS DUPLICATE-------------------------------------------------

        //-------------------------------Intersection of Two Arrays -------------------------------------------------

//        int[] nums1 = {1, 2, 3, 2, 3, 4,7};
//        int[] nums2 = {2, 3, 7};
//        List<Integer>res=new ArrayList<>();
//
//        Set<Integer> set = new HashSet<>();
//        for (int i = 0; i < nums1.length; i++) {
//            set.add(nums1[i]);
//        }
//        for (int i = 0; i < nums2.length; i++) {
//            if(set.contains(nums2[i])){
//                res.add(nums2[i]);
//            }
//        }
//        System.out.print(res);
        //-------------------------------Intersection of Two Arrays -------------------------------------------------

        //-------------------------------LONGEST SUBSTRINGS WITHOUT REPEATIING CHARS => length and start end index -------------------------------------------------

//        String input="abcabcde";
//        int left=0;
//        int length=0;
//        int startIndex=0;
//        int endIndex=0;
//        Map<Character,Integer> m=new HashMap<Character,Integer>();
//
//
//        for (int right = 0; right < input.length(); right++) {
//            char ch = input.charAt(right);
//            if(m.containsKey(ch ) && m.get(ch)>=left){
//                left=m.get(ch)+1;
//            }
//            m.put(ch,right);
//
//            if(right-left+1 > length){
//                length=right-left+1;
//                startIndex=left;
//            }
//        }
//        System.out.println("Max length:"+ length);
//        System.out.println("start index:"+ startIndex);
//        System.out.println("end index:"+ (length+startIndex-1));

        //-------------------------------LONGEST SUBSTRINGS WITHOUT REPEATIING CHARS => length and start end index -------------------------------------------------

        //-------------------------------Group Anagrams -------------------------------------------------

//        String[] words = {"eat", "tea", "tan", "ate", "nat", "bat"};
//        Map<String,List<String>> m=new HashMap<String,List<String>>();

//        for (int i = 0; i < words.length; i++) {
//            char[]arr= words[i].toCharArray();
//             Arrays.sort(arr);
//            String sorted = new String(arr); // make a String key
//             if(!m.containsKey(sorted)) {
//                 m.put(sorted, new ArrayList<>());
//             }
//            m.get(sorted).add(words[i]);
//        }
//
//    m.forEach((k,v)->System.out.println(k +"---->" +v));

//        for (int i = 0; i < words.length; i++) {
//            String s = words[i];
//            char[]temp=s.toCharArray();
//            Arrays.sort(temp);
//            //String sorted=temp.toString();
//            String sorted=new String(temp);
//            if(m.containsKey(sorted)){
//                List<String> list=m.get(sorted);
//                list.add(s);
//                m.put(sorted,list);
//            }else{
//                List list=new ArrayList<>();
//                list.add(s);
//                m.put(sorted,list);
//            }
//        }
//
//        m.forEach((k,v)->System.out.println(k +"---->" +v));
        //-------------------------------Group Anagrams -------------------------------------------------

        //-------------------------------Maximum Palindromic Substring -------------------------------------------------
//
//        String s = "racecar";
//
//        int left = 0;
//        int right = 0;
//        List<String>res=new ArrayList<>();
//        for (int i = 0; i < s.length(); i++) {
//            int center=i;
//
//            //odd length palindromic check
//            res.add(oddLengthPalindromicCheck(s, center, center));
//            //even length palindromic check
//            if(center+1<s.length()){
//                res.add(evenLengthPalindromicCheck(s, center, center + 1));
//            }
//        }
//
//        System.out.print(res);

        //-------------------------------Maximum Palindromic Substring -------------------------------------------------

        //------------------------------- Longest Substring Without Repeating Characters-------------------------------------------------

//        String s ="abbagr";
//        Map<Character, Integer> map = new HashMap<Character, Integer>();
//        int start=0;
//        int length=0;
//        for (int i = 0; i < s.length(); i++) {
//            Character c = s.charAt(i);
//                // very very important
//            if(map.containsKey(c) && map.get(c)>=start){
//                //very very important
//                start=map.get(c)+1;
//            }
//            map.put(c,i);
//           length= Math.max(i-start+1, length);
//
//        }
//        System.out.print(length);
        //------------------------------- Longest Substring Without Repeating Characters-------------------------------------------------


        //------------------------------- 3 SUM-------------------------------------------------

        int[]arr={-2,0,0,2,2};
        List<List<Integer>>res=new ArrayList<>();
        List<Integer> temp=new ArrayList<>();

        //1.Sort the list
        Arrays.sort(arr);
        //[-4,-1,-1,0,1,2]
        int left;
        int right;
        for (int i = 0; i <arr.length; i++) {
            left=i+1;
            right=arr.length-1;
            if(i>0 && arr[i]==arr[i-1]) continue;
            while(left<right && i<arr.length-2){
                int sum=arr[i]+arr[left]+arr[right];
                if(sum==0){
                        res.add(Arrays.asList(arr[i],arr[left],arr[right]));
//                    left++;
//                    right--;
                    // Important if the case is like -2,0,0,2,2
                    // skip duplicates for left
                    while (left < right && arr[left] == arr[left + 1]) left=left+2;
                    // skip duplicates for right
                    while (left < right && arr[right] == arr[right - 1]) right=right-2;
                }
                else if(sum<0){
                    left++;
                }
                else{
                    right--;
                }
            }
        }
        res.stream().filter(s->s.stream().distinct().count()==s.size()).distinct().forEach(System.out::println);
        System.out.print(res);
        //------------------------------- 3 SUM-------------------------------------------------

    }
}