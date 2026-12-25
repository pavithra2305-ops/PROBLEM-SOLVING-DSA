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
20        if(len==1)
21        {
22            return true;
23        }
24
25        ListNode prev=null;
26        ListNode curr=head;
27        int i=0;
28       
29        while(i<len/2)
30        {
31            ListNode next=curr.next;
32
33            curr.next=prev;
34            prev=curr;
35            curr=next;
36            System.out.println(prev.val);
37            i++;
38        }
39       if(len%2!=0)
40       {
41        curr=curr.next;
42       }
43
44        while(curr!=null)
45        {
46             
47            if(prev.val!=curr.val)
48            {
49                return false;
50            }
51            prev=prev.next;
52            curr=curr.next;
53        }
54        return true;
55
56    }
57}