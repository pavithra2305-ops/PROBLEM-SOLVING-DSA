1class Solution {
2    public char nextGreatestLetter(char[] letters, char target) {
3        int low=0;
4        int high=letters.length-1;
5        int mid=0;
6        int index=0;
7
8        while(low<=high)
9        { mid=low+(high-low)/2;
10            if(letters[mid]==target)
11            {
12                   return letters[mid+1];
13                
14                
15            }
16            else if(letters[mid]<target)
17            {
18                low=mid+1;
19            }
20            else
21            {
22                index=high;
23                high=mid-1;
24            }
25        }
26        return letters[index];
27       
28    }
29}