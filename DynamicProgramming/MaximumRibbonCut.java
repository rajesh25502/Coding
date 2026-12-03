package DynamicProgramming;/*

The "Maximum Ribbon Cut" problem, also known as "Maximise number of cuts in a rod" or "Cut Ribbon", involves finding the maximum number of pieces a ribbon of a given length n can be cut into, such that each piece has one of a set of allowed lengths (e.g., a, b, c).
This problem can be solved efficiently using Dynamic Programming.
Here's how to approach it in Java: Initialize a DP array.

*/
import java.util.*;
class MaximumRibbonCut
{
    public static void main(String[] args) {
		//Scanner sc = new Scanner(System.in);
        System.out.print("Enter N, x, y, z: ");
        int N = 5;
        int x = 3;
        int y = 2;
        int z = 1;
        System.out.println("Maximum cuts: " + maxCuts(N, x, y, z));
	}
	public static int maxCuts(int N, int x, int y, int z) {
        int[] dp = new int[N + 1];
        Arrays.fill(dp, -1);
        dp[0] = 0; // 0 length -> 0 cuts

        for (int i = 1; i <= N; i++) {
            if (i - x >= 0 && dp[i - x] != -1)
                dp[i] = Math.max(dp[i], dp[i - x] + 1);
            if (i - y >= 0 && dp[i - y] != -1)
                dp[i] = Math.max(dp[i], dp[i - y] + 1);
            if (i - z >= 0 && dp[i - z] != -1)
                dp[i] = Math.max(dp[i], dp[i - z] + 1);
        }

        return dp[N] == -1 ? 0 : dp[N]; // If not possible, return 0
    }
}