
import java.util.*;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        // Step 1: Store prerequisites for each node
        int[] prereq = new int[n];

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            prereq[v] |= (1 << u);
        }

        // Step 2: DP array
        int totalMasks = 1 << n;

        int[] dp = new int[totalMasks];
        Arrays.fill(dp, -1);

        dp[0] = 0;

        // Step 3: Process every possible mask
        for (int mask = 0; mask < totalMasks; mask++) {

            if (dp[mask] == -1) {
                continue;
            }

            // Current position (1-based)
            int position = Integer.bitCount(mask) + 1;

            // Step 4: Try selecting every available node
            for (int node = 0; node < n; node++) {

                int bit = 1 << node;

                // Already processed
                if ((mask & bit) != 0) {
                    continue;
                }

                // Check whether all prerequisites are completed
                if ((prereq[node] & mask) == prereq[node]) {

                    int newMask = mask | bit;

                    int profit = dp[mask] +
                                 score[node] * position;

                    dp[newMask] = Math.max(
                        dp[newMask],
                        profit
                    );
                }
            }
        }

        return dp[totalMasks - 1];
    }
}
