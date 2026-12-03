package BinarySearch;
/*
You are given an m x n integer matrix matrix with the following two properties:

Each row is sorted in non-decreasing order.
The first integer of each row is greater than the last integer of the previous row.
Given an integer target, return true if target is in matrix or false otherwise.

You must write a solution in O(log(m * n)) time complexity.

Practice_Java_Topics.Example 1:

Input: matrix = [[1,3,5,7],[10,11,16,20],[23,30,34,60]], target = 3
Output: true
 */
public class Search2DMatrix {
    public boolean searchMatrix(int[][] matrix, int target)
    {
        int row=matrix.length;
        int col=matrix[0].length;
        for(int i=0;i<row;i++)
        {
            int first=matrix[i][0];
            int last=matrix[i][col-1];
            if(first==target)
            {
                return true;
            }
            else if(last==target)
            {
                return true;
            }
            else if(target>first && target<last)
            {
                return binarySearch(matrix[i],col,target);
            }
        }
        return false;
    }
    public boolean binarySearch(int[] arr,int n,int target)
    {
        int start=0;
        int end=n-1;
        int mid=(start+end)/2;

        while(start<=end)
        {
            if(arr[mid]==target)
            {
                return true;
            }
            else if(arr[mid]<target)
            {
                start=mid+1;
            }
            else
            {
                end=mid-1;
            }
            mid=(start+end)/2;
        }
        return false;
    }
}
