package BackTracking;

import java.util.ArrayList;
import java.util.List;

public class SubSets {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> list=new ArrayList<>();

        int n=nums.length;

        for(int num=0;num<=Math.pow(2,n)-1;num++)
        {
            List<Integer> li=new ArrayList<>();
            for(int i=0;i<n;i++)
            {
                if((num & (1 << i)) != 0)
                    li.add(nums[i]);
            }
            list.add(li);
        }

        return list;
    }


    private static void generateSubsets(
            int index,
            int[] nums,
            List<Integer> current,
            List<List<Integer>> result) {

        // Store the current subset
        result.add(new ArrayList<>(current));

        for (int i = index; i < nums.length; i++) {
            // Include the current element
            current.add(nums[i]);

            // Recursively explore remaining elements
            generateSubsets(i + 1, nums, current, result);

            // Backtrack: remove the last element
            current.remove(current.size() - 1);
        }
    }
}

