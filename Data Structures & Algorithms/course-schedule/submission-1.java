class Solution {

    private boolean dfs(int course, List<List<Integer>> adj, int[] vis) {
        vis[course] = 1;

        for (Integer a : adj.get(course)) {
            if (vis[a] != 0) {
                return false;
            }
            return dfs(a, adj, vis);
        }
        return true;
    }

    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] pre : prerequisites) {
            adj.get(pre[0]).add(pre[1]);
        }

        for (int i = 0; i < numCourses; i++) {
            if (!dfs(i, adj, new int[numCourses])) return false;
        }
        return true;
    }
}
