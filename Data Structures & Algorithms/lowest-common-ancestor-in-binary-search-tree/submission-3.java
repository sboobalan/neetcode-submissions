/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        HashMap<Integer, TreeNode> parentMap = new HashMap<>();
        Queue<TreeNode> queue = new LinkedList<>();
        parentMap.put(root.val, null);
        queue.offer(root);

        while (queue.size() != 0) {
            TreeNode node = queue.poll();
            System.out.println(node.val);
            if (node.left != null) {
                parentMap.put(node.left.val, node);
                queue.offer(node.left);
            }
            if (node.right != null) {
                parentMap.put(node.right.val, node);
                queue.offer(node.right);
            }
        }
        System.out.println(parentMap);

        TreeNode node = p;
        HashSet<Integer> ancestors = new HashSet<>();
        ancestors.add(node.val);
        while (node != null) {
            node = parentMap.get(node.val);
            if (node != null) {
                ancestors.add(node.val);
            }
        }

        System.out.println(ancestors);

        node = q;
        while (node != null) {
            if (ancestors.contains(node.val)) {
                return node;
            }
            node = parentMap.get(node.val);
        }
        return null;
    }
}
