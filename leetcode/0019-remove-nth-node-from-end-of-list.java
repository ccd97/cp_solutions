// 19. Remove Nth Node From End of List
// https://leetcode.com/problems/remove-nth-node-from-end-of-list/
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
class Solution {

    boolean suc = false;

    int remove(ListNode head, ListNode parent, int n) {
        if(head == null) return 0;
        int curr = 1 + remove(head.next, head, n);
        if(parent != null && curr == n) {
            parent.next = head.next;
            suc = true;
        }
        return curr;
    }

    public ListNode removeNthFromEnd(ListNode head, int n) {
        remove(head, null, n);
        if(!suc) return head.next;
        else return head;
    }
}
