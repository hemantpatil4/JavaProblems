import java.util.ArrayDeque;
import java.util.Deque;

class position{
    public position() {
    }

    int row;
    int column;

    public position(int row, int column, int steps) {
        this.row = row;
        this.column = column;
        this.steps = steps;
    }

    int steps;
}


public class Main {

    public static int BFS_pathTraversal(int[][]grid,int startRow,int startCol,int endRow,int endCol){
        Deque<position>queue=new ArrayDeque();
        boolean [][]isVisited=new boolean[grid.length][grid[0].length];
        position current=new position(startRow,startCol,0);
        int [][]direction={
                {0,1},
                {1,0},
                {0,-1},
                {-1,0}
        };

        queue.offer(current);
        isVisited[current.row][current.column]=true;
        while(!queue.isEmpty()){
            current=queue.poll();
            if(current.column==endCol && current.row==endRow){
                return current.steps;
            }
            for (int[] ints : direction) {
                int row= current.row+ints[0];
                int col=current.column+ints[1];
                if(row<0 || col <0 || row>=grid.length || col>=grid[0].length || isVisited[row][col] || grid[row][col]==1){
                    continue;
                }
                queue.offer(new position(row,col, current.steps+1));
            }
        }

        return 0;
    }
    public static void main(String[] args) {

        int[][] grid = {
                { 0, 0, 0, 0 },
                { 1, 1, 0, 1 },
                { 0, 0, 0, 0 },
                { 0, 1, 1, 0 },
                { 0, 0, 0, 1 },
                { 0, 0, 0, 0 }
        };

        int minSteps = BFS_pathTraversal(grid,0,0,grid.length-1,grid[0].length-1);
        System.out.print(minSteps);
    }
}