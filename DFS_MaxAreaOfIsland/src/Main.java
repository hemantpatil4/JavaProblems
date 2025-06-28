//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static int maxAreaIslands(int[][]island,int i,int j, boolean [][]isVisited,int max){

        if( i> island.length-1 || j> island[0].length-1 || i<0 || j<0 || island[i][j]==0  ){
            return max;
        }
        if(!isVisited[i][j]){
            isVisited[i][j]=true;
            if(island[i][j]==1){
                max=++max;
            }
        }
        else{
            return max;
        }

        max=maxAreaIslands(island,i+1,j,isVisited,max);
        max=maxAreaIslands(island,i-1,j,isVisited,max);
        max=maxAreaIslands(island,i,j+1,isVisited,max);
        max=maxAreaIslands(island,i,j-1,isVisited,max);
        return max;
    }
    public static void main(String[] args) {

        int[][]island={ {0,0,1,0,0,0,0,1,0,0,0,0,0},
                        {0,0,0,0,0,0,0,1,1,1,0,0,0},
                        {0,1,1,0,1,0,0,0,0,0,0,0,0},
                        {0,1,0,0,1,1,0,0,1,0,1,0,0},
                        {0,1,0,0,1,1,0,0,1,1,1,0,0},
                        {0,0,0,0,0,0,0,0,0,0,1,0,0},
                        {0,0,0,0,0,0,0,1,1,1,0,0,0},
                        {0,0,0,0,0,0,0,1,1,0,0,0,0}};

        int max=-1;
        boolean [][]isVisited=new boolean[island.length][island[0].length];
        for (int i = 0; i < island.length; i++) {
            for (int j = 0; j < island[0].length; j++) {
                if(!isVisited[i][j]) {
                    if (island[i][j] == 1) {
                        max = Math.max(max, maxAreaIslands(island, i, j, isVisited, 0));
                    }
                }
            }
        }
        System.out.print(max);
        }
    }
