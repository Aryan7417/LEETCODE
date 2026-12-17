
class Solution {
    public int longestArithmetic(int[] nums) {

        int n = nums.length;

        if (n <= 2) return n;

        int[] left = new int[n];
        int[] right = new int[n];

        // Calculate left DP
        left[0] = 1;

        for (int i = 1; i < n; i++) {
            left[i] = 2;

            if (i >= 2 &&
                (long) nums[i] - nums[i - 1] ==
                (long) nums[i - 1] - nums[i - 2]) {

                left[i] = left[i - 1] + 1;
            }
        }

        // Calculate right DP
        right[n - 1] = 1;

        for (int i = n - 2; i >= 0; i--) {
            right[i] = 2;

            if (i + 2 < n &&
                (long) nums[i + 1] - nums[i] ==
                (long) nums[i + 2] - nums[i + 1]) {

                right[i] = right[i + 1] + 1;
            }
        }

        int ans = 3;

        // Case 1: Replace first or last element
        ans = Math.max(ans, left[n - 2] + 1);
        ans = Math.max(ans, right[1] + 1);

        // Case 2: Replace a middle element
        for (int i = 1; i < n - 1; i++) {

            ans = Math.max(ans, left[i - 1] + 1);
            ans = Math.max(ans, right[i + 1] + 1);

            long diff = (long) nums[i + 1] - nums[i - 1];

            if (diff % 2 == 0) {

                long d = diff / 2;

                int current = 3;

                if (i > 1 &&
                    (long) nums[i - 1] - nums[i - 2] == d) {

                    current += left[i - 1] - 1;
                }

                if (i + 2 < n &&
                    (long) nums[i + 2] - nums[i + 1] == d) {

                    current += right[i + 1] - 1;
                }

                ans = Math.max(ans, current);
            }
        }

        return ans;
    }
}
