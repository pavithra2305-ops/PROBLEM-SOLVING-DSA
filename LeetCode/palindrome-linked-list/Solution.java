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
28        int size=0;
29        if(len%2==0)
30        {
31              size=len/2;
32        }
33        else
34        {
35              size=(len/2)-1;
36        }
37
38        while(i<size)
39        {
40            ListNode next=curr.next;
41
42            curr.next=prev;
43            prev=curr;
44            curr=next;
45            System.out.println(prev.val  );
46            i++;
47        }
48        ListNode temp2=curr ;
49
50        while(temp2!=null)
51        {
52             
53            if(prev.val!=temp2.val)
54            {
55                return false;
56            }
57            prev=prev.next;
58            temp2=temp2.next;
59        }
60        return true;
61
62    }
63}