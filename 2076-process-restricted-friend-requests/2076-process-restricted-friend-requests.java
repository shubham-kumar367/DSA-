class Solution {

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {

        int[] parent = new int[n];

        // Initially, everyone is in their own group
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] result = new boolean[requests.length];

        // Process each friend request
        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            int pu = find(parent, u);
            int pv = find(parent, v);

            // Already in the same group
            if (pu == pv) {
                result[i] = true;
                continue;
            }

            boolean canBeFriends = true;

            // Check all restrictions
            for (int[] r : restrictions) {

                int a = find(parent, r[0]);
                int b = find(parent, r[1]);

                // Joining u and v would violate a restriction
                if ((a == pu && b == pv) ||
                    (a == pv && b == pu)) {

                    canBeFriends = false;
                    break;
                }
            }

            if (canBeFriends) {
                result[i] = true;

                // Merge both groups
                parent[pu] = pv;
            } else {
                result[i] = false;
            }
        }

        return result;
    }

    // Find operation with path compression
    private int find(int[] parent, int x) {

        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }

        return parent[x];
    }
}
