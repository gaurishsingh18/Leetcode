// Last updated: 18/12/2026, 11:11:50
1import java.util.PriorityQueue;
2
3class Solution {
4    public ListNode mergeKLists(ListNode[] lists) {
5        if (lists == null || lists.length == 0) {
6            return null;
7        }
8        PriorityQueue<ListNode> pq = new PriorityQueue<>((a, b) -> Integer.compare(a.val, b.val));
9        for (ListNode node : lists) {
10            if (node != null) {
11                pq.offer(node);
12            }
13        }
14        ListNode dummy = new ListNode(0);
15        ListNode tail = dummy;
16        while (!pq.isEmpty()) {
17            ListNode curr = pq.poll();
18            tail.next = curr;
19            tail = tail.next;
20            if (curr.next != null) {
21                pq.offer(curr.next);
22            }
23        }
24        return dummy.next;
25    }
26}