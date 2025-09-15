import java.util.*;
import java.util.List;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static boolean checkSubStringisPal(String input){
        //abcba
        char[]arr=input.toCharArray();
        boolean flag=false;
        for (int i = 0; i <= (arr.length/2); i++) {

            char start=arr[i];
            char end=arr[(input.length()-i-1)];

            if(start==end){
               flag=true;
            }
            else{
                flag=false;
                return flag;
            }
        }
        return flag;

    }
    public static void main(String[] args) {

        String strExample1 = "babad";
        Set<String> set=new HashSet<>();
        StringBuilder sb=new StringBuilder();
        for (int i = 0; i < strExample1.length(); i++) {
            for (int j = i+1; j < strExample1.length(); j++) {
                String temp=strExample1.substring(i,j);
                set.add(temp);
            }
        }
        System.out.println(set);

        for (int i = 0; i < set.size(); i++) {
        }
       List<String>op= set.stream().filter(s->checkSubStringisPal(s)).collect(Collectors.toList());

        System.out.println(op);

    }
}