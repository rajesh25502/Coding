package BackTracking;

import java.util.ArrayList;
import java.util.List;

public class Permutations {
    public List<List<Integer>> permute(int[] nums)
    {
        List<List<Integer>> result = new ArrayList<>();
        permutations(nums, result, 0, nums.length-1);
        return result;
    }

    public void permutations(int[] nums, List<List<Integer>> result, int start, int end)
    {
        if(start==end) {
            List<Integer> list = new ArrayList<>();
            for(int x : nums)
            {
                list.add(x);
            }
            result.add(list);
            return;
        }
        for(int i=start; i<=end; i++)
        {
            swap(nums, start, i);
            permutations(nums, result, start+1, end);
            swap(nums, start, i);
        }
    }

    private void swap(int[] nums, int start, int end)
    {
        int temp = nums[start];
        nums[start] = nums[end];
        nums[end] = temp;
    }
}
