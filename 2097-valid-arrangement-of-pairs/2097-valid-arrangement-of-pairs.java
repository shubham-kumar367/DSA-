class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> balance = new HashMap<>();

        for (int[] pair : pairs) {
            int u = pair[0], v = pair[1];
            adj.computeIfAbsent(u, k -> new ArrayDeque<>()).push(v);
            balance.merge(u, 1, Integer::sum);
            balance.merge(v, -1, Integer::sum);
        }

        int start = pairs[0][0];
        for (Map.Entry<Integer, Integer> entry : balance.entrySet()) {
            if (entry.getValue() == 1) {
                start = entry.getKey();
                break;
            }
        }

        Deque<Integer> stack = new ArrayDeque<>();
        List<Integer> path = new ArrayList<>(pairs.length + 1);
        stack.push(start);

        while (!stack.isEmpty()) {
            int u = stack.peek();
            Deque<Integer> neighbors = adj.get(u);
            if (neighbors != null && !neighbors.isEmpty()) {
                stack.push(neighbors.pop());
            } else {
                path.add(stack.pop());
            }
        }

        int[][] result = new int[pairs.length][2];
        for (int i = 0; i < pairs.length; i++) {
            result[i][0] = path.get(path.size() - 1 - i);
            result[i][1] = path.get(path.size() - 2 - i);
        }

        return result;
    }
}