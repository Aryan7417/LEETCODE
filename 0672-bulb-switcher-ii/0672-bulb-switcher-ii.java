
import java.util.*;

class Solution {

    public int flipLights(int n, int presses) {

        Set<String> set = new HashSet<>();

        // Check only first 6 bulbs
        n = Math.min(n, 6);

        // Generate all combinations of 4 buttons
        for (int mask = 0; mask < 16; mask++) {

            int count = Integer.bitCount(mask);

            // Exactly presses buttons must be pressed,
            // considering that pressing the same button
            // twice cancels its effect.
            if (count % 2 != presses % 2 || count > presses) {
                continue;
            }

            StringBuilder sb = new StringBuilder();

            for (int i = 1; i <= n; i++) {

                boolean on = true;

                // Button 1: All bulbs
                if ((mask & 1) != 0) {
                    on = !on;
                }

                // Button 2: Even bulbs
                if ((mask & 2) != 0 && i % 2 == 0) {
                    on = !on;
                }

                // Button 3: Odd bulbs
                if ((mask & 4) != 0 && i % 2 == 1) {
                    on = !on;
                }

                // Button 4: 1, 4, 7, 10...
                if ((mask & 8) != 0 && (i - 1) % 3 == 0) {
                    on = !on;
                }

                sb.append(on ? '1' : '0');
            }

            set.add(sb.toString());
        }

        return set.size();
    }
}
