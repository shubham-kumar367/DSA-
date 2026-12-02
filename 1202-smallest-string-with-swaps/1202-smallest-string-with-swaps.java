class Solution {

    int[] parent;
    int[] size;

    // Find the parent of a node
    int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    // Join two components
    void union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);

        if (rootA == rootB) {
            return;
        }

        // Union by size
        if (size[rootA] < size[rootB]) {
            int temp = rootA;
            rootA = rootB;
            rootB = temp;
        }

        parent[rootB] = rootA;
        size[rootA] += size[rootB];
    }

    public String smallestStringWithSwaps(
        String s, List<List<Integer>> pairs) {

        int n = s.length();

        parent = new int[n];
        size = new int[n];

        // Initially, every index is its own component
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        // Connect the given indices
        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }

        // Store characters of each component
        Map<Integer, PriorityQueue<Character>> map =
            new HashMap<>();

        for (int i = 0; i < n; i++) {
            int root = find(i);

            map.putIfAbsent(root, new PriorityQueue<>());

            map.get(root).offer(s.charAt(i));
        }

        // Construct the lexicographically smallest string
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < n; i++) {
            int root = find(i);

            result.append(map.get(root).poll());
        }

        return result.toString();
    }
}
