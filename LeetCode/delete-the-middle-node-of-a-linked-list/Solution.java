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
12    public ListNode deleteMiddle(ListNode head) {
13        ListNode temp=head;
14        int len=0;
15
16        while(temp!=null)
17        {
18            len++;
19            temp=temp.next;
20        }
21        int mid=len/2;
22        ListNode curr=head;
23        for(int i=0;i<mid-1;i++)
24        {
25           
26                curr=curr.next;
27            
28        }
29        if(curr.next!=null)
30        {
31        curr.next=curr.next.next;
32        }
33        else
34        {
35            return null;
36        }
37        return head;
38        
39    }
40}