import java.util.*;
public class Main {

    public static List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        boolean[] used = new boolean[nums.length];   // track which numbers are already used
        backtrack(nums, new ArrayList<>(), used, result);
        return result;
    }

    private  static void backtrack(int[] nums, List<Integer> current, boolean[] used, List<List<Integer>> result) {
        if (current.size() == nums.length) {
            result.add(new ArrayList<>(current)); // add a copy
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (used[i]) continue; // skip if already chosen

            // Choose
            current.add(nums[i]);
            used[i] = true;

            // Explore
            backtrack(nums, current, used, result);

            // Un-choose (backtrack)
            current.remove(current.size() - 1);
            used[i] = false;
        }
    }
    public static void main(String[] args) {
        List<List<Integer>>list= permute(new int[]{1,2,3});

    }
}