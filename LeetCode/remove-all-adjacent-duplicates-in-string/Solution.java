1class Solution {
2    public String removeDuplicates(String s) {
3        Stack<Character> st=new Stack<>();
4        for(int i=0;i<s.length();i++)
5        {
6            char ch =s.charAt(i);
7            if(st.isEmpty())
8            {
9                st.push(ch);
10            }
11            else if(ch!=st.peek())
12            {
13                st.push(ch);
14            }
15            else
16            {
17                st.pop();
18            }
19        }
20        int i=0;
21        String a ="";
22        while(i<=st.size())
23        {
24            a+=st.pop();
25            i++;
26        }
27        String b="";
28        i=a.length()-1;
29        while(i>=0)
30        {
31            b+=a.charAt(i);
32            i--;
33        }
34        return b;
35
36    }
37}