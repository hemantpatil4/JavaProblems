import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static boolean isSafeToPlaceQueen(int row,int column,int[][]board){
        //row
        for (int i = 0; i < board.length; i++) {
            if(board[row][i]==1){
                return false;
            }
        }
        //column
        for (int i = 0; i < board.length; i++) {
            if(board[i][column]==1){
                return false;
            }
        }
        //diagonal ====== wrong as it checks only main diagonals
//        for (int i = 0; i < board.length; i++) {
//            if(board[i][i]==1 || board[board.length-i-1][board.length-i-1]==1){
//                return false;
//            }
//        }

        // We are checking only top as , we havent yet added below of the current
        // top-left diagonal
        for (int i = row, j = column; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 1) return false;
        }
        // top-right diagonal
        for (int i = row, j = column; i >= 0 && j < board.length; i--, j++) {
            if (board[i][j] == 1) return false;
        }
        return true;
    }

    public static void NQueenRecursive(int[][]board, int row, List<int[][]> op){
        if(row==board.length){
            int[][] copy = new int[board.length][board.length];
            for (int i = 0; i < board.length; i++) {
                copy[i] = board[i].clone();
            }
            op.add(copy);
            return;
        }
        for (int i = 0; i < board.length; i++) {
            if(isSafeToPlaceQueen(row,i,board)){
                board[row][i]=1;
                NQueenRecursive(board,row+1,op);
                board[row][i]=0;
            }
        }

    }

    public static void main(String[] args) {
        int n=4;
        int[][]board=new int[n][n];
        List<int[][]> op=new ArrayList<>();
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                System.out.print(" "+board[i][j]);
            }
            System.out.println();
        }
        System.out.println("================");
        NQueenRecursive(board,0,op);

        int[][]res=op.get(0);
        for (int i = 0; i < res.length; i++) {
            for (int j = 0; j < res.length; j++) {
                System.out.print(" "+res[i][j]);
            }
            System.out.println();
        }
        System.out.println("================");

        int[][]res1=op.get(1);
        for (int i = 0; i < res1.length; i++) {
            for (int j = 0; j < res1.length; j++) {
                System.out.print(" "+res1[i][j]);
            }
            System.out.println();
        }
    }

}