class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] canReplace = new boolean[128][128];

        for (char[] mapping : mappings) {
            canReplace[mapping[0]][mapping[1]] = true;
        }

        int n = s.length();
        int m = sub.length();

        for (int start = 0; start + m <= n; start++) {
            boolean matches = true;

            for (int i = 0; i < m; i++) {
                char from = sub.charAt(i);
                char to = s.charAt(start + i);

                if (from != to && !canReplace[from][to]) {
                    matches = false;
                    break;
                }
            }

            if (matches) {
                return true;
            }
        }

        return false;
    }
}