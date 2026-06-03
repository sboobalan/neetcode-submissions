class Solution {

    private boolean dfs(int course, List<List<Integer>> adj, int[] vis) {
        if (vis[course] == 1) {
            return false;
        }
        if (vis[course] == 2) {
            return true;
        }
        vis[course] = 1;

        for (Integer a : adj.get(course)) {
            if (!dfs(a, adj, vis)) return false;
        }
        vis[course] = 2;
        return true;
    }

    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }
        
        for (int[] prereq : prerequisites) {
            adj.get(prereq[0]).add(prereq[1]);
        }            
        
        int[] vis = new int[numCourses];
        for (int i = 0; i < numCourses; i++) {
            if (!dfs(i, adj, vis)) return false;
        }
        return true;
    }
}
