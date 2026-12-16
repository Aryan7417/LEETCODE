
class Solution {
    public int longestSubarray(int[] nums) {

        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        // Step 1: Calculate left array
        left[0] = 1;

        for (int i = 1; i < n; i++) {

            if (nums[i] >= nums[i - 1]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 1;
            }
        }

        // Step 2: Calculate right array
        right[n - 1] = 1;

        for (int i = n - 2; i >= 0; i--) {

            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 1;
            }
        }

        // Step 3: Find maximum length
        int ans = 1;

        // Already non-decreasing subarray
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, left[i]);
        }

        // Step 4: Try replacing each element
        for (int i = 0; i < n; i++) {

            int current = 1;

            // Extend towards left
            if (i > 0) {
                current = Math.max(current, left[i - 1] + 1);
            }

            // Extend towards right
            if (i < n - 1) {
                current = Math.max(current, right[i + 1] + 1);
            }

            // Connect both sides
            if (i > 0 && i < n - 1 &&
                nums[i - 1] <= nums[i + 1]) {

                current = Math.max(
                    current,
                    left[i - 1] + 1 + right[i + 1]
                );
            }

            ans = Math.max(ans, current);
        }

        return ans;
    }
}
