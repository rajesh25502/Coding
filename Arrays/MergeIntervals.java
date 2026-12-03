package Arrays;

import java.util.ArrayList;
import java.util.Arrays;

/*
Given an array of intervals where intervals[i] = [starti, endi], merge all overlapping intervals,
and return an array of the non-overlapping intervals that cover all the intervals in the input.

Practice_Java_Topics.Example 1:

Input: intervals = [[1,3],[2,6],[8,10],[15,18]]
Output: [[1,6],[8,10],[15,18]]
Explanation: Since intervals [1,3] and [2,6] overlap, merge them into [1,6].
Practice_Java_Topics.Example 2:

Input: intervals = [[1,4],[4,5]]
Output: [[1,5]]
Explanation: Intervals [1,4] and [4,5] are considered overlapping.
Practice_Java_Topics.Example 3:

Input: intervals = [[4,7],[1,4]]
Output: [[1,7]]
Explanation: Intervals [1,4] and [4,7] are considered overlapping.


Constraints:

1 <= intervals.length <= 104
intervals[i].length == 2
0 <= starti <= endi <= 104

 */
public class MergeIntervals {
    public int[][] merge(int[][] intervals) {

        ArrayList<int[]> list=new ArrayList<>();

        int n=intervals.length;
        int[] arr=new int[10001];
        Arrays.fill(arr,-1);

        for(int i=0;i<n;i++)
        {
            if(arr[intervals[i][0]]==-1)
            {
                arr[intervals[i][0]]=intervals[i][1];
            }
            else
            {
                arr[intervals[i][0]]=Math.max(arr[intervals[i][0]],intervals[i][1]);
            }
        }

        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]==-1)
                continue;
            if(list.size()==0)
            {
                int[] ar={i,arr[i]};
                list.add(ar);
            }
            else if(list.get(list.size()-1)[1]>=i)
            {
                list.get(list.size()-1)[1]=Math.max(list.get(list.size()-1)[1],arr[i]);
            }
            else
            {
                int[] ar={i,arr[i]};
                list.add(ar);
            }
        }

        return list.toArray(new int[list.size()][]);

    }
}
