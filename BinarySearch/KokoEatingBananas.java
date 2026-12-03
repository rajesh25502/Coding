package BinarySearch;
/*
You are given an integer array piles where piles[i] is the number of bananas in the ith pile.
You are also given an integer h, which represents the number of hours you have to eat all the bananas.

You may decide your bananas-per-hour eating rate of k. Each hour, you may choose a pile of bananas
and eats k bananas from that pile. If the pile has less than k bananas, you may finish eating the pile
but you can not eat from another pile in the same hour.

Return the minimum integer k such that you can eat all the bananas within h hours.

Practice_Java_Topics.Example 1:

Input: piles = [1,4,3,2], h = 9

Output: 2
Explanation: With an eating rate of 2, you can eat the bananas in 6 hours. With an eating rate of 1,
you would need 10 hours to eat all the bananas (which exceeds h=9), thus the minimum eating rate is 2.

Practice_Java_Topics.Example 2:

Input: piles = [25,10,23,4], h = 4

Output: 25
 */
public class KokoEatingBananas {
    public int minEatingSpeed(int[] piles, int h) {
        int k = 1;
        while(true){
            if(canFinish(piles, k, h))
                break;
            k *= 2;
        }

        int a = k / 2;
        int b = k;

        while(b - a > 1){
            int m = (a + b) / 2;
            if(canFinish(piles, m,h))
                b = m;
            else
                a = m;
        }
        return b;
    }
    boolean canFinish(int[] piles, int k, int h) {
        int count = 0;

        for(int pile:piles){
            count += (pile - 1) / k + 1; // rounded up integer division
            if(count>h) return false;    // exit earlier, if possible
        }

        return true;
    }
}
