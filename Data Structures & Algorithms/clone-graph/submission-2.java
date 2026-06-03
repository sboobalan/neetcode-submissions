/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    public Node cloneGraph(Node node) {
        if (node == null) return null;
        Queue<Node> queue = new LinkedList<>();
        int[] vis = new int[101];
        Map<Integer, Node> map = new HashMap<>();
        queue.offer(node);

        while (queue.size() != 0) {
            Node xNode = queue.poll();
            if (vis[xNode.val] != 0) continue;
            System.out.println("xNode val - " + xNode.val);
            vis[xNode.val] = 1;
            Node newNode = map.getOrDefault(xNode.val, new Node(xNode.val));
            map.put(newNode.val, newNode);
            
            for (Node neighbor : xNode.neighbors) {
                System.out.println("neighbors - " + neighbor.val);
                Node newNeighbor = map.getOrDefault(neighbor.val, new Node(neighbor.val));
                newNode.neighbors.add(newNeighbor);
                map.put(newNeighbor.val, newNeighbor);
                if (vis[neighbor.val] == 0) {
                    queue.offer(neighbor);
                }
            }

        }
        return map.get(node.val);
    }
}