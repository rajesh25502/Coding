package Arrays;/*
Given an array of positive integers arr, return the sum of all possible odd-length subarrays of arr.

A subarray is a contiguous subsequence of the array.

 

Practice_Java_Topics.Example 1:

Input: arr = [1,4,2,5,3]
Output: 58
Explanation: The odd-length subarrays of arr and their sums are:
[1] = 1
[4] = 4
[2] = 2
[5] = 5
[3] = 3
[1,4,2] = 7
[4,2,5] = 11
[2,5,3] = 10
[1,4,2,5,3] = 15
If we add all these together we get 1 + 4 + 2 + 5 + 3 + 7 + 11 + 10 + 15 = 58
Practice_Java_Topics.Example 2:

Input: arr = [1,2]
Output: 3
Explanation: There are only 2 subarrays of odd length, [1] and [2]. Their sum is 3.
Practice_Java_Topics.Example 3:

Input: arr = [10,11,12]
Output: 66
 

Constraints:

1 <= arr.length <= 100
1 <= arr[i] <= 1000
*/

class SumOfOddLengthSubArray {
    public static void fun()
    {
        int arr[] = {1,4,2,5,3};
        System.out.println(sumOddLengthSubarrays(arr));
    }
    public static int sumOddLengthSubarrays(int[] arr)
    {
        int sum = 0;
        for(int i = 1;i < arr.length;i++)
            arr[i] += arr[i-1];
        sum += arr[arr.length-1];
        for(int i=3;i<=arr.length;i+=2) 
        {
            sum += sum(arr,i);
        }
        return sum;
    }
    private static int sum(int[] arr,int len) 
    {
        int res = arr[len-1];
        for(int i = len;i<arr.length;i++) 
        {
            res +=  arr[i]-arr[i-len];
        }
        return res;
    }
}