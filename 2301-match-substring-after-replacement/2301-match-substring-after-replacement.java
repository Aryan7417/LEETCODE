
class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        boolean[][] map = new boolean[128][128];

        // Store direct mappings only
        for (char[] mapping : mappings) {
            map[mapping[0]][mapping[1]] = true;
        }

        int n = s.length();
        int m = sub.length();

        // Check every possible substring
        for (int i = 0; i <= n - m; i++) {

            boolean match = true;

            for (int j = 0; j < m; j++) {

                char original = sub.charAt(j);
                char target = s.charAt(i + j);

                // Same character OR direct replacement
                if (original != target &&
                    !map[original][target]) {

                    match = false;
                    break;
                }
            }

            if (match) {
                return true;
            }
        }

        return false;
    }
}
