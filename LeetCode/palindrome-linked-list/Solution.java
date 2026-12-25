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
12    public boolean isPalindrome(ListNode head) {
13        int len=0;
14        ListNode temp=head;
15        while(temp!=null)
16        {
17            len++;
18            temp=temp.next;
19        }
20
21        ListNode prev=null;
22        ListNode curr=head;
23        int i=0;
24
25        while(i<len/2)
26        {
27            ListNode next=curr.next;
28
29            curr.next=prev;
30            prev=curr;
31            curr=next;
32            System.out.println(prev.val  );
33            i++;
34        }
35        ListNode temp2=curr ;
36
37        while(temp2!=null)
38        {
39             
40            if(prev.val!=temp2.val)
41            {
42                return false;
43            }
44            prev=prev.next;
45            temp2=temp2.next;
46        }
47        return true;
48
49    }
50}