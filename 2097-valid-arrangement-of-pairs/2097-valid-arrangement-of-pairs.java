
import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Deque<Integer>> graph = new HashMap<>();

        Map<Integer, Integer> in = new HashMap<>();
        Map<Integer, Integer> out = new HashMap<>();

        // Step 1: Build graph and calculate degrees
        for (int[] pair : pairs) {
            int start = pair[0];
            int end = pair[1];

            graph.computeIfAbsent(start, k -> new ArrayDeque<>())
                 .addLast(end);

            out.put(start, out.getOrDefault(start, 0) + 1);
            in.put(end, in.getOrDefault(end, 0) + 1);
        }

        // Step 2: Find starting node
        int startNode = pairs[0][0];

        for (int node : out.keySet()) {
            int outDegree = out.getOrDefault(node, 0);
            int inDegree = in.getOrDefault(node, 0);

            if (outDegree - inDegree == 1) {
                startNode = node;
                break;
            }
        }

        // Step 3: Hierholzer's Algorithm (iterative DFS)
        List<Integer> path = new ArrayList<>();
        Deque<Integer> stack = new ArrayDeque<>();

        stack.push(startNode);

        while (!stack.isEmpty()) {
            int node = stack.peek();

            if (graph.containsKey(node) && !graph.get(node).isEmpty()) {
                int next = graph.get(node).pollLast();
                stack.push(next);
            } else {
                path.add(stack.pop());
            }
        }

        // Step 4: Reverse the path
        Collections.reverse(path);

        // Step 5: Convert nodes into pairs
        int[][] result = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {
            result[i][0] = path.get(i);
            result[i][1] = path.get(i + 1);
        }

        return result;
    }
}
