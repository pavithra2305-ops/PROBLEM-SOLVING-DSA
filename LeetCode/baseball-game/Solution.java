1class Solution {
2    public int calPoints(String[] operations) {
3        
4        Stack <Integer>st=new Stack<>();
5        for(String c : operations)
6        {
7            if(c.equals("C"))
8            {
9                st.pop();
10            }
11            else if(c.equals("D"))
12            {
13                int a=st.peek();
14                st.push(a*2);
15            }
16            else if(c.equals("+"))
17            {
18                int x=st.pop();
19                int y=st.peek();
20
21                st.push(x);
22                st.push(x+y);
23            }
24            else
25            {
26                int n=Integer.parseInt(c);
27                st.push(n);
28            }
29        }
30        int sum=0;
31        while(!st.isEmpty())
32        {
33            sum+=st.pop();
34        }
35        return sum;
36    }
37}