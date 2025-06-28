//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static int[][] FloodFill(int[][]color,boolean[][]isMarked,int i,int j,int originalVal, int newVal){

        if(i> (color.length-1) || j>(color[0].length-1) || i<0 || j<0){
            return color;
        }

        if(!isMarked[i][j]){
            isMarked[i][j]=true;
            if(color[i][j]==originalVal){
                color[i][j]=newVal;
            }
            else{
                return color;
            }
        }
        else{
            return color;
        }

        FloodFill(color,isMarked,i+1,j,originalVal,newVal);
        FloodFill(color,isMarked,i-1,j,originalVal,newVal);
        FloodFill(color,isMarked,i,j+1,originalVal,newVal);
        FloodFill(color,isMarked,i,j-1,originalVal,newVal);
        return color;
    }

    public static void main(String[] args) {
        int[][]color={
                {1,1,1},
                {1,1,0},
                {1,0,1}
        };
        boolean[][]isMarked=new boolean[3][3];
        color= FloodFill(color,isMarked,1,1,color[1][1],2);
        for (int i = 0; i < color.length; i++) {
            for (int j = 0; j < color[0].length; j++) {
                System.out.print(color[i][j]+" ");
            }
            System.out.println("");
        }

    }
}