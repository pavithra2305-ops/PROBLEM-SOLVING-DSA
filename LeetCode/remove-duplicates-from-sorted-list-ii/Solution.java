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
13
14         ListNode dummy=new ListNode(-1);
15         dummy.next=head;
16        ListNode prev=dummy;
17        ListNode curr=head;
18     
19
20
21        while(curr!=null)
22        {
23            if(curr.next!=null && curr.val==curr.next.val)
24            {
25                int value=curr.val;
26
27                while(curr!=null && curr.val==value)
28                {
29                    curr=curr.next;
30                }
31                prev.next=curr;
32                
33            }
34            else
35            {
36                prev=curr;
37                curr=curr.next;
38            }
39        }
40
41       return dummy.next;
42        
43    }
44}