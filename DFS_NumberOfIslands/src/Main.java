//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static int NumberOfIslands(int[][]island,int i,int j, boolean [][]isVisited){

        if( i> island.length-1 || j> island[0].length-1 || i<0 || j<0 || island[i][j]==0  ){
            return 0;
        }

        if(!isVisited[i][j]){
            isVisited[i][j]=true;
            NumberOfIslands(island,i+1,j,isVisited);
            NumberOfIslands(island,i-1,j,isVisited);
            NumberOfIslands(island,i,j+1,isVisited);
            NumberOfIslands(island,i,j-1,isVisited);
        }


        if(island[i][j]==1){
            return 1;
        }
        else return 0;
    }
    public static void main(String[] args) {

        int[][]island={
                {1,1,0,0,0},
                {1,1,0,0,0},
                {0,0,1,0,0},
                {0,0,0,1,1},
                };

        int max=0;
        boolean [][]isVisited=new boolean[island.length][island[0].length];
        for (int i = 0; i < island.length; i++) {
            for (int j = 0; j < island[0].length; j++) {
                    if (island[i][j] == 1 && !isVisited[i][j]) {
                        max = max + NumberOfIslands(island, i, j, isVisited);
                    }
            }
        }
        System.out.print(max);
    }
}
