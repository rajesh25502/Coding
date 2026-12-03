package Arrays;/*
Given a non-empty array of non-negative integers nums, the degree of this array is defined as
the maximum frequency of any one of its elements.

Your task is to find the smallest possible length of a (contiguous) subarray of nums, that has
the same degree as nums.

Practice_Java_Topics.Example 1:

Input: nums = [1,2,2,3,1]
Output: 2
Explanation: 
The input array has a degree of 2 because both elements 1 and 2 appear twice.
Of the subarrays that have the same degree:
[1, 2, 2, 3, 1], [1, 2, 2, 3], [2, 2, 3, 1], [1, 2, 2], [2, 2, 3], [2, 2]
The shortest length is 2. So return 2.
Practice_Java_Topics.Example 2:

Input: nums = [1,2,2,3,1,4,2]
Output: 6
Explanation: 
The degree is 3 because the element 2 is repeated 3 times.
So [2,2,3,1,4,2] is the shortest subarray, therefore returning 6.
 

Constraints:

nums.length will be between 1 and 50,000.
nums[i] will be an integer between 0 and 49,999.

*/

import java.io.*;
import java.util.*;
class DegreeOfArray
{
    public static void fun()
    {
        //Scanner sc=new Scanner(System.in);
        int[] nums = {1,2,2,3,1};
        System.out.println(findShortestSubArray(nums));
        
    }
    static int findShortestSubArray(int[] nums) {
        int n = nums.length;
        int maxNum = 0;
        for(int num : nums){
            maxNum = maxNum > num ? maxNum : num;
        }

        int[] freq = new int[maxNum + 1];
        int[] first = new int[maxNum + 1];
        int[] last = new int[maxNum + 1];

        for(int num : nums){
            first[num] = -1;
        }

        for(int i = 0 ; i < n ; i++){
            int num = nums[i];
            freq[num]++;
            if(first[num] == -1){
                first[num] = i;
            }
            last[num] = i;
        }

        int degree = 0;
        for(int i : freq){
            degree = degree > i ? degree : i;
        }

        int minLen = n;
        for(int num : nums){
            if(freq[num] == degree){
                int len = last[num] - first[num] + 1;
                minLen = minLen < len ? minLen : len;
            }
        }
        return minLen;
    }
}
