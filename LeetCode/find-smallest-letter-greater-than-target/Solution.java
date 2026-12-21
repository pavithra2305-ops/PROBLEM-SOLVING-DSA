1class Solution {
2    public char nextGreatestLetter(char[] letters, char target) {
3        int low=0;
4        int high=letters.length-1;
5
6        while(low<=high)
7        {
8            int mid=low+(high-low)/2;
9            if(letters[mid]==target)
10            {
11                if(mid<letters.length-1)
12                {
13                    return letters[mid+1];
14                }
15                else
16                {
17                    break;
18                }
19            }
20            else if(letters[mid]<target)
21            {
22                low=mid+1;
23            }
24            else
25            {
26                high=mid-1;
27            }
28        }
29        return letters[0];
30    }
31}