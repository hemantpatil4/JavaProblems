//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static int trap(int[] height) {
        int water_capacity=0;
        int []left=new int[height.length];
        int []right=new int[height.length];
        int maxLeft=height[0];
        int maxRight=height[height.length-1];
        for(int i =0;i<height.length;i++){
            maxLeft=Math.max(maxLeft,height[i]);
            left[i]=maxLeft;
        }
        for(int i =height.length-1;i>=0;i--){
            maxRight=Math.max(maxRight,height[i]);
            right[i]=maxRight;
        }
        int min=0;
        for(int i =0;i<height.length;i++){

            if(left[i]>height[i] && right[i]>height[i]){
                min=Math.min(left[i],right[i]);
                water_capacity=water_capacity+(min-height[i]);
            }
        }
        return water_capacity;
    }
    public static void main(String[] args) {
        int[]height={0,1,0,2,1,0,1,3,2,1,2,1};
       System.out.println(trap(height)) ;
    }
}