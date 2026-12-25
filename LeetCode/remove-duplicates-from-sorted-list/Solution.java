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
12    public ListNode deleteDuplicates(ListNode head) {
13        ListNode dummy=new ListNode(-1);
14        ListNode prev=dummy;
15        dummy.next=head;
16        ListNode curr=head;
17
18        while(curr!=null)
19        {
20            if(prev.val==curr.val)
21            {
22                prev.next=curr.next;
23                curr=prev.next;
24            }
25            else
26            {
27                prev=curr;
28                curr=curr.next;
29            }
30        }
31        return dummy.next;
32
33        
34    }
35}