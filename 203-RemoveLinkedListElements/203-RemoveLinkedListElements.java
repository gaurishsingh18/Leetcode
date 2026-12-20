// Last updated: 20/12/2026, 20:30:24
1class Solution {
2    public ListNode removeElements(ListNode head, int val) {
3        ListNode dummy = new ListNode(0, head);
4        ListNode curr = dummy;
5
6        while (curr.next != null) {
7            if (curr.next.val == val) {
8                curr.next = curr.next.next;
9            } else {
10                curr = curr.next;
11            }
12        }
13        return dummy.next;
14    }
15}