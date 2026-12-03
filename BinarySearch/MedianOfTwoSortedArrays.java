package BinarySearch;
/*
You are given two integer arrays nums1 and nums2 of size m and n respectively,
where each is sorted in ascending order. Return the median value among all elements of the two arrays.


Practice_Java_Topics.Example 1:

Input: nums1 = [1,2], nums2 = [3]

Output: 2.0
Explanation: Among [1, 2, 3] the median is 2.

Practice_Java_Topics.Example 2:

Input: nums1 = [1,3], nums2 = [2,4]

Output: 2.5
 */
public class MedianOfTwoSortedArrays {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int n1=nums1.length;
        int n2=nums2.length;
        //int[] mergedArr=new int[n1+n2];
        if((n1+n2)%2==1)
        {
            int mid=(n1+n2)/2;
            double arr[]=new double[n1+n2];
            int p1=0,p2=0,p=0;
            while(p1<n1 && p2<n2 && p<=mid)
            {
                if(nums1[p1]<=nums2[p2])
                {
                    arr[p++]=nums1[p1];
                    p1++;
                }
                else if(nums2[p2]<nums1[p1])
                {
                    arr[p++]=nums2[p2];
                    p2++;
                }
            }
            while(p1<n1 && p<=mid)
            {
                arr[p++]=nums1[p1];
                p1++;
            }
            while(p2<n2 && p<=mid)
            {
                arr[p++]=nums2[p2];
                p2++;
            }
            return arr[mid];
        }
        else
        {
            int mid=(n1+n2)/2;
            double arr[]=new double[n1+n2];
            int p1=0,p2=0,p=0;
            while(p1<n1 && p2<n2 && p<=mid)
            {
                if(nums1[p1]<=nums2[p2])
                {
                    arr[p++]=nums1[p1];
                    p1++;
                }
                else if(nums2[p2]<nums1[p1])
                {
                    arr[p++]=nums2[p2];
                    p2++;
                }
            }
            while(p1<n1 && p<=mid)
            {
                arr[p++]=nums1[p1];
                p1++;
            }
            while(p2<n2 && p<=mid)
            {
                arr[p++]=nums2[p2];
                p2++;
            }
            //double result=;
            return (arr[mid]+arr[mid-1])/2;
        }
    }
}
