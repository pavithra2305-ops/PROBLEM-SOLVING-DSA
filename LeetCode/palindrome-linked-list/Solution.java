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
39        ListNode temp2=curr ;
40
41        while(temp2!=null)
42        {
43             
44            if(prev.val!=temp2.val)
45            {
46                return false;
47            }
48            prev=prev.next;
49            temp2=temp2.next;
50        }
51        return true;
52
53    }
54}