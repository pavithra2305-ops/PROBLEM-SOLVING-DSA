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
12    public ListNode removeElements(ListNode head, int val) {
13        
14        ListNode dummy=new ListNode(-1);
15        dummy.next=head;
16
17        ListNode prev=dummy;
18        ListNode curr=head;
19
20        while(curr!=null)
21        {
22            if(curr.val==val)
23            {
24                prev.next=curr.next;
25                curr=prev.next;
26            }
27            else
28            {
29                prev=curr;
30                curr=curr.next;
31            }
32        }
33        return dummy.next;
34       
35    }
36}