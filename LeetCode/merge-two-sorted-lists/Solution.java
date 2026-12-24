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
12    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
13        ListNode dummy=new ListNode(-1);
14        ListNode temp=dummy;
15
16        while(list1!=null && list2!=null)
17        {
18            if(list1.val <=list2.val)
19            {
20                temp.next=list1;
21                list1=list1.next;
22                temp=temp.next;
23            }
24            else
25            {
26                temp.next=list2;
27                list2=list2.next;
28                temp=temp.next;
29            }
30        }
31        if(list1!=null)
32        {
33            temp.next=list1;
34        }
35        else
36        {
37            temp.next=list2;
38        }
39        return dummy.next;
40    }
41}