1/**
2 * Definition for singly-linked list.
3 * public class ListNode {
4 *     int val;
5 *     ListNode next;
6 *     ListNode(int x) {
7 *         val = x;
8 *         next = null;
9 *     }
10 * }
11 */
12public class Solution {
13    public ListNode getIntersectionNode(ListNode head1, ListNode head2) {
14        int len1 =0;
15        int len2=0;
16        ListNode temp1=head1;
17        while(temp1!=null)
18        {
19            len1++;
20            temp1=temp1.next;
21        }
22        ListNode temp2=head2;
23        while(temp2!=null)
24        {
25            len2++;
26            temp2=temp2.next;
27        }
28        while(len1>len2)
29        {
30            len1--;
31            head1=head1.next;
32        }
33        while(len2>len1)
34        {
35            len2--;
36            head2=head2.next;
37        }
38        while(head1!=head2)
39        {
40            head1=head1.next;
41            head2=head2.next;
42        }
43    return head2;
44    }
45}