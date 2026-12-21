
class Solution {

    Boolean[][][] dp;

    public boolean possiblyEquals(String s1, String s2) {

        dp = new Boolean[s1.length() + 1]
                        [s2.length() + 1]
                        [2001];

        return solve(s1, s2, 0, 0, 1000);
    }

    private boolean solve(String s1, String s2,
                          int i, int j, int diff) {

        // Both strings completely processed
        if (i == s1.length() && j == s2.length()) {
            return diff == 1000;
        }

        if (dp[i][j][diff] != null) {
            return dp[i][j][diff];
        }

        // Convert stored diff back to actual diff
        int balance = diff - 1000;

        // Process digits from s1
        if (i < s1.length() &&
            Character.isDigit(s1.charAt(i))) {

            int num = 0;

            for (int k = i; k < s1.length() &&
                 k < i + 3 &&
                 Character.isDigit(s1.charAt(k)); k++) {

                num = num * 10 + (s1.charAt(k) - '0');

                if (solve(s1, s2, k + 1, j,
                          diff + num)) {
                    return dp[i][j][diff] = true;
                }
            }
        }

        // Process digits from s2
        if (j < s2.length() &&
            Character.isDigit(s2.charAt(j))) {

            int num = 0;

            for (int k = j; k < s2.length() &&
                 k < j + 3 &&
                 Character.isDigit(s2.charAt(k)); k++) {

                num = num * 10 + (s2.charAt(k) - '0');

                if (solve(s1, s2, i, k + 1,
                          diff - num)) {
                    return dp[i][j][diff] = true;
                }
            }
        }

        // If s1 has extra unmatched characters
        if (balance > 0 && j < s2.length() &&
            Character.isLetter(s2.charAt(j))) {

            if (solve(s1, s2, i, j + 1,
                      diff - 1)) {
                return dp[i][j][diff] = true;
            }
        }

        // If s2 has extra unmatched characters
        if (balance < 0 && i < s1.length() &&
            Character.isLetter(s1.charAt(i))) {

            if (solve(s1, s2, i + 1, j,
                      diff + 1)) {
                return dp[i][j][diff] = true;
            }
        }

        // Both sides are aligned: compare letters
        if (balance == 0 &&
            i < s1.length() && j < s2.length() &&
            Character.isLetter(s1.charAt(i)) &&
            Character.isLetter(s2.charAt(j)) &&
            s1.charAt(i) == s2.charAt(j)) {

            if (solve(s1, s2, i + 1, j + 1, diff)) {
                return dp[i][j][diff] = true;
            }
        }

        return dp[i][j][diff] = false;
    }
}
