class Solution {

    private void dfs(int node, List<List<Integer>> adj, int[] vis) {
        vis[node] = 1;


    }

    public int countComponents(int n, int[][] edges) {

        List<List<Integer>> adj = new ArrayList<>();
        int[] vis = new int[n];
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }

        int result = 0;
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < n; i++) {
            if (vis[i] != 1) {
                result++;
                stack.push(i);

                while (stack.size() != 0) {
                    int node = stack.pop();
                    vis[node] = 1;

                    for (int neigh : adj.get(node)) {
                        if (vis[neigh] == 0) {
                            stack.push(neigh);
                        }
                    }
                }
            }
        }

        return result;
    }
}
