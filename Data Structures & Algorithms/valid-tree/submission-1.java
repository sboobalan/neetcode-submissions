class Solution {
    public boolean validTree(int n, int[][] edges) {
        Map<Integer, List<Integer>> adj = new HashMap<>();
        Stack<Pair<Integer, Integer>> stack = new Stack<>();
        int[] vis = new int[n];

        for (int[] edge : edges) {
            List<Integer> list = adj.getOrDefault(edge[0], new ArrayList<>());
            list.add(edge[1]);
            adj.put(edge[0], list);
            list = adj.getOrDefault(edge[1], new ArrayList<>());
            list.add(edge[0]);
            adj.put(edge[1], list);
        }

        stack.push(new Pair(0, -1));

        while (stack.size() != 0) {
            Pair<Integer, Integer> node = stack.pop();
            if (vis[node.getKey()] != 0) {
                return false;
            }
            vis[node.getKey()] = 1;

            for (int neigh : adj.getOrDefault(node.getKey(), new ArrayList<>())) {
                if (neigh != node.getValue()) {
                    if (vis[neigh] != 0) {
                        return false;
                    } else {
                        stack.push(new Pair(neigh, node.getKey()));
                    }
                }
            }
        }
        for (int v : vis) {
            System.out.println(v);
            if (v != 1) return false;
        }
        return true;
 
    }
}
