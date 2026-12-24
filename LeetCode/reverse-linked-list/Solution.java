1/**
2 * Definition for singly-linked list.
3 * public class ListNode {
4 *     int val;
5 *     ListNode next;
6 *     ListNode() {}
7 *     ListNode(int val) { this.val = val; }
8 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
9 * }
10 */
11class Solution {
12    public ListNode reverseList(ListNode head) {
13        ListNode curr=head;
14        ListNode pre=null;
15        while(curr!=null)
16        {
17            ListNode nextnode= curr.next;
18            curr.next=pre;
19            pre=curr;
20            curr=nextnode;
21        }
22        return pre;
23
24    }
25}