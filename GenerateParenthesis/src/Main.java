import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void generateParenthesisRecursive(int close,int open,int n,StringBuilder sb,List<String>op){
        if(close==n && open==n){
            op.add(sb.toString());
            return;
        }
        if(open<n){
            sb.append("(");
            generateParenthesisRecursive(close,open+1,n,sb,op);
            sb.deleteCharAt(sb.length()-1);
        }
        if(close<open){
            sb.append(")");
            generateParenthesisRecursive(close+1,open,n,sb,op);
            sb.deleteCharAt(sb.length()-1);
        }
    }

    public static List<String> generateParenthesis(int n) {
        List<String>op=new ArrayList<String>();
        int close=0;
        int open=0;
        StringBuilder sb = new StringBuilder("");
        generateParenthesisRecursive(close,open,n,sb,op);
        return op;
    }

    public static int removeDuplicates(int[] nums) {
        int[]output=new int[nums.length];
        output[0]=nums[0];
        int j=0;
        for(int i=0;i<nums.length;i++){
            if(output[j]!=nums[i]){
                j=j+1;
                output[j]=nums[i];

            }
        }
        nums=output;
        for(int x:nums){
            System.out.println(x);
        }
        return nums.length;
    }

    public static void main(String[] args) {
        System.out.print(generateParenthesis(3));

        removeDuplicates(new int[]{1,1,1,2,2,3});


    }
}