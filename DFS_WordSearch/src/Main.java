//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static boolean WordSearch(char[][]board,int i,int j, boolean [][]isVisited,String word,int count){

        if (count == word.length()) {
            return true;
        }
        if (i < 0 || j < 0 || i >= board.length || j >= board[0].length ||
                board[i][j] != word.charAt(count) || isVisited[i][j]) {
            return false;
        }
        isVisited[i][j] = true;

        boolean found = WordSearch(board, i + 1, j, isVisited, word, count + 1) ||
                WordSearch(board, i - 1, j, isVisited, word, count + 1) ||
                WordSearch(board, i, j + 1, isVisited, word, count + 1) ||
                WordSearch(board, i, j - 1, isVisited, word, count + 1);
        isVisited[i][j] = false;

        return found;
    }
    public static void main(String[] args) {

        char[][]board={
                {'A','B','C','E'},
                {'S','F','C','S'},
                {'A','D','E','E'},
        };
        String word="ABCCED";
        
        boolean [][]isVisited=new boolean[board.length][board[0].length];
        int count =0;
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (board[i][j] == word.charAt(0)) {
                   System.out.println(WordSearch(board, i, j, isVisited,word,count));
                }
            }
        }
    }
}
