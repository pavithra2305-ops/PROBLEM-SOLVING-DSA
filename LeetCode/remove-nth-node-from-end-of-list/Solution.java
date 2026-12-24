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
12    public ListNode removeNthFromEnd(ListNode head, int n) {
13        ListNode temp=head;
14        int len=0;
15        while(temp!=null)
16        {
17            len++;
18            temp=temp.next;
19        }
20        int s=len-n;
21        if(s==0)
22        {
23            return head.next;
24        }
25        ListNode temp1=head;
26        for(int i=1;i<s;i++)
27        {
28            temp1=temp1.next;
29        }
30        temp1.next=temp1.next.next;
31        return head;
32        
33
34    }
35}