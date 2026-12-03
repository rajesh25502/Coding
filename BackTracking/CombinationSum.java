package BackTracking;

import java.util.ArrayList;
import java.util.List;

public class CombinationSum {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> res = new ArrayList<>();
        int n = nums.length;
        findCombination(nums, target, n, res, new ArrayList<>(), 0);
        return res;
    }
    private void findCombination(int[] nums, int target, int n, List<List<Integer>> res, ArrayList<Integer> ans,
                                 int i)
    {
        //base case
        if (n == i) {
            if (target == 0) {
                res.add(new ArrayList<>(ans));
            }
            return;
        }
        if (nums[i] <= target) {
            ans.add(nums[i]);
            findCombination(nums, target - nums[i], n, res, ans, i);
            ans.remove(ans.size() - 1);
        }
        findCombination(nums, target, n, res, ans, i + 1);
    }
}
