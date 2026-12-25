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
13        ListNode temp=head;
14        ListNode prev=temp;
15        if(prev==null  || prev.next==null)
16        {
17            return head;
18        }
19    
20        ListNode curr=prev.next;
21
22        while(curr!=null)
23        {
24            if(prev.val==curr.val)
25            {
26                prev.next=curr.next;
27                curr=prev.next;
28            }
29            else
30            {
31                prev=curr;
32                curr=curr.next;
33            }
34        }
35        return temp;
36
37        
38    }
39}