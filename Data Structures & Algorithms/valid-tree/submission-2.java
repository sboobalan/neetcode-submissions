class Solution {
    public boolean validTree(int n, int[][] edges) {
        Map<Integer, List<Integer>> adj = new HashMap<>();

        for (int[] edge : edges) {
            List<Integer> ele = adj.getOrDefault(edge[0], new ArrayList<>());
            ele.add(edge[1]);
            adj.put(edge[0], ele);
            ele = adj.getOrDefault(edge[1], new ArrayList<>());
            ele.add(edge[0]);
            adj.put(edge[1], ele);
        }

        boolean[] vis = new boolean[n];
        Arrays.fill(vis, false);
        Queue<Pair<Integer, Integer>> queue = new LinkedList<>();

        queue.offer(new Pair(0, -1));
        vis[0] = true;

        while (queue.size() != 0) {
            Pair<Integer, Integer> pair = queue.poll();

            for (int neigh : adj.getOrDefault(pair.getKey(), new ArrayList<>())) {
                System.out.println("neigh - "  + neigh);
                if (neigh == pair.getValue()) {
                    continue;
                }
                if (vis[neigh]) {
                    return false;
                }
                vis[neigh] = true;
                queue.offer(new Pair(neigh, pair.getKey()));
            }
        }

        for (boolean ele : vis) {
            if (!ele) {
                return false;
            }
        }

        return true;

    }
}
