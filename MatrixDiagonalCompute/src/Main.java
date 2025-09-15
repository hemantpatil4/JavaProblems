import java.util.*;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static int[] findDiagonalOrder(int[][] mat) {
        int diagonals = mat.length*2-1;
        List<ArrayList<Integer>> set=new ArrayList<ArrayList<Integer>>();
        for (int i = 0; i <diagonals ; i++) {
            set.add(new ArrayList<Integer>());
        }
        int k =0;
        for (int i = 0; i < mat.length; i++) {
            k=i;
            for (int j = 0; j < mat[i].length; j++) {
                set.get(k).add(mat[i][j]);
                k=k+1;
            }
        }
        for (int i = 0; i < set.size(); i++) {
            if(i%2==0){
                Collections.reverse(set.get(i));
            }
        }
        return set.stream().flatMapToInt(s->s.stream().mapToInt(Integer::intValue)).toArray();
    }
    public static void main(String[] args) {
        int[][]input={{2,3}};
        int[]res=findDiagonalOrder(input);
        for (int i = 0; i < res.length; i++) {
            System.out.print(res[i]);
        }

//        1 2 3 4 4
//        5 6 7 8 5
//        9 1 2 3 6
//        4 5 6 7 8
//        8 9 1 2 9
    }

}