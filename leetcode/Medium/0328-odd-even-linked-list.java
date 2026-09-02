// 328. Odd Even Linked List
// https://leetcode.com/problems/odd-even-linked-list/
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
        public ListNode oddEvenList(ListNode head) {
        if(head == null) return head;

        ListNode oddList = head;
        ListNode evenListHead = head.next;
        ListNode evenList = head.next;

        while(true) {
            if(evenList == null || evenList.next == null) break;
            ListNode nextOdd = evenList.next;
            oddList.next = nextOdd;
            oddList = oddList.next;

            if(oddList == null) break;
            ListNode nextEven = oddList.next;
            evenList.next = nextEven;
            evenList = evenList.next;
        }

        oddList.next = evenListHead;
        return head;
    }
}
