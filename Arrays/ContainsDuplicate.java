package Arrays;

/*
Given an integer array nums, return true if any value appears more than once in the array,
otherwise return false.

Practice_Java_Topics.Example 1:

Input: nums = [1, 2, 3, 3]

Output: true

 */
import java.util.*;
public class ContainsDuplicate {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> set=new HashSet<>();
        for(Integer i:nums)
        {
            if(!set.add(i))
                return true;
            set.add(i);
        }
        return false;
    }
}
