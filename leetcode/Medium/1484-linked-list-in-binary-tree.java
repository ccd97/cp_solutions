// 1484. Linked List in Binary Tree
// https://leetcode.com/problems/linked-list-in-binary-tree/
// Difficulty: Medium

/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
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

    HashMap<String, Boolean> cache = new HashMap<>();

    public boolean solve(ListNode head, ListNode curr, TreeNode root) {
        if(curr == null) return true;
        if(root == null) return false;

        String dpKey = String.valueOf(curr) + "$" +  String.valueOf(root);

        if(cache.containsKey(dpKey)) return cache.get(dpKey);

        boolean result = false;
        if(curr.val == root.val) {
            result = solve(head, curr.next, root.left) || solve(head, curr.next, root.right);
        }
        result = result || solve(head, head, root.left) || solve(head, head, root.right);
        cache.put(dpKey, result);
        return result;
    }

    public boolean isSubPath(ListNode head, TreeNode root) {
        return solve(head, head, root);
    }
}
