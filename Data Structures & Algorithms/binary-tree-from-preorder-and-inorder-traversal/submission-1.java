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

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            map.put(inorder[i], i);
        }
        int[] currIndex = new int[1];
        currIndex[0] = 0;
        return dfs(preorder, map, 0, preorder.length - 1, currIndex);
    }

    private TreeNode dfs(int[] preorder, Map<Integer, Integer> map, int left, int right,
                        int[] currIndex) {
        if (left > right) return null;

        int value = preorder[currIndex[0]++];
        TreeNode node = new TreeNode(value);
        int mid = map.get(value);

        node.left = dfs(preorder, map, left, mid - 1, currIndex);
        node.right = dfs(preorder, map, mid + 1, right, currIndex);
        return node;
    }
}
