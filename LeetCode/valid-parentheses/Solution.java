1class Solution {
2    public boolean isValid(String s) {
3        Stack <Character> st= new Stack<>();
4
5        for(char c : s.toCharArray())
6        {
7            if(c=='(')
8            {
9                st.push(')');
10            }
11            else if(c=='[')
12            {
13                st.push(']');
14            }
15            else if(c=='{')
16            {
17                st.push('}');
18            }
19            else if(st.isEmpty() || st.pop()!=c)
20            {
21                return false;
22            }
23        }
24        return st.isEmpty();
25    }
26}