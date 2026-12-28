
class Solution {
    public int minLights(int[] lights) {

        int n = lights.length;
        int[] diff = new int[n + 1];

        // Step 1: Mark existing bulb coverage
        for (int i = 0; i < n; i++) {

            int v = lights[i];

            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        // Step 2: Find uncovered gaps
        int coverage = 0;
        int gap = 0;
        int ans = 0;

        for (int i = 0; i < n; i++) {

            coverage += diff[i];

            if (coverage > 0) {

                // Close the previous uncovered gap
                ans += (gap + 2) / 3;
                gap = 0;

            } else {
                gap++;
            }
        }

        // Process the final gap
        ans += (gap + 2) / 3;

        return ans;
    }
}
