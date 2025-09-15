import java.sql.Array;
import java.util.ArrayList;
import java.util.List;

// second Minimum Number from the array

public class Main {
    public static void main(String[] args) {
        List<Integer> list=new ArrayList<Integer>(List.of(6,5,4,3,4,6,1,3,2));
        int min=Integer.MAX_VALUE;
        int secondMin=Integer.MAX_VALUE;
//        for (int i = 0; i < list.size(); i++) {
//            if(min>list.get(i)){
//                secondMin=min;
//                min=list.get(i);
//            }
//            else if(secondMin>list.get(i)){
//                secondMin=list.get(i);
//            }
//        }

        for (int i = 0; i < list.size(); i++) {
            if(list.get(i)<min){
                secondMin=min;
                min=list.get(i);
            }
            else if(list.get(i)<secondMin)
            {
                secondMin=list.get(i);
            }
        }
        System.out.println(min);
        System.out.println(secondMin);
    }
}