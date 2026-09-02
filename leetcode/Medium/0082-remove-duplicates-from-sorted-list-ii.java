// 82. Remove Duplicates from Sorted List II
// https://leetcode.com/problems/remove-duplicates-from-sorted-list-ii/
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
    public ListNode deleteDuplicates(ListNode head) {
        if(head == null || head.next == null) return head;
        ListNode zp = null;
        ListNode fp = head;
        ListNode sp = head.next;
        while(sp != null) {
            if(fp.val != sp.val) {
                zp = fp;
                fp = fp.next;
                sp = sp.next;
            }
            else {
                do {
                    sp = sp.next;
                } while(sp != null && fp.val == sp.val);
                if(zp == null) {
                    head = sp;
                    fp = head;
                    if(fp != null) sp = fp.next;
                }
                else {
                    zp.next = sp;
                    fp = sp;
                    if(fp != null) sp = fp.next;
                }
            }
        }
        return head;
    }
}
