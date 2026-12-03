package Arrays;

import java.util.*;
public class NextLexicographicallyGreater {
    public static void fun() {

        int[] arr = {2, 4, 1, 7, 5, 0};
        //System.out.println(Arrays.toString(arr1)); // [2, 4, 5, 0, 1, 7]

        //int[] arr = {3, 2, 1};
        //System.out.println(Arrays.toString(arr2)); // [1, 2, 3]

        //int[] arr = {1, 3, 5, 4, 2};
        //System.out.println(Arrays.toString(arr3)); // [1, 4, 2, 3, 5]

        int n = arr.length;
        int i = n - 2;

        // Step 1: Find first decreasing element from right
        while (i >= 0 && arr[i] >= arr[i + 1]) {
            i--;
        }
        // Step 2: If not last permutation, find element just larger than arr[i]
        if (i >= 0) {
            int j = n - 1;
            while (arr[j] <= arr[i]) {
                j--;
            }
            swap(arr, i, j);
        }
        System.out.println(Arrays.toString(arr));

        // Step 3: Reverse the suffix starting from i+1
        reverse(arr, i + 1, n - 1);
        System.out.println(Arrays.toString(arr));
    }
    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    private static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            swap(arr, start, end);
            start++;
            end--;
        }
    }
}
