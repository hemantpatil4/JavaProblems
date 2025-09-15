
//5. Group Anagrams
//Problem:
//Group strings that are anagrams of each other.
//Example:
//Input: ["eat","tea","tan","ate","nat","bat"]
//Output: [["eat","tea","ate"], ["tan","nat"], ["bat"]]

import java.awt.desktop.SystemEventListener;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        List <String>input=new ArrayList<String>();
        input.add("eat");
        input.add("tea");
        input.add("tan");
        input.add("ate");
        input.add("nat");
        input.add("bat");
        List <String>temp=new ArrayList<String>();
        List<ArrayList<String>>res=new ArrayList<ArrayList<String>>();
        Map<String,List<String>>map=new HashMap<>();
        for (int i = 0; i < input.size(); i++) {

          char[]tempChar=input.get(i).toCharArray();
            Arrays.sort(tempChar);
            String Sorted=new String(tempChar);
            if(!map.containsKey(Sorted)){
                List t=new ArrayList<>();
                t.add(input.get(i));
                map.put(new String(Sorted),t);
            }
            else{
                map.get(Sorted).add(input.get(i));
            }

        }
        System.out.println(map.values());

    }
}