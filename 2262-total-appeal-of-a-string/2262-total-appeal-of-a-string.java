
class Solution {
    public long appealSum(String s) {

        int n = s.length();

        int[] last = new int[26];

        // Initially every character was last seen at -1
        for (int i = 0; i < 26; i++) {
            last[i] = -1;
        }

        long ans = 0;

        for (int i = 0; i < n; i++) {

            int ch = s.charAt(i) - 'a';

            // Calculate contribution
            long contribution =
                (long) (i - last[ch]) * (n - i);

            ans += contribution;

            // Update last occurrence
            last[ch] = i;
        }

        return ans;
    }
}
