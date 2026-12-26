1class Solution {
2    public String makeGood(String s) {
3        Stack <Character> st = new Stack<>();
4      
5        for(int i=0;i<s.length();i++)
6        {
7            char ch =s.charAt(i);
8            if(!st.isEmpty() && Math.abs(st.peek()-ch)==32)
9            {
10                st.pop();
11            }
12            else
13            {
14                st.push(ch);
15            }
16        }
17        StringBuilder sb =new StringBuilder();
18        while(!st.isEmpty())
19        {
20            sb.append(st.pop());
21        }
22        sb.reverse();
23        return sb.toString();
24    }
25}