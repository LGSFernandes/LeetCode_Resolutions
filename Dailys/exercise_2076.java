class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int[] parent = new int[n];
        int[] size = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int u = requests[i][0];
            int v = requests[i][1];

            int rootU = find(parent, u);
            int rootV = find(parent, v);

            if (rootU == rootV) {
                result[i] = true;
                continue;
            }

            boolean valid = true;

            for (int[] restriction : restrictions) {
                int rootX = find(parent, restriction[0]);
                int rootY = find(parent, restriction[1]);

                if ((rootX == rootU && rootY == rootV) ||
                    (rootX == rootV && rootY == rootU)) {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                union(parent, size, rootU, rootV);
                result[i] = true;
            }
        }

        return result;
    }

    private int find(int[] parent, int x) {
        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }

        return parent[x];
    }

    private void union(int[] parent, int[] size, int a, int b) {
        if (size[a] < size[b]) {
            int temp = a;
            a = b;
            b = temp;
        }

        parent[b] = a;
        size[a] += size[b];
    }
}


public class exercise_2076 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.friendRequests(3, new int[][] {{0, 1}}, new int[][] {{0, 2}, {2, 1}}));
        System.out.println(solution.friendRequests(3, new int[][] {{0, 1}}, new int[][] {{1, 2}, {0, 2}}));
        System.out.println(solution.friendRequests(5, new int[][] {{0, 1}, {1, 2}, {2, 3}}, new int[][] {{0, 4}, {1, 2}, {3, 1}, {3, 4}}));
    }
}
