
class Solution {
    public int minimumAverageDifference(int[] nums) {

        int n = nums.length;

        // Step 1: Calculate total sum
        long totalSum = 0;

        for (int num : nums) {
            totalSum += num;
        }

        long leftSum = 0;
        long minDiff = Long.MAX_VALUE;

        int answer = 0;

        // Step 2: Traverse every index
        for (int i = 0; i < n; i++) {

            leftSum += nums[i];

            // Step 3: Calculate left average
            long leftAvg = leftSum / (i + 1);

            // Step 4: Calculate right sum
            long rightSum = totalSum - leftSum;

            // Step 5: Calculate right average
            long rightAvg = 0;

            if (i != n - 1) {
                rightAvg = rightSum / (n - i - 1);
            }

            // Step 6: Calculate absolute difference
            long diff = Math.abs(leftAvg - rightAvg);

            // Step 7: Update minimum difference
            if (diff < minDiff) {
                minDiff = diff;
                answer = i;
            }
        }

        return answer;
    }
}
