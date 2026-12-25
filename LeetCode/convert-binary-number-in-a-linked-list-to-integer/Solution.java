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
12    public int getDecimalValue(ListNode head) {
13        int len=0;
14        ListNode temp=head;
15        while(temp!=null)
16        {
17            len++;
18            temp=temp.next;
19        }
20        int binary=0;
21        ListNode temp1=head;
22
23        for(int i=len-1;i>=0;i--)
24        {
25             
26            binary+=(Math.pow(2,i)*temp1.val);
27            temp1=temp1.next;
28            
29        }
30        return binary;
31        
32    }
33}