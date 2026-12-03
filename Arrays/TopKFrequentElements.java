package Arrays;
/*
Given an integer array nums and an integer k, return the k most frequent elements within the array.

The test cases are generated such that the answer is always unique.

You may return the output in any order.

Practice_Java_Topics.Example 1:

Input: nums = [1,2,2,3,3,3], k = 2

Output: [2,3]
 */
import java.util.*;
public class TopKFrequentElements {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> map=new HashMap<>();
        for(Integer n:nums)
        {
            map.put(n,map.getOrDefault(n,0)+1);
        }
        int[] ar=new int[k];
        PriorityQueue<Pair> pq=new PriorityQueue<>((a,b)->b.freq-a.freq);
        for(Map.Entry<Integer,Integer> entry:map.entrySet())
        {
            pq.add(new Pair(entry.getKey(),entry.getValue()));
        }
        for(int i=0;i<k;i++)
        {
            ar[i]=pq.poll().val;
        }
        return ar;
    }
    class Pair{
        Integer val;
        Integer freq;
        public Pair(Integer val, Integer freq)
        {
            this.val=val;
            this.freq=freq;
        }

    }
}
